package com.zhc.schedule;

public interface ISchedulesService{

    /**
     * 添加定时任务
     */
    void schedule(Runnable task, long delay);

}
