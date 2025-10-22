package br.com.gabxdev.lambda;


import br.com.gabxdev.controller.HelloWordController;
import br.com.gabxdev.runtime.RequestHandler;
import br.com.gabxdev.runtime.Response;
import br.com.gabxdev.runtime.Context;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class ApiGatewayHandler implements RequestHandler {

    private final HelloWordController helloWordController;

    @Override
    public Response handle(String s, Context context) {
        log.info("API GATEWAY REQUEST STARTED");

        var response = helloWordController.index();

        return new Response(201, response);
    }
}

