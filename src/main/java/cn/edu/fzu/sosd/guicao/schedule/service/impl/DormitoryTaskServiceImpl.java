package cn.edu.fzu.sosd.guicao.schedule.service.impl;

import cn.edu.fzu.sosd.guicao.schedule.dto.DormitoryTaskDto;
import cn.edu.fzu.sosd.guicao.schedule.entity.DormitoryTask;
import cn.edu.fzu.sosd.guicao.schedule.mapper.DormitoryTaskMapper;
import cn.edu.fzu.sosd.guicao.schedule.service.DormitoryTaskService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DormitoryTaskServiceImpl implements DormitoryTaskService {

    @Autowired
    private DormitoryTaskMapper dormitoryTaskMapper;

    @Override
    public void createDormitoryTask(DormitoryTaskDto dormitoryTaskDto) {
        DormitoryTask dormitoryTask = new DormitoryTask();
        dormitoryTask.setDormitory(dormitoryTaskDto.getDormitory());
        dormitoryTask.setTaskId(dormitoryTaskDto.getTaskId());
        dormitoryTask.setStartTime(dormitoryTaskDto.getStartTime());
        dormitoryTask.setEndTime(dormitoryTaskDto.getEndTime());
        dormitoryTaskMapper.insert(dormitoryTask);
    }

    @Override
    public void deleteDormitoryTask(Long id) {
        dormitoryTaskMapper.deleteById(id);
    }

    @Override
    public void updateDormitoryTask(Long id, DormitoryTaskDto taskDto) {
        DormitoryTask dormitoryTask = new DormitoryTask();
        dormitoryTask.setId(id);
        dormitoryTask.setDormitory(taskDto.getDormitory());
        dormitoryTask.setTaskId(taskDto.getTaskId());
        dormitoryTask.setStartTime(taskDto.getStartTime());
        dormitoryTask.setEndTime(taskDto.getEndTime());
        dormitoryTaskMapper.updateById(dormitoryTask);
    }

    @Override
    public List<DormitoryTaskDto> getDormitoryTask(Integer currentPage, Integer pageSize) {
        Page<DormitoryTask> page = new Page<>(currentPage, pageSize);
        Page<DormitoryTask> resultPage = dormitoryTaskMapper.selectPage(page, null);
        return resultPage.getRecords().stream().map(task -> {
            DormitoryTaskDto dto = new DormitoryTaskDto();
            dto.setDormitory(task.getDormitory());
            dto.setTaskId(task.getTaskId());
            dto.setStartTime(task.getStartTime());
            dto.setEndTime(task.getEndTime());
            return dto;
        }).toList();
    }
}
