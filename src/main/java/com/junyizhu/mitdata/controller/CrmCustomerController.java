package com.junyizhu.mitdata.controller;

import com.junyizhu.mitdata.domain.request.PageRequest;
import com.junyizhu.mitdata.domain.request.CrmCustomerRequest;
import com.junyizhu.mitdata.domain.vo.CrmCustomerVo;
import com.junyizhu.mitdata.service.CrmCustomerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/crm/customes")
@RequiredArgsConstructor
public class CrmCustomerController {

    private final CrmCustomerService crmCustomerService;

    // 查询客户列表
    @GetMapping("/list")
    public List<CrmCustomerVo> getCustomerList(@Valid @ModelAttribute PageRequest request) {
        return crmCustomerService.getCustomerList(request);
    }

    // 新增客户
    @PostMapping("/save")
    public CrmCustomerVo saveCustomer(CrmCustomerRequest crmCustomerRequest) {

        return crmCustomerService.saveCustomer(crmCustomerRequest);
    }

}
