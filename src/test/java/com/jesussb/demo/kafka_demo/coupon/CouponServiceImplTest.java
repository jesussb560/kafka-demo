package com.jesussb.demo.kafka_demo.coupon;

import com.jesussb.demo.kafka_demo.common.kafka.EventType;
import com.jesussb.demo.kafka_demo.coupon.dto.in.Create;
import com.jesussb.demo.kafka_demo.coupon.event.CouponEventService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.text.ParseException;

import static org.assertj.core.api.Assertions.assertThat;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CouponServiceImplTest {

    @InjectMocks
    private CouponServiceImpl couponService;

    @Mock
    private CouponRepository couponRepository;

    @Mock
    private CouponEventService couponEventService;

    @Test
    void create() throws ParseException {

        Create createCoupon = new Create("ABDC-123", "01-01-2025");

        Coupon coupon = new Coupon();
        coupon.setCode(createCoupon.code());

        EventType eventType = EventType.CREATED;

        when(couponRepository.save(any())).thenReturn(coupon);
        doNothing().when(couponEventService).publish(any(Coupon.class), any(EventType.class));

        Coupon response = couponService.create(createCoupon);

        verify(couponEventService, times(1)).publish(any(Coupon.class), any(EventType.class));
        assertThat(response.getCode()).isEqualTo(coupon.getCode());

    }
}