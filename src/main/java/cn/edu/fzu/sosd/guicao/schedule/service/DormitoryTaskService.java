package cn.edu.fzu.sosd.guicao.schedule.service;

import cn.edu.fzu.sosd.guicao.schedule.dto.DormitoryTaskDto;

import java.util.List;

public interface DormitoryTaskService {
    void createDormitoryTask(DormitoryTaskDto dormitoryTaskDto);

    void deleteDormitoryTask(Long id);

    void updateDormitoryTask(Long id, DormitoryTaskDto taskDto);

    List<DormitoryTaskDto> getDormitoryTask(Integer currentPage, Integer pageSize);
}
