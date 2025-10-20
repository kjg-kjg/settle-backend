package com.settle.bbase01.service;

import com.settle.bbase01.vo.JobVo;
import java.util.List;
import java.util.Map;

public interface JobService {
    // 전체 리스트
    List<JobVo> getAllJobs();
    // 코드로 조회
    JobVo getJobByCode(String jobCode);
    // 검색 리스트
    Map<String, Object> getJobs(Map<String, Object> params);
    // 검색 리스트 카운트
    int getJobCount(Map<String, Object> params);
    // 등록
    int createJob(JobVo jobVo);
    // 수정
    int modifyJob(JobVo jobVo);
    // 삭제
    int removeJob(String jobCode);
}
