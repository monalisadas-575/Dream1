package com.FactoryWebsite.Dream.repository;


import com.FactoryWebsite.Dream.dto.EmployeeDTO;
import com.FactoryWebsite.Dream.dto.FactoryDTO;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class FactoryRepository {

    public final MongoTemplate mongoTemplate;

    public FactoryRepository(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    public void addSingleFactory(FactoryDTO factoryDTO){
        mongoTemplate.insert(factoryDTO);
    }

    public void addEmployee(EmployeeDTO employeeDTO){
        mongoTemplate.insert(employeeDTO);
    }

    public FactoryDTO getSingleFactory(String factoryName){
        Query query=new Query();
        query.addCriteria(Criteria.where("nameOfFactory").is(factoryName));
        return mongoTemplate.findOne(query, FactoryDTO.class);
    }
    public List<FactoryDTO> getAllfactory(){
        return mongoTemplate.findAll(FactoryDTO.class);
    }
    public EmployeeDTO getEmployeeByID(String employeeID){
        Query query=new Query();
        query.addCriteria(Criteria.where("employeeId").is(employeeID));
        return mongoTemplate.find(query,EmployeeDTO.class).get(0);
    }
    public void enrollEmployeeByFactoryName(String factoryName,String employeeId){
        FactoryDTO factoryDTO=getSingleFactory(factoryName);
        List<String> newEmployeeListOfFactory=null;
        if(null != factoryDTO.getEmployeeList()){
            newEmployeeListOfFactory= factoryDTO.getEmployeeList();
            newEmployeeListOfFactory.add(employeeId);
        }
        else{
            newEmployeeListOfFactory= new ArrayList<>();
            newEmployeeListOfFactory.add(employeeId);
        }
        factoryDTO.setEmployeeList(newEmployeeListOfFactory);
        mongoTemplate.save(factoryDTO);

        EmployeeDTO employeeDTO=getEmployeeByID(employeeId);
        List<String> currentOrganisationList= null;
        if(null!=employeeDTO.getCurrentListOfOrganisation()){
            currentOrganisationList=employeeDTO.getCurrentListOfOrganisation();
            currentOrganisationList.add(factoryName);
        }
        else{
            currentOrganisationList=new ArrayList<>();
            currentOrganisationList.add(factoryName);
        }
        mongoTemplate.save(employeeDTO);
    }

    public List<FactoryDTO> getFactoryDTOByState(String state){
        Query query= new Query();
        query.addCriteria(Criteria.where("Address.state").is(state));
        return mongoTemplate.find(query,FactoryDTO.class);
    }
}
