package com.demandplatform.framework.web.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.io.Serializable;
import java.util.*;

/**
 * Entity基类
 *
 * @author ruoyi
 */
@Data
public class BaseQueryEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 搜索值
     */
    @TableField(exist = false)
    private String searchValue;

    /**
     * 数据权限
     */
    @TableField(exist = false)
    private String dataScope;

    /**
     * 开始时间
     */
    @JsonIgnore
    @TableField(exist = false)
    private String beginTime;

    /**
     * 结束时间
     */
    @JsonIgnore
    @TableField(exist = false)
    private String endTime;

    @JsonIgnore
    @TableField(exist = false)
    private Integer limitLine;

    /**
     * 请求参数
     */
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 有权限的工厂
     */
    @TableField(exist = false)
    private Set<Long> factoryIdList;

    public Map<String, Object> getParams() {
        if (params == null) {
            params = new HashMap<>();
        }
        return params;
    }

    public void setParams(Map<String, Object> params) {
        this.params = params;
    }

    public Set<Long> getFactoryIdList() {
        if (factoryIdList == null) {
            factoryIdList = new HashSet<>();
        }
        return factoryIdList;
    }
}
