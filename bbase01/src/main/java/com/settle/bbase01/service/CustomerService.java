package com.settle.bbase01.service;

import com.settle.bbase01.vo.CustomerVo;
import com.settle.bbase01.dto.CustomerDto;
import java.util.List;
import java.util.Map;

public interface CustomerService {
    // 전체 리스트
    List<CustomerDto> getAllCustomers();
    // 검색 리스트
    Map<String, Object> getCustomers(Map<String, Object> params);
    // 검색 리스트 카운트
    int getCustomerCount(Map<String, Object> params);
    // 등록
    int createCustomer(CustomerVo customerVo);
    // 수정
    int modifyCustomer(CustomerVo customerVo);
    // 삭제
    int removeCustomer(String customerId);
    
}
