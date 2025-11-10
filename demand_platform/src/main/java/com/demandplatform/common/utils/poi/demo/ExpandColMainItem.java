package com.demandplatform.common.utils.poi.demo;

import com.demandplatform.framework.aspectj.lang.annotation.Excel;

import java.util.ArrayList;
import java.util.List;

public class ExpandColMainItem {

    @Excel(name="项目名称", orderNum = 0)
    private String projectName;
    @Excel(name="项目编号", orderNum = 1)
    private String projectCode;
    @Excel(orderNum = 2, isList= true, listDataShowType = Excel.ListDataShowType.ALL_LABEL)
    private List<ExpandColChildItem> expandColChildItemList;

    public ExpandColMainItem() {
        expandColChildItemList = new ArrayList<>();
    }

    public ExpandColMainItem(String projectName, List<ExpandColChildItem> expandColChildItemList) {
        this.projectName = projectName;
        this.expandColChildItemList = expandColChildItemList;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getProjectCode() {
        return projectCode;
    }

    public void setProjectCode(String projectCode) {
        this.projectCode = projectCode;
    }

    public List<ExpandColChildItem> getDateDataItemList() {
        return expandColChildItemList;
    }

    public void setDateDataItemList(List<ExpandColChildItem> expandColChildItemList) {
        this.expandColChildItemList = expandColChildItemList;
    }
}
