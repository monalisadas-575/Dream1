package com.FactoryWebsite.Dream.controller;


import com.FactoryWebsite.Dream.dto.EmployeeDTO;
import com.FactoryWebsite.Dream.dto.FactoryDTO;
import com.FactoryWebsite.Dream.service.FactoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/india/factory")
public class FactoryController {
    public FactoryService factoryService;

    public FactoryController(FactoryService factoryService) {
        this.factoryService = factoryService;
    }

    @Operation(summary = "Api to add single Factory",
            description = "Api to add single factory in factory website")
    @PostMapping("/addSingleFactory")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",description = "Success"),
            @ApiResponse(responseCode = "400",description = "Bad Request"),
            @ApiResponse(responseCode = "500",description = "Internal Server Error") })
    public void addSingleFactory(@RequestBody FactoryDTO factoryDTO){
       factoryService.addFactory(factoryDTO);
    }

    @Operation(summary = "Api to add single Employee",
            description = "Api to add single employee in Factory website")
    @PostMapping("/addSingleEmployee")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",description = "Success"),
            @ApiResponse(responseCode = "400",description = "Bad Request"),
            @ApiResponse(responseCode = "500",description = "Internal Server Error") })
    public void addSingleEmployee(@RequestBody EmployeeDTO employeeDTO){
        factoryService.addEmployee(employeeDTO);
    }

    @Operation(summary = "Api to get single Factory by Name",
            description = "Api to get single Factory by Name in Factory website")
    @GetMapping("/SingleFactory")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",description = "Success"),
            @ApiResponse(responseCode = "400",description = "Bad Request"),
            @ApiResponse(responseCode = "500",description = "Internal Server Error") })
    public FactoryDTO FactoryByName(@RequestParam(name= "factoryName") String factoryName){
         return factoryService.factoryByName(factoryName);
    }

    @Operation(summary = "Api to get all factories",
            description = "Api to get factories from Factory website")
    @GetMapping ("/factoryList")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",description = "Success"),
            @ApiResponse(responseCode = "400",description = "Bad Request"),
            @ApiResponse(responseCode = "500",description = "Internal Server Error") })
    public List<FactoryDTO> AllFactories(){
         return factoryService.allFactory();
    }

    @Operation(summary = "Api to get single employee by employeeId",
            description = "Api to get single employee by Id in Factory website")
    @GetMapping("/SingleEmployeeByID")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",description = "Success"),
            @ApiResponse(responseCode = "400",description = "Bad Request"),
            @ApiResponse(responseCode = "500",description = "Internal Server Error") })
    public EmployeeDTO EmployeeByName(@RequestParam(name= "employeeId") String employeeId){
        return factoryService.EmployeeByID(employeeId);
    }

    @Operation(summary = "Api to enroll single Employee",
            description = "Api to enroll single employee by FactoryName in Factory website")
    @PostMapping("/enrollEmployeeByFactoryName")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",description = "Success"),
            @ApiResponse(responseCode = "400",description = "Bad Request"),
            @ApiResponse(responseCode = "500",description = "Internal Server Error") })
    public void enrollEmployee(@RequestParam(name = "nameOfFactory") String factoryName,@RequestParam(name = "employeeId") String employeeId){
        factoryService.enrollEmployeeInFactory(factoryName,employeeId);
    }

    @Operation(summary = "Api to get all FactoryDTO by State",
            description = "Api to get list of all FactoryDTO by State in Factory website")
    @GetMapping("/factoryDTOByState")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",description = "Success"),
            @ApiResponse(responseCode = "400",description = "Bad Request"),
            @ApiResponse(responseCode = "500",description = "Internal Server Error") })
    public List<FactoryDTO> factoryDTOByState(@RequestParam(name = "Address.state") String state){
         return factoryService.getFactoryByState(state);
    }
}
