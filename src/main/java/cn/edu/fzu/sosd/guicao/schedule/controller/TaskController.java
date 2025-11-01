package cn.edu.fzu.sosd.guicao.schedule.controller;

import cn.edu.fzu.sosd.guicao.schedule.dto.TaskDto;
import cn.edu.fzu.sosd.guicao.schedule.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {
    @Autowired
    private TaskService taskService;

    @PostMapping("/create")
    public void createTask(@RequestBody TaskDto taskDto) {
        taskService.createTask(taskDto);
    }

    @PostMapping("/delete")
    public void deleteTask(@RequestParam Long id) {
        taskService.deleteTask(id);
    }

    @PostMapping("/update")
    public void updateTask(@RequestParam Long id,@RequestBody TaskDto taskDto) {
        taskService.updateTask(id,taskDto);
    }

    @GetMapping("/get")
    public List<TaskDto> getTask(@RequestParam(defaultValue = "1") Integer currentPage,
                                 @RequestParam(defaultValue = "10") Integer pageSize) {
        return taskService.getTask(currentPage, pageSize);
    }
}
