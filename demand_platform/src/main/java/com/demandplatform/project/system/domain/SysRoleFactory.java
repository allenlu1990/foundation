package com.demandplatform.project.system.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 角色和工厂关联 sys_role_factory
 *
 * @author ruoyi
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "sys_role_factory")
public class SysRoleFactory {
    /**
     * 角色ID
     */
    private Long roleId;

    /**
     * 部门ID
     */
    private Long factoryId;

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE).append("roleId", getRoleId())
                .append("factoryId", getFactoryId()).toString();
    }
}
