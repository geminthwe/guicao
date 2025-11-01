package cn.edu.fzu.sosd.guicao.schedule.service;

import cn.edu.fzu.sosd.guicao.schedule.dto.TaskDto;

import java.util.List;

public interface TaskService {
    void createTask(TaskDto taskDto);

    void deleteTask(Long id);

    void updateTask(Long id, TaskDto taskDto);

    List<TaskDto> getTask(Integer currentPage, Integer pageSize);
}
