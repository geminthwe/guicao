package cn.edu.fzu.sosd.guicao.schedule.service;

import cn.edu.fzu.sosd.guicao.schedule.dto.UserScheduleDto;

import java.util.List;

public interface UserScheduleService {
    void addUserSchedule(UserScheduleDto userScheduleDto);

    void updateUserSchedule(Long id, UserScheduleDto userScheduleDto);

    void deleteUserSchedule(Long id);

    List<UserScheduleDto> getUserSchedule(Integer currentPage, Integer pageSize);
}
