package com.sky.controller.admin;

import com.sky.constant.JwtClaimsConstant;
import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.properties.JwtProperties;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.EmployeeService;
import com.sky.utils.JwtUtil;
import com.sky.vo.EmployeeLoginVO;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 员工管理
 */
@RestController
@RequestMapping("/admin/employee")
@Slf4j
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private JwtProperties jwtProperties;

    /**
     * 登录
     *
     * @param employeeLoginDTO
     * @return
     */
    @PostMapping("/login")
    public Result<EmployeeLoginVO> login(@RequestBody EmployeeLoginDTO employeeLoginDTO) {
        log.info("员工登录：{}", employeeLoginDTO);

        Employee employee = employeeService.login(employeeLoginDTO);

        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.EMP_ID, employee.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        EmployeeLoginVO employeeLoginVO = EmployeeLoginVO.builder()
                .id(employee.getId())
                .userName(employee.getUsername())
                .name(employee.getName())
                .token(token)
                .build();

        return Result.success(employeeLoginVO);
    }

    /**
     * 退出
     *
     * @return
     */
    @PostMapping("/logout")
    public Result<String> logout() {
        return Result.success();
    }
    @ApiOperation(value = "添加员工")
    @PostMapping
    public Result insertNewEmp(@RequestBody EmployeeDTO employeeDTO){
        employeeService.insertNewEmp(employeeDTO);
        return Result.success();

    }
    @GetMapping("/page")
    @ApiOperation(value = "分页查询")
    public Result SelectByPage(EmployeePageQueryDTO employeePageQueryDTO){
        PageResult pageResult = employeeService.SelectByPage(employeePageQueryDTO);
        return Result.success(pageResult);
    }
@PostMapping("/status/{status}")
    public Result useOrStop(@PathVariable("status") Integer status,@RequestParam("id") Long id){
        employeeService.useOrStop(status,id);
        return Result.success();
    }
@GetMapping("/{id}")
@ApiOperation(value = "根据ID查询")
    public Result selectById(@PathVariable Long id){
        Employee employee = employeeService.selectById(id);
        return Result.success(employee);
    };
    @PutMapping
    @ApiOperation(value = "修改员工信息")
    public Result updateEmpMessage(@RequestBody Employee employee){
        employeeService. updateEmpMessage(employee);
        return Result.success();
    }

}
