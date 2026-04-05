package com.FactoryWebsite.Dream.dto;

import com.FactoryWebsite.Dream.entity.Address;
import com.FactoryWebsite.Dream.entity.License;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "factory")
public class FactoryDTO {

    @Id
    public String id;
    public String nameOfFactory;
    public String factoryType;
    public String ownerName;
    public Address address;
    public License licenseName;
    public List<String> employeeList;
    public List<String> productList;
    public boolean govtApproved;
}
