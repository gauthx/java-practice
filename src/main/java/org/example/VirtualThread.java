package org.example;

public class VirtualThread {
    static void run() throws InterruptedException {
        Thread vt1 = Thread.ofVirtual().start(() -> {
            System.out.println("VT1 Started");
            sleep(3000);
            System.out.println("VT1 Resumed");
        });

        Thread vt2 = Thread.ofVirtual().start(() -> {
            System.out.println("VT2 Started");
            sleep(1000);
            System.out.println("VT2 Resumed");
        });

        vt1.join();
        vt2.join();
    }

    static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
