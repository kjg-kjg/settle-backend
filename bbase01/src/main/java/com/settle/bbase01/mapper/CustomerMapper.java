package com.settle.bbase01.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.settle.bbase01.vo.CustomerVo;
import com.settle.bbase01.dto.CustomerDto;
import java.util.List;
import java.util.Map;

@Mapper
public interface CustomerMapper {
    // 전체 리스트
    List<CustomerDto> findAllCustomers();
    // 검색 리스트
    List<CustomerDto> findCustomers(Map<String, Object> params);
    // 검색 리스트 카운트
    int countCustomers(Map<String, Object> params);
    // 등록
    int insertCustomer(CustomerVo customerVo);
    // 수정
    int updateCustomer(CustomerVo customerVo);
    // 삭제
    int deleteCustomer(String customerId);
}
