package com.demandplatform.project.base.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.demandplatform.common.constant.UserConstants;
import com.demandplatform.common.utils.poi.ExcelUtil;
import com.demandplatform.framework.web.controller.BaseController;
import com.demandplatform.framework.web.domain.AjaxResult;
import com.demandplatform.framework.web.page.TableDataInfo;
import com.demandplatform.project.base.domain.FactoryInfo;
import com.demandplatform.project.base.service.IFactoryInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 工厂信息Controller
 *
 * @author shancf
 * @date 2022/03/02 14:40
 **/
@RestController
@RequestMapping("/base/factory")
public class FactoryInfoController extends BaseController {
    @Autowired
    private IFactoryInfoService factoryInfoService;

    /**
     * 查询工厂信息列表(分页)
     */
    @GetMapping("/list")
    public TableDataInfo list(FactoryInfo factoryInfo) {
        Page page = initPage();
        return getDataTable(factoryInfoService.selectFactoryInfoList(page, factoryInfo));
    }

    /**
     * 查询工厂信息列表(不分页)
     */
    @GetMapping("/listNoPage")
    public TableDataInfo listNoPage(FactoryInfo factoryInfo) {
        return getDataTable(factoryInfoService.selectFactoryInfoList(factoryInfo));
    }

    /**
     * 导出工厂信息列表
     */
    @GetMapping("/export")
    public AjaxResult export(FactoryInfo factoryInfo) {
        List<FactoryInfo> list = factoryInfoService.selectFactoryInfoList(factoryInfo);
        ExcelUtil<FactoryInfo> util = new ExcelUtil<FactoryInfo>(FactoryInfo.class);
        return util.exportExcel(list, "factoryInfo");
    }

    /**
     * 获取工厂信息详细信息
     */
    @GetMapping(value = "/{factoryId}")
    public AjaxResult getInfo(@PathVariable("factoryId") Long factoryId) {
        return AjaxResult.success(factoryInfoService.selectFactoryInfoById(factoryId));
    }

    /**
     * 新增工厂信息
     */
    @PostMapping
    public AjaxResult add(@RequestBody FactoryInfo factoryInfo) {
        if (UserConstants.NOT_UNIQUE.equals(factoryInfoService.checkFactoryInfoUnique(factoryInfo))) {
            return AjaxResult.error("新增工厂'" + factoryInfo.getFactoryName() + "'失败，工厂已存在！");
        }
        return toAjax(factoryInfoService.insertFactoryInfo(factoryInfo));
    }

    /**
     * 修改工厂信息
     */
    @PutMapping
    public AjaxResult edit(@RequestBody FactoryInfo factoryInfo) {
        if (UserConstants.NOT_UNIQUE.equals(factoryInfoService.checkFactoryInfoUnique(factoryInfo))) {
            return AjaxResult.error("修改工厂'" + factoryInfo.getFactoryName() + "'失败，工厂已存在！");
        }
        return toAjax(factoryInfoService.updateFactoryInfo(factoryInfo));
    }

    /**
     * 删除工厂信息
     */
    @DeleteMapping("/{factoryIds}")
    public AjaxResult remove(@PathVariable Long[] factoryIds) {
        return toAjax(factoryInfoService.deleteFactoryInfoByIds(factoryIds));
    }

    /**
     * 加载对应角色工厂列表树
     */
    @GetMapping(value = "/roleFactorySelect/{roleId}")
    public AjaxResult roleFactorySelect(@PathVariable("roleId") Long roleId) {
        List<FactoryInfo> factoryInfos = factoryInfoService.selectFactoryInfoList(new FactoryInfo());
        AjaxResult ajax = AjaxResult.success();
        ajax.put("checkedKeys", factoryInfoService.selectFactoryIdListByRoleId(roleId));
        ajax.put("factoryInfos", factoryInfos);
        return ajax;
    }
}