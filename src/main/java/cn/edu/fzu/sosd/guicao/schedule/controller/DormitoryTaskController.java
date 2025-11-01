package cn.edu.fzu.sosd.guicao.schedule.controller;

import cn.edu.fzu.sosd.guicao.schedule.dto.DormitoryTaskDto;
import cn.edu.fzu.sosd.guicao.schedule.service.DormitoryTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dormitoryTask")
public class DormitoryTaskController {
    @Autowired
    private DormitoryTaskService dormitoryTaskService;

    @PostMapping("/create")
    public void createDormitoryTask(@RequestBody DormitoryTaskDto dormitoryTaskDto) {
        dormitoryTaskService.createDormitoryTask(dormitoryTaskDto);
    }

    @PostMapping("/delete")
    public void deleteDormitoryTask(@RequestParam Long id) {
        dormitoryTaskService.deleteDormitoryTask(id);
    }

    @PostMapping("/update")
    public void updateDormitoryTask(@RequestParam Long id,@RequestBody DormitoryTaskDto taskDto) {
        dormitoryTaskService.updateDormitoryTask(id,taskDto);
    }

    @GetMapping("/get")
    public List<DormitoryTaskDto> getDormitoryTask(@RequestParam(defaultValue = "1") Integer currentPage,
                                                   @RequestParam(defaultValue = "10") Integer pageSize) {
        return dormitoryTaskService.getDormitoryTask(currentPage,pageSize);
    }
}
