package com.demandplatform.common.utils.poi.demo;

import com.demandplatform.common.utils.poi.ExcelUtil;

import java.util.ArrayList;
import java.util.List;

public class ExpandColExport {

    public static void main(String[] args) {
        ExcelUtil excelUtil = new ExcelUtil(ExpandColMainItem.class, ExpandColChildItem.class);

        List<ExpandColChildItem> expandColChildItems = new ArrayList<>();
        expandColChildItems.add(new ExpandColChildItem("2021-12-01", 201.0, 101.0, 302.0));
        expandColChildItems.add(new ExpandColChildItem("2021-12-02", 202.0, 102.0, 304.0));
        expandColChildItems.add(new ExpandColChildItem("2021-12-03", 203.0, 103.0, 306.0));

        List<ExpandColMainItem> items = new ArrayList<>();
        items.add(new ExpandColMainItem("A", expandColChildItems));

        List<String> dateList = new ArrayList();
        dateList.add("2021-12-01");
        dateList.add("2021-12-02");
        dateList.add("2021-12-03");
        dateList.add("2021-12-04");

        excelUtil.exportExcel(items, "测试", dateList);

    }

}
