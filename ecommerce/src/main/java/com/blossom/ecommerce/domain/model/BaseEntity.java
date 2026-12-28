package com.blossom.ecommerce.domain.model;

import lombok.Getter;

import java.time.LocalDateTime;


@Getter
public abstract class BaseEntity {

    protected Long id;
    protected LocalDateTime createdAt;
    protected LocalDateTime updatedAt;

    protected BaseEntity() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }


    public void updateTimestamp(){
        this.updatedAt = LocalDateTime.now();
    }

}
