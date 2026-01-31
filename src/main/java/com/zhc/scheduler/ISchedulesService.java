package com.zhc.scheduler;

public interface ISchedulesService{

    /**
     * 添加定时任务
     */
    void schedule(Runnable task, long delay);

}
