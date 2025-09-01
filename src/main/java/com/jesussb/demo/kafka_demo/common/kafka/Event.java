package com.jesussb.demo.kafka_demo.common.kafka;

import lombok.Data;

import java.util.Date;

@Data
public abstract class Event<T> {

    private String id;
    private Date date;
    private EventType type;
    private T data;

}
