package com.dev.investment_aggregator.client;

import com.dev.investment_aggregator.DTO.ResponseBrapiDTO;
import com.dev.investment_aggregator.config.FeignClientConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "BrapiClient",
        url = "https://brapi.dev",
        configuration = FeignClientConfig.class
)
public interface BrapiClient {

    @GetMapping("/api/quote/{stockId}")
    ResponseBrapiDTO getQuote(@PathVariable("stockId") String stockId);

}
