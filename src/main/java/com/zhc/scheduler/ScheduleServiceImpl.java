package com.zhc.scheduler;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.locks.LockSupport;


public class ScheduleServiceImpl implements ISchedulesService {

    Trigger trigger = new Trigger();

    ExecutorService threadPool = Executors.newFixedThreadPool(10);

    class Trigger {
        /**
         * 这里用优先级队列存放任务, 一旦有要执行的任务, 就放交给线程池里的任务去执行.
         * 而非直接使用线程池, 利用线程池里的线程, 通过 sleep 一定时间来执行每一个任务.
         * 能够有效节约线程资源
         * <p>
         * 优先级队列中应该存放的是一个对象————这个对象中至少包含要执行的任务代码, 和下一次要执行的时间
         */
        PriorityBlockingQueue<Job> queue = new PriorityBlockingQueue<>();

        Thread thread = new Thread(() -> {
            while (true) {
                // 有 虚假唤醒 问题, 永远不要用if判断等待条件, 而是用 while
                while (queue.isEmpty()) {
                    LockSupport.park();
                }
                Job latelyJob = queue.peek();
                if (latelyJob.getStartTime() <= System.currentTimeMillis()) {
                    latelyJob = queue.poll();
                    threadPool.execute(latelyJob.getTask());

                    Job job = new Job(latelyJob.getTask(), System.currentTimeMillis() + latelyJob.getDelay(), latelyJob.getDelay());
                    queue.offer(job);

                } else {
                    LockSupport.parkUntil(latelyJob.getStartTime());
                }
            }
        });

        {
            thread.start();
            System.out.println("触发器启动了");
        }

        public void wakeUp() {
            LockSupport.unpark(thread);
        }
    }



    /**
     * 只负责往优先级队列中添加任务
     */
    @Override
    public void schedule(Runnable task, long delay) {
        Job job = new Job(task, System.currentTimeMillis() + delay, delay);
        trigger.queue.offer(job);
        trigger.wakeUp();
    }

}
