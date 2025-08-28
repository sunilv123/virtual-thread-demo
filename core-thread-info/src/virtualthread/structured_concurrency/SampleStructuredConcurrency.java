package virtualthread.structured_concurrency;

import java.time.LocalDateTime;
import java.util.concurrent.StructuredTaskScope;

public class SampleStructuredConcurrency {

    public static void main(String[] args) {
        System.out.println("Start: "+ LocalDateTime.now());

       // shutdownOnSuccess();
        try {
            shutdownOnFailure();
        }finally{
            System.out.println("End: "+ LocalDateTime.now());
        }

    }

    public static void shutdownOnSuccess() {

        try (var scope = new StructuredTaskScope.ShutdownOnSuccess<String>()) {
             scope.fork(() -> fetchDataFromAPI());
             scope.fork(() -> fetchDataFromDB());

            String result = scope.join()
                    .result(); // First successful result

            System.out.println("First successful result: " + result +" --- ");


        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }


    public static void shutdownOnFailure() {
        try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
            var task1 = scope.fork(() -> fetchDataFromAPI());
            var task2 = scope.fork(() -> fetchDataFromDB());

            scope.join();             // Wait for both to finish
            scope.throwIfFailed();    // Throw if any failed

            var result = task1.get() + " | " + task2.get();
            System.out.println("Combined Result: " + result);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }


    static String fetchDataFromAPI() throws InterruptedException {
        Thread.sleep(5000);
        return "API Data";
    }

    static String fetchDataFromDB() throws InterruptedException {
        Thread.sleep(3000);
        if (true)
        throw new RuntimeException("New exception");

        return "DB Data";
    }
}
