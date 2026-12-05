package com.junyizhu.mitdata.domain.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record PageRequest(

                @NotNull(message = "页码不能为空") @Min(value = 1, message = "页码不能小于1") Integer pageIndex,

                @NotNull(message = "每页条数不能为空") @Min(value = 1, message = "条数不能小于1") @Max(value = 100, message = "每页条数不能大于100") Integer pageSize) {

}
