package cn.edu.fzu.sosd.guicao.schedule.service.impl;

import cn.edu.fzu.sosd.guicao.schedule.dto.TaskDto;
import cn.edu.fzu.sosd.guicao.schedule.entity.Task;
import cn.edu.fzu.sosd.guicao.schedule.mapper.TaskMapper;
import cn.edu.fzu.sosd.guicao.schedule.service.TaskService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskMapper taskMapper;

    @Override
    public void createTask(TaskDto taskDto) {
        Task task = new Task();
        task.setDescription(taskDto.getDescription());
        task.setArea(taskDto.getArea());
        task.setDuration(taskDto.getDuration());
        // 保存任务到数据库
        taskMapper.insert(task);
    }

    @Override
    public void deleteTask(Long id) {
        taskMapper.deleteById(id);
    }

    @Override
    public void updateTask(Long id, TaskDto taskDto) {
        Task task = new Task();
        task.setId(id);
        task.setDescription(taskDto.getDescription());
        task.setArea(taskDto.getArea());
        task.setDuration(taskDto.getDuration());
        taskMapper.updateById(task);
    }

    @Override
    public List<TaskDto> getTask(Integer currentPage, Integer pageSize) {
        Page<Task> page = new Page<>(currentPage, pageSize);
        Page<Task> resultPage = taskMapper.selectPage(page, null);
        return resultPage.getRecords().stream().map(task -> {
            TaskDto taskDto = new TaskDto();
            taskDto.setDescription(task.getDescription());
            taskDto.setArea(task.getArea());
            taskDto.setDuration(task.getDuration());
            return taskDto;
        }).toList();
    }
}
