package kr.zone.minus.spring_int.server;

import io.moquette.broker.Server;
import io.moquette.broker.config.MemoryConfig;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Properties;

@Slf4j
@Component
public class EmbeddedMqttBroker {

    private Server mqttBroker;

    @PostConstruct
    public void startBroker() throws Exception {
        mqttBroker = new Server();
        Properties props = new Properties();
        props.setProperty("port", "1883");
        props.setProperty("host", "0.0.0.0");
        mqttBroker.startServer(new MemoryConfig(props));
        log.info("MQTT Broker started on port 1883");
    }

    @PreDestroy
    public void stopBroker() {
        mqttBroker.stopServer();
        log.info("MQTT Broker stopped");
    }
}
