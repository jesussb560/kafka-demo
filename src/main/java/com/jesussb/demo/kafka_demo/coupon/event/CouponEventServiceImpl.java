package com.jesussb.demo.kafka_demo.coupon.event;

import com.jesussb.demo.kafka_demo.common.kafka.Event;
import com.jesussb.demo.kafka_demo.common.kafka.EventType;
import com.jesussb.demo.kafka_demo.common.kafka.KafkaProperties;
import com.jesussb.demo.kafka_demo.coupon.Coupon;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CouponEventServiceImpl implements CouponEventService {

    private final KafkaTemplate<String, Event<?>> producer;
    private final KafkaProperties properties;

    @Override
    public void publish(Coupon coupon, EventType eventType) {

        CouponEvent couponEvent = new CouponEvent();

        couponEvent.setId(UUID.randomUUID().toString());
        couponEvent.setDate(new Date());
        couponEvent.setType(eventType);
        couponEvent.setData(coupon);

        this.producer.send(properties.getTopicName(), couponEvent);

    }
}
