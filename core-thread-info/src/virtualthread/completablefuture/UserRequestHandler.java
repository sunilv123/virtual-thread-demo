package virtualthread.completablefuture;

import virtualthread.restapi_example.NetworkCaller;

import java.time.LocalDateTime;
import java.util.concurrent.*;

public class UserRequestHandler implements Callable<String> {
    @Override
    public String call() {
        long start = System.currentTimeMillis();
        ThreadFactory factory = Thread.ofVirtual().name("request-handler-", 0).factory();
        try(ExecutorService service = Executors.newThreadPerTaskExecutor(factory)){

            String output = CompletableFuture.supplyAsync(this::restCall, service)
                    .thenCombine(CompletableFuture.supplyAsync(this::dbCall, service)
                            , (result1, result2) -> "[" + result1 + "_" + result2 + "]")
                    .thenApply(result -> {
                        String s = externalCall();
                        return result + " external call response: " + s;

                    })
                    .join();//We use join because it blocks but with virtual it blocks virtual thread and release platform thread

            long end = System.currentTimeMillis();
            System.out.println("output: " + output);
            System.out.println("Time taken to complete the program in seconds are: " + ((end - start)/1000));
            return output;
        }
    }

    private String restCall() {
        try {
            NetworkCaller caller = new NetworkCaller("rest");
            return caller.makeCall(10);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private String dbCall() {
        try {
            NetworkCaller caller = new NetworkCaller("db");
            return caller.makeCall(3);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private String externalCall() {
        try {
            NetworkCaller caller = new NetworkCaller("external");
            return caller.makeCall(10);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


}


