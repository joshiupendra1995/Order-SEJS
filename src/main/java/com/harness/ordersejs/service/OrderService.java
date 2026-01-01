package com.harness.ordersejs.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public void createOrder() {
        simulateBlockingCall();
        allocateMemory();
    }

    private void simulateBlockingCall() {
        try {
            Thread.sleep(200);
        } catch (InterruptedException ignored) {}
    }

    private void allocateMemory() {
        byte[] waste = new byte[10 * 1024 * 1024]; // 10MB allocation
    }
}

