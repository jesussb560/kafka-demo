package com.jesussb.demo.kafka_demo.coupon;

import com.jesussb.demo.kafka_demo.common.kafka.EventType;
import com.jesussb.demo.kafka_demo.coupon.event.CouponEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CouponSchedulerService {

    private final CouponService couponService;
    private final CouponEventService couponEventService;

    @Scheduled(cron = "0 */5 * * * *")
    public void expire(){
        var coupons = couponService.expire();
        coupons.forEach(coupon -> couponEventService.publish(coupon, EventType.EXPIRED));
    }

}
