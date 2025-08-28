package legacy_thread.before_java21;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorServiceTest {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        try(ExecutorService executor = Executors.newFixedThreadPool(2)) {
            Future<String> future = executor.submit(ExecutorServiceTest::handleTask);
            System.out.println("Result: " + future.get());
        }

    }

    private static String handleTask(){
        return "Handle Task";
    }
}
