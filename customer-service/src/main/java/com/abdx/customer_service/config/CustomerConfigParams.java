package com.abdx.customer_service.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

@Data
@ConfigurationProperties(prefix = "customer.params")
@RefreshScope
public class CustomerConfigParams {
    private int x;
    private int y;
}
