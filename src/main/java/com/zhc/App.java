package com.zhc;

import com.zhc.scheduler.ScheduleServiceImpl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss SSS");

        // 任务一
        ScheduleServiceImpl scheduleService = new ScheduleServiceImpl();
        scheduleService.schedule(() -> {
            System.out.println("任务一: 每隔3秒执行一次   " + LocalDateTime.now().format(dateTimeFormatter));
        }, 3000);


        // 任务二
        scheduleService.schedule(() -> {
            System.out.println("任务二: 每隔5秒执行一次   " + LocalDateTime.now().format(dateTimeFormatter));
        }, 5000);
    }
}
