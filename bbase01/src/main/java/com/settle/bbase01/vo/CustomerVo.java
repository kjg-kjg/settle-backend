package com.settle.bbase01.vo;

import lombok.Data;
import java.util.Date;

@Data
public class CustomerVo {
private String customerId;
private String name;
private String email;
private String gender;
private Integer age;
private Date joinDate;
private Date leaveDate;
private String jobCode;
}
