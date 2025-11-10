package com.demandplatform.project.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.demandplatform.common.utils.StringUtils;
import com.demandplatform.project.system.domain.EmployeeInfo;
import com.demandplatform.project.system.mapper.EmployeeInfoApiMapper;
import com.demandplatform.project.system.service.EmployeeInfoApiService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author allen
 * @date 2022年04月28日 11:45
 */
@Service
public class EmployeeInfoApiServiceImpl implements EmployeeInfoApiService {
    @Autowired
    EmployeeInfoApiMapper employeeInfoApiMapper;

    private static final Logger log = LoggerFactory.getLogger(EmployeeInfoApiServiceImpl.class);

    @Override
    public Map<String, String> getWorkerInfo(List<String> employeeNos) {
        HashMap<String, String> noNameMap = new HashMap<>();
        employeeNos.stream()
                .filter(n -> n!= null && !n.equals("") && n.startsWith("SN"))
                .forEach(no-> {
                    String employeeName ="";
                    if (StringUtils.isNotEmpty(no)) {
                        try {
                            EmployeeInfo employeeInfo = employeeInfoApiMapper.selectOne(new LambdaQueryWrapper<EmployeeInfo>()
                                    .eq(EmployeeInfo::getEmpNo, no));
                            if(employeeInfo != null){
                                employeeName = employeeInfo.getEmpName();
                            }else {
                                employeeName = no;
                            }
                        } catch (Exception e) {
                            log.error(e.getMessage());
                        }
                        noNameMap.put(no, employeeName);
                    }
        });
        return noNameMap;
    }
}
