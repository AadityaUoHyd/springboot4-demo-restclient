package org.aadi.client;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices(basePackages = "org.aadi.client",
        types = {ProductClient.class}, group = "product-client")
public class HttpClientsConfig {
}
