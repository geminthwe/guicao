package cn.edu.fzu.sosd.guicao.schedule.service.impl;

import cn.edu.fzu.sosd.guicao.schedule.dto.UserScheduleDto;
import cn.edu.fzu.sosd.guicao.schedule.entity.UserSchedule;
import cn.edu.fzu.sosd.guicao.schedule.mapper.UserScheduleMapper;
import cn.edu.fzu.sosd.guicao.schedule.service.UserScheduleService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserScheduleServiceImpl implements UserScheduleService {

    @Autowired
    private UserScheduleMapper userScheduleMapper;

    @Override
    public void addUserSchedule(UserScheduleDto userScheduleDto) {
        UserSchedule userSchedule = new UserSchedule();
        userSchedule.setUserId(userScheduleDto.getUserId());
        userSchedule.setTitle(userScheduleDto.getTitle());
        userSchedule.setStartTime(userScheduleDto.getStartTime());
        userSchedule.setEndTime(userScheduleDto.getEndTime());
        userSchedule.setDate(userScheduleDto.getDate());
        userSchedule.setType(userScheduleDto.getType());
        userScheduleMapper.insert(userSchedule);
    }

    @Override
    public void updateUserSchedule(Long id, UserScheduleDto userScheduleDto) {
        UserSchedule userSchedule = new UserSchedule();
        userSchedule.setId(id);
        userSchedule.setTitle(userScheduleDto.getTitle());
        userSchedule.setStartTime(userScheduleDto.getStartTime());
        userSchedule.setEndTime(userScheduleDto.getEndTime());
        userSchedule.setDate(userScheduleDto.getDate());
        userSchedule.setType(userScheduleDto.getType());
        userScheduleMapper.updateById(userSchedule);
    }

    @Override
    public void deleteUserSchedule(Long id) {
        userScheduleMapper.deleteById(id);
    }

    @Override
    public List<UserScheduleDto> getUserSchedule(Integer currentPage, Integer pageSize) {
        Page<UserSchedule> page = new Page<>(currentPage, pageSize);
        Page<UserSchedule> userSchedulePage = userScheduleMapper.selectPage(page, null);
        return userSchedulePage.getRecords().stream().map(userSchedule -> {
            UserScheduleDto userScheduleDto = new UserScheduleDto();
            userScheduleDto.setUserId(userSchedule.getUserId());
            userScheduleDto.setTitle(userSchedule.getTitle());
            userScheduleDto.setStartTime(userSchedule.getStartTime());
            userScheduleDto.setEndTime(userSchedule.getEndTime());
            userScheduleDto.setDate(userSchedule.getDate());
            userScheduleDto.setType(userSchedule.getType());
            return userScheduleDto;
        }).toList();
    }
}
