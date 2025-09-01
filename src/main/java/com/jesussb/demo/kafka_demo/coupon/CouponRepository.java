package com.jesussb.demo.kafka_demo.coupon;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CouponRepository extends JpaRepository<Coupon, Long> {

    @Modifying
    @Query(value = "UPDATE Coupon c SET c.isExpired = true, c.expiredAt = CURRENT_TIMESTAMP, c.updatedAt = CURRENT_TIMESTAMP WHERE c.isExpired = false AND c.expiration <= CURRENT_DATE")
    void expire();

    @Query(value = "SELECT c FROM Coupon c WHERE c.isExpired = true AND c.expiredAt = CURRENT_TIMESTAMP")
    List<Coupon> findAllExpired();

}
