package com.caminha.expensesmanager.core.application;

import com.caminha.expensesmanager.application.gateway.controller.ControllerModuleConfiguration;
import com.caminha.expensesmanager.application.gateway.r2dbc.R2DBCModuleConfiguration;
import com.caminha.kafkaoutbox.KafkaOutboxModuleConfiguration;
import com.caminha.kafkautils.KafkaConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.r2dbc.R2dbcAutoConfiguration;
import org.springframework.boot.autoconfigure.r2dbc.R2dbcTransactionManagerAutoConfiguration;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication(exclude = {
        R2dbcAutoConfiguration.class,
        R2dbcTransactionManagerAutoConfiguration.class
})
@Import(
        {
                KafkaConfig.class,
                R2DBCModuleConfiguration.class,
                ControllerModuleConfiguration.class,
                KafkaOutboxModuleConfiguration.class,
        }
)
@EnableAsync
public class ExpensesManagerApplication {

    public static void main(String[] args) {
//        Undertow server = Undertow.builder()
//                .addHttpListener(8080, "localhost")
//                .setHandler(
//                        new HttpHandler() {
//                            @Override
//                            public void handleRequest(HttpServerExchange httpServerExchange) throws Exception {
//                                httpServerExchange.getResponseHeaders().put(Headers.CONTENT_TYPE, "text/plain");
//                                httpServerExchange.getResponseSender().send("Hello World");
//                            }
//                        }
//                ).build();
//        server.start();

        System.out.println("this version is actually updated");
        SpringApplication.run(ExpensesManagerApplication.class, args);
    }

}
