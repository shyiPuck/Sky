package com.sky.service;

import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.result.PageResult;

public interface EmployeeService {

    /**
     * 员工登录
     * @param employeeLoginDTO
     * @return
     */
    Employee login(EmployeeLoginDTO employeeLoginDTO);

    void insertNewEmp(EmployeeDTO employeeDTO);

    PageResult SelectByPage(EmployeePageQueryDTO employeePageQueryDTO);

    void useOrStop(Integer status, Long id);

    Employee selectById(Long id);

    void updateEmpMessage(Employee employee);

}
