package com.jesussb.demo.kafka_demo.coupon;

import com.jesussb.demo.kafka_demo.coupon.dto.in.Create;

import java.util.List;

public interface CouponService {

    Coupon findById(Long id);
    Coupon create(Create create);
    List<Coupon> expire();

}
