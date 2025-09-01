package com.jesussb.demo.kafka_demo.coupon.dto.in;

public record Create(
        String code,
        String expiration
) {
}
