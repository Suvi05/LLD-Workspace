package com.ersuvi.lld.scaler_schema_design.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

import java.util.Date;

@Entity
public class ModuleExam extends BaseModel {
    @ManyToOne
    private Module module;
    @ManyToOne
    private Exams exams;
    private Date dateOfExam;
}
