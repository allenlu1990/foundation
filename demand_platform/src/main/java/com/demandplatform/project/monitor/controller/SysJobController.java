package com.demandplatform.project.monitor.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.demandplatform.common.exception.job.TaskException;
import com.demandplatform.common.utils.poi.ExcelUtil;
import com.demandplatform.framework.aspectj.lang.annotation.Log;
import com.demandplatform.framework.aspectj.lang.enums.BusinessType;
import com.demandplatform.framework.web.controller.BaseController;
import com.demandplatform.framework.web.domain.AjaxResult;
import com.demandplatform.framework.web.page.TableDataInfo;
import com.demandplatform.project.monitor.domain.SysJob;
import com.demandplatform.project.monitor.service.ISysJobService;
import org.quartz.SchedulerException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 调度任务信息操作处理
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/monitor/job")
public class SysJobController extends BaseController {
    @Autowired
    private ISysJobService jobService;

    /**
     * 查询定时任务列表(分页)
     */
    @GetMapping("/list")
    public TableDataInfo list(SysJob sysJob) {
        Page page = initPage();
        return getDataTable(jobService.selectJobList(page, sysJob));
    }

    /**
     * 查询定时任务列表(不分页)
     */
    @GetMapping("/listNoPage")
    public TableDataInfo listNoPage(SysJob sysJob) {
        return getDataTable(jobService.selectJobList(sysJob));
    }

    /**
     * 导出定时任务列表
     */
    @Log(title = "定时任务", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(SysJob sysJob) {
        List<SysJob> list = jobService.selectJobList(sysJob);
        ExcelUtil<SysJob> util = new ExcelUtil<SysJob>(SysJob.class);
        return util.exportExcel(list, "定时任务");
    }

    /**
     * 获取定时任务详细信息
     */
    @GetMapping(value = "/{jobId}")
    public AjaxResult getInfo(@PathVariable("jobId") Long jobId) {
        return AjaxResult.success(jobService.getById(jobId));
    }

    /**
     * 新增定时任务
     */
    @Log(title = "定时任务", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysJob sysJob) throws SchedulerException, TaskException {
        return toAjax(jobService.insertJob(sysJob));
    }

    /**
     * 修改定时任务
     */
    @Log(title = "定时任务", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysJob sysJob) throws SchedulerException, TaskException {
        return toAjax(jobService.updateJob(sysJob));
    }

    /**
     * 定时任务状态修改
     */
    @Log(title = "定时任务", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public AjaxResult changeStatus(@RequestBody SysJob job) throws SchedulerException {
        SysJob newJob = jobService.getById(job.getJobId());
        newJob.setStatus(job.getStatus());
        return toAjax(jobService.changeStatus(newJob));
    }

    /**
     * 定时任务立即执行一次
     */
    @Log(title = "定时任务", businessType = BusinessType.UPDATE)
    @PutMapping("/run")
    public AjaxResult run(@RequestBody SysJob job) throws SchedulerException {
        jobService.run(job);
        return AjaxResult.success();
    }

    /**
     * 删除定时任务
     */
    @Log(title = "定时任务", businessType = BusinessType.DELETE)
    @DeleteMapping("/{jobIds}")
    public AjaxResult remove(@PathVariable List<Long> jobIds) throws SchedulerException, TaskException {
        List<SysJob> sysJobs = jobService.listByIds(jobIds);
        Long[] collectionJobs = sysJobs.stream().filter(job -> "3".equals(job.getJobType()))
                .map(SysJob::getJobId).toArray(Long[]::new);
        Long[] systemJobs = sysJobs.stream().filter(job -> !"3".equals(job.getJobType()))
                .map(SysJob::getJobId).toArray(Long[]::new);
        if (systemJobs.length > 0) {
            jobService.deleteJobByIds(systemJobs);
        }
        return AjaxResult.success();
    }
}
