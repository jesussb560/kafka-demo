package com.jesussb.demo.kafka_demo.coupon;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.Calendar;

@Entity @Table
@Data @NoArgsConstructor
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;
    private Date expiration;
    private Boolean isExpired;

    private Timestamp createdAt;
    private Timestamp updatedAt;
    private Timestamp expiredAt;

    @PrePersist
    private void prePersist(){
        this.isExpired = false;
        this.createdAt = new Timestamp(Calendar.getInstance().getTimeInMillis());
    }

    @PreUpdate
    private void preUpdate() {
        this.updatedAt = new Timestamp(Calendar.getInstance().getTimeInMillis());
    }

}
