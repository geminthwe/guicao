package cn.edu.fzu.sosd.guicao.schedule.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.time.LocalTime;
import java.util.Date;

@Data
public class UserScheduleDto {
    private Long userId;

    private String title;

    private LocalTime startTime;

    private LocalTime endTime;

    private Date date;

    private String type; // 类型（class, custom）
}
