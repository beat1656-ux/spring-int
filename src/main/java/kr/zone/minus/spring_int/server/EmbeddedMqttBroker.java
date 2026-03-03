package kr.zone.minus.spring_int.server;

import io.moquette.broker.Server;
import io.moquette.broker.config.MemoryConfig;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Properties;

@Slf4j
@Component
public class EmbeddedMqttBroker {

    private Server mqttBroker;

    @Value("${mqtt.port}")
    private int mqttPort;

    @Value("${mqtt.host}")
    private String mqttHost;

    @PostConstruct
    public void startBroker() throws Exception {
        mqttBroker = new Server();
        Properties props = new Properties();
        props.setProperty("port", String.valueOf(mqttPort));
        props.setProperty("host", mqttHost);
        props.setProperty("data_path", "data_%d".formatted(mqttPort));
        mqttBroker.startServer(new MemoryConfig(props));
        log.info("MQTT Broker started on {}:{}", mqttHost, mqttPort);
    }

    @PreDestroy
    public void stopBroker() {
        mqttBroker.stopServer();
        log.info("MQTT Broker stopped");
    }
}
