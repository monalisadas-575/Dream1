package com.FactoryWebsite.Dream.service;

import com.FactoryWebsite.Dream.dto.EmployeeDTO;
import com.FactoryWebsite.Dream.dto.FactoryDTO;
import com.FactoryWebsite.Dream.repository.FactoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FactoryService {
    public final FactoryRepository factoryRepository;

    public FactoryService(FactoryRepository factoryRepository){
        this.factoryRepository=factoryRepository;
    }

    public void addFactory(FactoryDTO factoryDTO){
        factoryRepository.addSingleFactory(factoryDTO);
    }

    public void addEmployee(EmployeeDTO employeeDTO){
        factoryRepository.addEmployee(employeeDTO);
    }
    public FactoryDTO factoryByName(String factoryName){
       return factoryRepository.getSingleFactory(factoryName);
    }
    public List<FactoryDTO> allFactory(){
        return factoryRepository.getAllfactory();
    }
    public EmployeeDTO EmployeeByID(String employeeId){
        return factoryRepository.getEmployeeByID(employeeId);
    }
    public void enrollEmployeeInFactory(String factoryName,String employeeId){
        factoryRepository.enrollEmployeeByFactoryName(factoryName,employeeId);
    }
    public List<FactoryDTO> getFactoryByState(String state){
        return factoryRepository.getFactoryDTOByState(state);
    }

}
