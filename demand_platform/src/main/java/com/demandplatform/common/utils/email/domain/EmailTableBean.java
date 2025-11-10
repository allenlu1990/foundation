package com.demandplatform.common.utils.email.domain;

import java.util.List;

/**
 * @author allen
 * @date 2021年08月25日 9:29
 */
public class EmailTableBean<T> {
    public String tableTitle;
    public Class<T> clazz;
    public List<T> tableDatas;
    public String tableHtml;
    public Integer width = 1000;

    public EmailTableBean(String tableTitle, Class<T> clazz, List<T> tableDatas) {
        this.tableTitle = tableTitle;
        this.clazz = clazz;
        this.tableDatas = tableDatas;
    }

    public EmailTableBean(String tableTitle, Class<T> clazz, List<T> tableDatas, int width) {
        this.tableTitle = tableTitle;
        this.clazz = clazz;
        this.tableDatas = tableDatas;
        this.width = width;
    }

    public EmailTableBean(String tableTitle, String tableHtml) {
        this.tableTitle = tableTitle;
        this.tableHtml = tableHtml;
    }
}
