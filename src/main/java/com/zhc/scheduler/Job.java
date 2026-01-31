package com.zhc.scheduler;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Job implements Comparable<Job> {

    private Runnable task;

    private long startTime;

    private long delay;
    /**
     * 实现该方法后, 可以将最近要执行的任务最先从优先级队列中 poll 出
     */
    @Override
    public int compareTo(Job o) {
        return Long.compare(startTime, o.startTime);
    }
}
