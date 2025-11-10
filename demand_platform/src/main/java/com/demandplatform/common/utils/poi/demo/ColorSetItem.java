package com.demandplatform.common.utils.poi.demo;

import com.demandplatform.framework.aspectj.lang.annotation.Excel;
import org.apache.poi.ss.usermodel.IndexedColors;

/**
 * 测试Excel导出用
 * @author shancf
 * @date 2022/02/17 09:43
 **/
public class ColorSetItem {

    @Excel(name = "编号", cellType = Excel.ColumnType.NUMERIC)
    private int num;

    @Excel(name = "姓名", colorStyleType = Excel.ColorStyleType.COL_COLOR, colColor = IndexedColors.ORANGE)
    private String name;

    private int targetAge = 20;

    @Excel(name = "年龄", cellType = Excel.ColumnType.NUMERIC, colorStyleType = Excel.ColorStyleType.COMPARE_COLOR, compareWithAttrName = "targetAge", compareType = Excel.CompareType.GTR)
    private int age;

    @Excel(name = "性别", readConverterExp = "M=男,W=女")
    private String sex;

    public ColorSetItem(int num, String name, int age, String sex) {
        this.num = num;
        this.name = name;
        this.age = age;
        this.sex = sex;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public int getTargetAge() {
        return targetAge;
    }

    public void setTargetAge(int targetAge) {
        this.targetAge = targetAge;
    }
}
