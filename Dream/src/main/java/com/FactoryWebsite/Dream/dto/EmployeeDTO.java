package com.FactoryWebsite.Dream.dto;

import com.FactoryWebsite.Dream.entity.Address;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "employee")
public class EmployeeDTO {

    @Id
    public String id;
    public String employeeId;
    public String employeeName;
    public Address employeeAddress;
    public String employeeRole;
    public String employeeAssignedDepartment;
    public List<String> currentListOfOrganisation;

}
