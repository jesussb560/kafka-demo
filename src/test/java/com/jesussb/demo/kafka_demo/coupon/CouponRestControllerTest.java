package com.jesussb.demo.kafka_demo.coupon;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.sql.Date;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CouponRestController.class)
class CouponRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CouponService couponService;

    @Test
    void create() throws Exception{

        Coupon coupon = new Coupon();
        coupon.setId(1L);
        coupon.setIsExpired(false);

        when(couponService.create(any())).thenReturn(coupon);

        String uri = "/api/v1/coupons/create";
        String body = """
                {
                    "code": "ABCDEFG",
                    "expiration": "2024-06-03"
                }
                """;

        mockMvc.perform(
                        MockMvcRequestBuilders.post(uri)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(body)
                )
                .andExpect(status().isCreated());

    }

    @Test
    void findById() throws Exception {

        long id = 1L;
        String uri = "/api/v1/coupons/" + id;

        mockMvc.perform(
                        MockMvcRequestBuilders.get(uri)
                                .contentType(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk());

    }

}