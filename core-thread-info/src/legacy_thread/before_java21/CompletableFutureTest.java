package legacy_thread.before_java21;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureTest {
    public static void main(String[] args) {

        CompletableFuture<String> task1 = CompletableFuture.supplyAsync(() -> "Task Result1");
        CompletableFuture<String> task2 = CompletableFuture.supplyAsync(() -> "Task Result2");
        CompletableFuture<String> task3 = CompletableFuture.supplyAsync(() -> "Task Result3");
        CompletableFuture<String> task4 = CompletableFuture.supplyAsync(() -> "Task Result4");

        CompletableFuture<String> combined = task1.thenCombine(task2, (a, b) -> a + "-" + b);
        System.out.println(combined.join());

    }
}
