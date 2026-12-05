package com.junyizhu.mitdata.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.junyizhu.mitdata.domain.entity.employeesEntity;
import com.junyizhu.mitdata.domain.request.PageRequest;
import com.junyizhu.mitdata.domain.vo.empVo;
import com.junyizhu.mitdata.mapper.emp.employeesMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmpService {

    private final employeesMapper empMapper;

    public List<empVo> listAll(PageRequest request) {

        Page<employeesEntity> page = new Page<>(
                request.pageIndex(),
                request.pageSize()
        );

        Page<employeesEntity> result = empMapper.selectPage(page, null);

        return result.getRecords().stream().map(this::toEmpVo).collect(Collectors.toList());
    }

    private empVo toEmpVo(employeesEntity entity) {
        return new empVo(
                entity.getEmpNo(),
                entity.getBirthDate(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getGender(),
                entity.getHireDate()
        );
    }

}
