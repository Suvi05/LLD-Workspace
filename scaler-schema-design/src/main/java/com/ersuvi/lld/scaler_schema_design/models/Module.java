package com.ersuvi.lld.scaler_schema_design.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;

import java.util.List;

@Entity
public class Module extends BaseModel {
    private String name;
//    @ManyToMany(mappedBy = "enrolledModule") -> Mapping batata h ye ki already ho gai h.
//    private List<Student> enrolledStudents;
}
