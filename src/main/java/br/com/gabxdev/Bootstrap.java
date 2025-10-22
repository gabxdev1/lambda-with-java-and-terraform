package br.com.gabxdev;

import br.com.gabxdev.lambda.ApiGatewayHandler;
import br.com.gabxdev.runtime.LambdaRuntime;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Bootstrap {
    public static void main(String[] args) {
        var context = SpringApplication.run(Bootstrap.class, args);

        var handler = context.getBean(ApiGatewayHandler.class);

        LambdaRuntime.start(handler);
    }
}