package com.junyizhu.mitdata.domain.request;

import jakarta.validation.constraints.NotBlank;


public record CrmCustomerRequest(

        @NotBlank(message = "客户名称不能为空")
        String name,

        @NotBlank(message = "客户电话号码不能为空")
        String phone
) {
}
