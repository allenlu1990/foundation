package com.demandplatform.project.system.service;


import java.util.List;
import java.util.Map;

public interface EmployeeInfoApiService {

    Map<String, String> getWorkerInfo(List<String> employeeNos);
}
