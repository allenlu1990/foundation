package com.demandplatform.project.business.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.demandplatform.common.utils.DateUtils;
import com.demandplatform.common.utils.SecurityUtils;
import com.demandplatform.common.utils.poi.ExcelUtil;
import com.demandplatform.framework.aspectj.lang.annotation.Log;
import com.demandplatform.framework.aspectj.lang.enums.BusinessType;
import com.demandplatform.framework.web.controller.BaseController;
import com.demandplatform.framework.web.domain.AjaxResult;
import com.demandplatform.framework.web.page.TableDataInfo;
import com.demandplatform.project.business.domain.DemandTaskInfo;
import com.demandplatform.project.business.service.IDemandTaskInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 需求任务信息Controller
 * 
 * @author shancf
 * @date 2023-01-05
 */
@RestController
@RequestMapping("/business/demandInfo")
public class DemandTaskInfoController extends BaseController
{
    @Autowired
    private IDemandTaskInfoService demandTaskInfoService;

    /**
     * 查询需求任务信息列表(分页)
     */
    @GetMapping("/list")
    public TableDataInfo list(DemandTaskInfo demandTaskInfo)
    {
        IPage page = initPage();
        return getDataTable(demandTaskInfoService.selectDemandTaskInfoList(page, demandTaskInfo));
    }

    /**
     * 查询需求任务信息列表(分页)
     */
    @GetMapping("/listNoPage")
    public TableDataInfo listNoPage(DemandTaskInfo demandTaskInfo)
    {
        return getDataTable(demandTaskInfoService.selectDemandTaskInfoList(demandTaskInfo));
    }

    /**
     * 导出需求任务信息列表
     */
    @Log(title = "需求任务信息", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(DemandTaskInfo demandTaskInfo)
    {
        List<DemandTaskInfo> list = demandTaskInfoService.selectDemandTaskInfoList(demandTaskInfo);
        ExcelUtil<DemandTaskInfo> util = new ExcelUtil<DemandTaskInfo>(DemandTaskInfo.class);
        return util.exportExcel(list, "demandInfo");
    }

    /**
     * 获取需求任务信息详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(demandTaskInfoService.selectDemandTaskInfoById(id));
    }

    /**
     * 新增需求任务信息
     */
    @Log(title = "需求任务信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DemandTaskInfo demandTaskInfo)
    {
        demandTaskInfo.setCreateBy(SecurityUtils.getUsername());
        demandTaskInfo.setCreateTime(DateUtils.getNowDate());
        return toAjax(demandTaskInfoService.save(demandTaskInfo));
    }

    /**
     * 修改需求任务信息
     */
    @Log(title = "需求任务信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DemandTaskInfo demandTaskInfo)
    {
        demandTaskInfo.setUpdateBy(SecurityUtils.getUsername());
        demandTaskInfo.setUpdateTime(DateUtils.getNowDate());
        return toAjax(demandTaskInfoService.updateById(demandTaskInfo));
    }

    /**
     * 删除需求任务信息
     */
    @Log(title = "需求任务信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable List<Long> ids)
    {
        return toAjax(demandTaskInfoService.removeByIds(ids));
    }

    @GetMapping("/importTemplate")
    public AjaxResult importTemplate() {
        ExcelUtil<DemandTaskInfo> util = new ExcelUtil<DemandTaskInfo>(DemandTaskInfo.class);
        return util.importTemplateExcel("需求任务信息");
    }

    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception {
        ExcelUtil<DemandTaskInfo> util = new ExcelUtil<>(DemandTaskInfo.class);
        List<DemandTaskInfo> demandTaskInfoList = util.importExcel(file.getInputStream());
        String message = demandTaskInfoService.importData(demandTaskInfoList);
        return AjaxResult.success(message);
    }
}
