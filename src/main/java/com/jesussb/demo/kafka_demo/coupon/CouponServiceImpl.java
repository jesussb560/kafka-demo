package com.jesussb.demo.kafka_demo.coupon;

import com.jesussb.demo.kafka_demo.common.kafka.EventType;
import com.jesussb.demo.kafka_demo.coupon.dto.in.Create;
import com.jesussb.demo.kafka_demo.coupon.event.CouponEventService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CouponServiceImpl implements CouponService {

    private final CouponRepository couponRepository;
    private final CouponEventService couponEventService;

    @Override
    public Coupon findById(Long id) {
        return couponRepository.findById(id).orElseThrow(() -> new RuntimeException("Error"));
    }

    @Override
    @SneakyThrows
    public Coupon create(Create create){

        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

        Date parsedExpiration = formatter.parse(create.expiration());
        java.sql.Date expiration = new java.sql.Date(parsedExpiration.getTime());

        Coupon coupon = new Coupon();
        coupon.setCode(create.code());
        coupon.setExpiration(expiration);

        coupon = couponRepository.save(coupon);
        couponEventService.publish(coupon, EventType.CREATED);


        return coupon;
    }

    @Override
    public List<Coupon> expire() {
        couponRepository.expire();
        return couponRepository.findAllExpired();
    }

}
