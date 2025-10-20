package com.settle.bbase01.service;

import com.settle.bbase01.mapper.JobMapper;
import com.settle.bbase01.vo.JobVo;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {

    private final JobMapper jobMapper;

    @Override
    public List<JobVo> getAllJobs() {
        return jobMapper.findAllJobs();
    }
    @Override
    public JobVo getJobByCode(String jobCode) {
        return jobMapper.findJobByCode(jobCode);
    }
    @Override
    public Map<String, Object> getJobs(Map<String, Object> params) {
        
        List<JobVo> jobs = jobMapper.findJobs(params);
        int totalCount = jobMapper.countJobs(params);
        Map<String, Object> result = new java.util.HashMap<>();
        result.put("list", jobs);
        result.put("totalCount", totalCount);
        return result;

    }
    @Override
    public int getJobCount(Map<String, Object> params) {
        return jobMapper.countJobs(params);
    }
    @Override
    public int createJob(JobVo jobVo) {
        return jobMapper.insertJob(jobVo);
    }
    @Override
    public int modifyJob(JobVo jobVo) {
        return jobMapper.updateJob(jobVo);
    }
    @Override
    public int removeJob(String jobCode) {
        return jobMapper.deleteJob(jobCode);
    }
}
