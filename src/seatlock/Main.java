package seatlock;

import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        BookingService service = new BookingService(List.of("A1", "A2", "A3"));

        int totalUsers = 10;
        ExecutorService pool = Executors.newFixedThreadPool(totalUsers);

        CountDownLatch startGun = new CountDownLatch(1);
        CountDownLatch finishLine = new CountDownLatch(totalUsers);

        AtomicInteger successCount = new AtomicInteger(0);
        AtomicInteger failureCount = new AtomicInteger(0);

        for (int i = 1; i <= totalUsers; i++) {
            final String user = "User-" + i;
            pool.submit(() -> {
                try {
                    startGun.await(); // Wait here until the starting gun fires
                    service.bookSeat("A1", user);
                    successCount.incrementAndGet();
                    System.out.println(user + " SUCCESSFULLY booked A1");
                } catch (SeatAlreadyBookedException e) {
                    failureCount.incrementAndGet();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    finishLine.countDown(); // Signal that this thread is done
                }
            });
        }

        // Fire the starting gun: release all 10 threads at the exact same instant
        startGun.countDown();

        // Wait for all 10 threads to cross the finish line
        finishLine.await();
        pool.shutdown();

        System.out.println("\n--- FINAL RESULTS ---");
        System.out.println("Total Successful Bookings: " + successCount.get());
        System.out.println("Total Blocked Bookings:    " + failureCount.get());
    }
}