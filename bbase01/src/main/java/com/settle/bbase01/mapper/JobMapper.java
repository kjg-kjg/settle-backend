package com.settle.bbase01.mapper;

import org.apache.ibatis.annotations.Mapper;
import com.settle.bbase01.vo.JobVo;

import java.util.List;
import java.util.Map;

@Mapper
public interface JobMapper {
    // 전체 리스트
    List<JobVo> findAllJobs();
    // 코드로 조회
    JobVo findJobByCode(String jobCode);
    // 검색 리스트
    Map<String, Object> findJobs(Map<String, Object> params);
    // 검색 리스트 카운트
    int countJobs(Map<String, Object> params);
    // 등록
    int insertJob(JobVo jobVo);
    // 수정
    int updateJob(JobVo jobVo);
    // 삭제
    int deleteJob(String jobCode);
}
