package com.demandplatform.common.utils.poi.demo;

import com.demandplatform.common.utils.poi.ExcelUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * 测试Excel导出带颜色
 * @author shancf
 * @date 2022/02/17 15:49
 **/
public class ColorSetExport {
    public static void main(String[] args) {
        List<ColorSetItem> colorSetItems = new ArrayList<>();
        colorSetItems.add(new ColorSetItem(1, "张三", 18, "M"));
        colorSetItems.add(new ColorSetItem(2, "李四", 19, "W"));
        colorSetItems.add(new ColorSetItem(5, "李四五", 20, "W"));
        colorSetItems.add(new ColorSetItem(6, "王五", 23, "M"));
        colorSetItems.add(new ColorSetItem(7, "赵六", 24, "M"));
        ExcelUtil<ColorSetItem> util = new ExcelUtil<>(ColorSetItem.class);
        util.exportExcel(colorSetItems, "学生信息");
    }
}

