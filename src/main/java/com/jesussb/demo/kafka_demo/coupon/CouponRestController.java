package com.jesussb.demo.kafka_demo.coupon;

import com.jesussb.demo.kafka_demo.coupon.dto.in.Create;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1/coupons")
public class CouponRestController {

    private final CouponService couponService;

    @PostMapping("/create")
    public ResponseEntity<Coupon> create(@RequestBody Create create) throws ParseException {
        return new ResponseEntity<>(couponService.create(create), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Coupon> findById(@PathVariable Long id){
        return new ResponseEntity<>(couponService.findById(id), HttpStatus.OK);
    }

}
