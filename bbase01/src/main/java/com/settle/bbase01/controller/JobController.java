package com.settle.bbase01.controller;

import com.settle.bbase01.service.JobService;
import com.settle.bbase01.vo.JobVo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class JobController {
    
    private final JobService jobService;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getJobs(
        @RequestParam(required = false) String jobName,
        @RequestParam(defaultValue = "1") int page,
        @RequestParam(defaultValue = "5") int size
        ) {
            int offset = (page - 1) * size;
            Map<String, Object> params = new java.util.HashMap<>();
            if (jobName != null && !jobName.isEmpty()) {
                params.put("jobName", jobName);
            }
            params.put("offset", offset);
            params.put("limit", size);

            Map<String, Object> result = jobService.getJobs(params);
            return ResponseEntity.ok(result);
    }
    @GetMapping("/all")
    public ResponseEntity<List<JobVo>> getAllJobs() {
        List<JobVo> jobs = jobService.getAllJobs();
        return ResponseEntity.ok(jobs);
    }
    @PostMapping
    public ResponseEntity<Void> createJob(@RequestBody JobVo jobVo) {
        jobService.createJob(jobVo);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> modifyJob(@RequestBody JobVo jobVo) {
        jobService.modifyJob(jobVo);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{jobCode}")
    public ResponseEntity<Void> removeJob(@PathVariable String jobCode) {
        jobService.removeJob(jobCode);
        return ResponseEntity.ok().build();
    }
}
