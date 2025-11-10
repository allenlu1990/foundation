package com.demandplatform.project.system.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author allen
 * @date 2021年08月19日 14:04
 */
@Data
@NoArgsConstructor
@TableName(value = "scc_worker_info")
public class EmployeeInfo {
          private String  empNo     ;
          private String  empName    ;
          @TableField(value = "card_id")
          private String  cardID     ;
          private String  cardDixNo  ;
          @TableField(value = "emp_status_no")
          private String  empStatusNo;
          private String  jobName    ;
          private String  typName    ;
          private String  deptName    ;
          @TableField(exist = false)
          private String factoryName;
          @TableField(exist = false)
          private String currentDayClass;
          @TableField(exist = false)
          private String nextDayClass;
}
