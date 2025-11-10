package com.demandplatform.framework.web.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * 合并树形结构 实体
 *
 * @author shancf
 * @date 2022-05-12
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TreeMergeEntity {

    private Long id;

    private String code;

    private String label;

    private String belongType; // "D" 部门,"U" 用户

    private List<TreeMergeEntity> children;

    public TreeMergeEntity(Long id, String label, String belongType) {
        this.id = id;
        this.label = label;
        this.belongType = belongType;
        this.children = new ArrayList<>();
    }

    public TreeMergeEntity(Long id, String code, String label, String belongType) {
        this.id = id;
        this.code = code;
        this.label = label;
        this.belongType = belongType;
        this.children = new ArrayList<>();
    }
}