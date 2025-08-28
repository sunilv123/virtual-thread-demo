package virtualthread.restapi_example;

import java.time.Duration;
import java.util.concurrent.Callable;

public class UserRequestHandler implements Callable<String> {
    @Override
    public String call() throws InterruptedException {

        String result1  = dbCall();
        String result2  = restCall();
        String result = String.format("[%s,%s]", result1, result2);
        System.out.println(result);
        Thread.sleep(Duration.ofMinutes(10));
        return result;
    }

    private String restCall() {

        NetworkCaller caller = new NetworkCaller("rest");
        return caller.makeCall(5);

    }

    private String dbCall() {
        NetworkCaller caller = new NetworkCaller("db");
        return caller.makeCall(5);
    }


}
