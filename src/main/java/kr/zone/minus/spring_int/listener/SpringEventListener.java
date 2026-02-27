package kr.zone.minus.spring_int.listener;

import kr.zone.minus.spring_int.gateway.MqttOutboundGateway;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.mqtt.support.MqttHeaders;
import org.springframework.messaging.support.MessageBuilder;

@Slf4j
@Configuration
public class SpringEventListener implements ApplicationListener<ApplicationReadyEvent> {

    @Autowired
    private MqttOutboundGateway gateway;

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        // 시작
        gateway.send(
                MessageBuilder.withPayload("init")
                        .setHeader(MqttHeaders.TOPIC, "spring-int/config")
                        .build());
    }

    @Override
    public boolean supportsAsyncExecution() {
        return ApplicationListener.super.supportsAsyncExecution();
    }
}
