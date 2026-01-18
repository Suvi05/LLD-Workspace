package com.ersuvi.lld.scaler_schema_design.models;

import jakarta.persistence.Entity;

@Entity
public class Exams extends BaseModel{
    private int duration;
    private String name;
}
