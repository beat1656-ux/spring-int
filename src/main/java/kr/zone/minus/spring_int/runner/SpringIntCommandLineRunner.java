package kr.zone.minus.spring_int.runner;

import kr.zone.minus.spring_int.gateway.MqttOutboundGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.integration.mqtt.support.MqttHeaders;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

@Component
@Order(Ordered.LOWEST_PRECEDENCE)
public class SpringIntCommandLineRunner implements CommandLineRunner {

    @Autowired
    private MqttOutboundGateway gateway;

    @Override
    public void run(String... args) throws Exception {
        // 시작
//        gateway.send(
//                MessageBuilder.withPayload("init")
//                        .setHeader(MqttHeaders.TOPIC, "spring-int/config")
//                        .build());
    }
}
