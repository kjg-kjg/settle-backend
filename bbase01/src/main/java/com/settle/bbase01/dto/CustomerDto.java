package com.settle.bbase01.dto;

import lombok.Data;
import java.util.Date;

@Data
public class CustomerDto {
    private String customerId;
    private String name;
    private String email;
    private String gender;
    private Integer age;
    private Date joinDate;
    private Date leaveDate;
    private String jobCode;
    private String jobName;
}
