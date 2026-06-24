package com.user.service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.retry.backoff.ExponentialBackOffPolicy;
import org.springframework.retry.backoff.FixedBackOffPolicy;
import org.springframework.retry.policy.SimpleRetryPolicy;
import org.springframework.retry.support.RetryTemplate;

@EnableRetry
@Configuration
public class RetryConfig {

    @Bean
    public RetryTemplate retryTemplate() {

        RetryTemplate retryTemplate = new RetryTemplate();

        //BackOffPolicy - interval duration between next retry attempt
        //Two types of BackOffPolicy - FixedBacOffPolicy & ExponentialBackOffPolicy

        //For FixedBackOffPolicy - fixed rate. eg:every 4 sec retry
//        FixedBackOffPolicy fixedBackOffPolicy = new FixedBackOffPolicy();
//        fixedBackOffPolicy.setBackOffPeriod(4000l);
//
//        retryTemplate.setBackOffPolicy(fixedBackOffPolicy);

        //For ExponentialBackOffPolicy - exponential rate. eg:2 sec, 4 sec, 8 sec
        ExponentialBackOffPolicy exponentialBackOffPolicy = new ExponentialBackOffPolicy();
        exponentialBackOffPolicy.setInitialInterval(2000); //after 2 seconds it will do first attempt
        exponentialBackOffPolicy.setMultiplier(2);
        exponentialBackOffPolicy.setMaxInterval(10000); //10 seconds

        retryTemplate.setBackOffPolicy(exponentialBackOffPolicy);

        //RetryPolicy - number of attempts(retries)
        SimpleRetryPolicy retryPolicy = new SimpleRetryPolicy();
        retryPolicy.setMaxAttempts(4);

        retryTemplate.setRetryPolicy(retryPolicy);

        return retryTemplate;
    }

}
