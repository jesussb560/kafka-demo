package com.jesussb.demo.kafka_demo.coupon.event;

import com.jesussb.demo.kafka_demo.common.kafka.EventType;
import com.jesussb.demo.kafka_demo.coupon.Coupon;

public interface CouponEventService {
    void publish(Coupon coupon, EventType eventType);
}
