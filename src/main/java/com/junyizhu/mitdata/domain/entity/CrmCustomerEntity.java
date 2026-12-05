package com.junyizhu.mitdata.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;

@TableName("Crmcustome")
@Getter
public class CrmCustomerEntity {


    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String phone;


    public CrmCustomerEntity(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

}
