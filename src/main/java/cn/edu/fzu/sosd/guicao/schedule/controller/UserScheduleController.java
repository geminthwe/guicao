package cn.edu.fzu.sosd.guicao.schedule.controller;

import cn.edu.fzu.sosd.guicao.schedule.dto.UserScheduleDto;
import cn.edu.fzu.sosd.guicao.schedule.service.UserScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/userSchedule")
public class UserScheduleController {

    @Autowired
    private UserScheduleService userScheduleService;

    @PostMapping("/add")
    public void addUserSchedule(@RequestBody UserScheduleDto userScheduleDto) {
        userScheduleService.addUserSchedule(userScheduleDto);
    }

    @PostMapping("/update")
    public void updateUserSchedule(@RequestParam Long id ,@RequestBody UserScheduleDto userScheduleDto) {
        userScheduleService.updateUserSchedule(id,userScheduleDto);
    }

    @PostMapping("/delete")
    public void deleteUserSchedule(@RequestParam Long id) {
        userScheduleService.deleteUserSchedule(id);
    }

    @GetMapping("/get")
    public List<UserScheduleDto> getUserSchedule(@RequestParam(defaultValue = "1") Integer currentPage,
                                                 @RequestParam(defaultValue = "10") Integer pageSize) {
        return userScheduleService.getUserSchedule(currentPage,pageSize);
    }
}
