package com.junyizhu.mitdata.service;

import com.junyizhu.mitdata.domain.entity.CrmCustomerEntity;
import com.junyizhu.mitdata.domain.request.PageRequest;
import com.junyizhu.mitdata.domain.request.CrmCustomerRequest;
import com.junyizhu.mitdata.domain.vo.CrmCustomerVo;
import com.junyizhu.mitdata.exception.CrmCustomerException;
import com.junyizhu.mitdata.mapper.mit.CrmCustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CrmCustomerService {

    private final CrmCustomerMapper crmCustomerMapper;
    private CrmCustomerMapper erpCustomerMapper;

    // 查询客户列表
    public List<CrmCustomerVo> getCustomerList(PageRequest request) {

        List<CrmCustomerEntity> crmCustomerEntities = crmCustomerMapper.selectList(null);

        if (crmCustomerEntities.isEmpty()) {
            throw new CrmCustomerException("数据库没有查询到客户数据");
        }

        return crmCustomerEntities.stream().map(this::toVo).toList();
    }

    private CrmCustomerVo toVo(CrmCustomerEntity crmCustomerEntity) {

        return new CrmCustomerVo(
                crmCustomerEntity.getName(),
                crmCustomerEntity.getPhone());
    }

    public CrmCustomerVo saveCustomer(CrmCustomerRequest crmCustomerRequest) {

        validateCustomerRequest(crmCustomerRequest);

        CrmCustomerEntity entity = toEntity(crmCustomerRequest);

        int affectedRows = crmCustomerMapper.insert(entity);

        if (affectedRows != 0) {
            throw new CrmCustomerException("CRM客户新增失败");
        }

        return toVo(entity);
    }

    private void validateCustomerRequest(CrmCustomerRequest customerRequest) {

        if (customerRequest == null) {
            throw new CrmCustomerException("CMR客户新增参数不能为空");
        }

        if (customerRequest.name() == null || customerRequest.name().isBlank()) {
            throw new CrmCustomerException("客户名称不能为空");
        }
    }

    private CrmCustomerEntity toEntity(CrmCustomerRequest request) {

        return new CrmCustomerEntity(request.name(), request.phone());
    }
}
