package com.settle.bbase01.service;

import com.settle.bbase01.mapper.CustomerMapper;
import com.settle.bbase01.vo.CustomerVo;
import com.settle.bbase01.dto.CustomerDto;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerMapper customerMapper;

    @Override
    public List<CustomerDto> getAllCustomers() {
        return customerMapper.findAllCustomers();
    }

    @Override
    public Map<String, Object> getCustomers(Map<String, Object> params) {
        List<CustomerDto> customers = customerMapper.findCustomers(params);
        int totalCount = customerMapper.countCustomers(params);
        Map<String, Object> result = new java.util.HashMap<>();
        result.put("list", customers);
        result.put("totalCount", totalCount);
        return result;
    }

    @Override
    public int getCustomerCount(Map<String, Object> params) {
        return customerMapper.countCustomers(params);
    }

    @Override
    public int createCustomer(CustomerVo customerVo) {
        return customerMapper.insertCustomer(customerVo);
    }

    @Override
    public int modifyCustomer(CustomerVo customerVo) {
        return customerMapper.updateCustomer(customerVo);
    }

    @Override
    public int removeCustomer(String customerId) {
        return customerMapper.deleteCustomer(customerId);
    }
}