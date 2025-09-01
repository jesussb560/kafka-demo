package com.jesussb.demo.kafka_demo.coupon.event;

import com.jesussb.demo.kafka_demo.common.kafka.Event;
import com.jesussb.demo.kafka_demo.common.kafka.EventType;
import com.jesussb.demo.kafka_demo.common.kafka.KafkaProperties;
import com.jesussb.demo.kafka_demo.coupon.Coupon;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CouponEventServiceImplTest {

    @InjectMocks
    private CouponEventServiceImpl couponService;

    @Mock
    private KafkaTemplate<String, Event<?>> kafkaTemplate;

    @Mock
    private KafkaProperties properties;

    @Test
    void publish() {

        Coupon coupon = new Coupon();
        EventType eventType = EventType.CREATED;

        when(properties.getTopicName()).thenReturn("coupon_trace");

        couponService.publish(coupon, eventType);
        verify(kafkaTemplate).send(
                Mockito.eq("coupon_trace"),
                Mockito.argThat(event -> event.getType() == eventType && event.getData() == coupon)
        );

    }
}