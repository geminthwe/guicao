package cn.edu.fzu.sosd.guicao.schedule.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

@Data
public class TaskDto {
    private String description;

    private String area;

    private String duration;
}
