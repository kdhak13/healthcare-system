package com.healthcare.healthcaresystem.util;

import org.springframework.stereotype.Component;

@Component
public class RetryUtil {

    private static final int MAX_RETRIES = 3;

    public interface RetryOperation<T> {
        T execute();
    }

    public <T> T executeWithRetry(RetryOperation<T> operation) {

        int attempts = 0;

        while (attempts < MAX_RETRIES) {
            try {
                return operation.execute();
            } catch (RuntimeException e) {

                attempts++;

                if (attempts >= MAX_RETRIES) {
                    throw e;
                }

                try {
                    Thread.sleep(100); // 🔥 backoff
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }

                System.out.println("🔁 Retry attempt: " + attempts);
            }
        }

        throw new RuntimeException("Failed after retries");
    }
}