package com;

import java.util.concurrent.locks.ReentrantLock;

public class TryLock {
    private final ReentrantLock lock = new ReentrantLock();

    public void processResource() {
        if (lock.tryLock()) { // Attempt to acquire the lock
            try {
                // Critical section: access shared resource
                System.out.println(Thread.currentThread().getName() + " acquired the lock and is processing.");
                Thread.sleep(1000); // Simulate work
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                lock.unlock(); // Release the lock
                System.out.println(Thread.currentThread().getName() + " released the lock.");
            }
        } else {
            System.out.println(Thread.currentThread().getName() + " could not acquire the lock and will try again later.");
            // Perform other tasks or implement a retry mechanism
        }
    }
    
    
}