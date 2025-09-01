package com.jesussb.demo.kafka_demo.coupon.event;

import com.jesussb.demo.kafka_demo.common.kafka.Event;
import com.jesussb.demo.kafka_demo.coupon.Coupon;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CouponEvent extends Event<Coupon> {
}
