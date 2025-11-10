package com.demandplatform.project.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.demandplatform.common.utils.SecurityUtils;
import com.demandplatform.common.utils.poi.ExcelUtil;
import com.demandplatform.framework.web.controller.BaseController;
import com.demandplatform.framework.web.domain.AjaxResult;
import com.demandplatform.framework.web.page.TableDataInfo;
import com.demandplatform.project.system.domain.SysDictData;
import com.demandplatform.project.system.service.ISysDictDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * 数据字典信息
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/system/dict/data")
public class SysDictDataController extends BaseController {
    @Autowired
    private ISysDictDataService dictDataService;

    @GetMapping("/list")
    public TableDataInfo list(SysDictData dictData) {
        Page page = initPage();
        return getDataTable(dictDataService.selectDictDataList(page, dictData));
    }

    @GetMapping("/listNoPage")
    public TableDataInfo listNoPage(SysDictData dictData) {
        return getDataTable(dictDataService.selectDictDataList(dictData));
    }

    @GetMapping("/export")
    public AjaxResult export(SysDictData dictData) {
        List<SysDictData> list = dictDataService.selectDictDataList(dictData);
        ExcelUtil<SysDictData> util = new ExcelUtil<SysDictData>(SysDictData.class);
        return util.exportExcel(list, "字典数据");
    }

    /**
     * 查询字典数据详细
     */
    @GetMapping(value = "/{dictCode}")
    public AjaxResult getInfo(@PathVariable Long dictCode) {
        return AjaxResult.success(dictDataService.getById(dictCode));
    }

    /**
     * 根据字典类型查询字典数据信息
     */
    @GetMapping(value = "/dictType/{dictType}")
    public AjaxResult dictType(@PathVariable String dictType) {
        return AjaxResult.success(dictDataService.selectDictDataByType(dictType));
    }

    /**
     * 新增字典类型
     */
    @PostMapping
    public AjaxResult add(@Validated @RequestBody SysDictData dict) {
        dict.setCreateBy(SecurityUtils.getUsername());
        dict.setCreateTime(new Date());
        return toAjax(dictDataService.save(dict));
    }

    /**
     * 修改保存字典类型
     */
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody SysDictData dict) {
        dict.setUpdateBy(SecurityUtils.getUsername());
        dict.setUpdateTime(new Date());
        return toAjax(dictDataService.updateById(dict));
    }

    /**
     * 删除字典类型
     */
    @DeleteMapping("/{dictCodes}")
    public AjaxResult remove(@PathVariable List<String> dictCodes) {
        return toAjax(dictDataService.removeByIds(dictCodes));
    }
}
