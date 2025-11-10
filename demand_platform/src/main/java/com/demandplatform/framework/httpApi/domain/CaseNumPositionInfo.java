package com.demandplatform.framework.httpApi.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 工单位置信息 实体
 *
 * @author shancf
 * @date 2022-12-19
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CaseNumPositionInfo {

    private String factory;

    private String caseNum;

    private String areaCode;

    private String dataName;

}