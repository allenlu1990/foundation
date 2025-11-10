package com.demandplatform.common.utils.poi.demo;

import com.demandplatform.framework.aspectj.lang.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExpandColChildItem {

    @Excel(dataAttr = Excel.DataAttr.TITLE)
    private String date;

    @Excel(name="成功数量")
    private Double successNum;

    @Excel(name="失败数量")
    private Double failNum;

    @Excel(name="总数")
    private Double total;

}
