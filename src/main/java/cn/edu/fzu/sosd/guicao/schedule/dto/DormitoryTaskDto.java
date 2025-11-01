package cn.edu.fzu.sosd.guicao.schedule.dto;

import lombok.Data;

import java.time.LocalTime;

@Data
public class DormitoryTaskDto {
    private String dormitory;

    private Long taskId;

    // 每天固定时间执行
    private LocalTime startTime;
    private LocalTime endTime;
}
