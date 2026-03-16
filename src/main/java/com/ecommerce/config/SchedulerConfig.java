package com.ecommerce.config;

import com.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@Configuration
@EnableScheduling
@RequiredArgsConstructor
public class SchedulerConfig {

    private final OrderService orderService;

    @Scheduled(cron = "0 * * * * ?")
    public void cancelExpiredOrders() {
        orderService.cancelExpiredOrders();
    }
}
