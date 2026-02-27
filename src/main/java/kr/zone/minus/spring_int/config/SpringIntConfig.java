package kr.zone.minus.spring_int.config;

import kr.zone.minus.spring_int.cache.CacheService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.Router;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.handler.MessageProcessor;
import org.springframework.integration.mqtt.support.MqttHeaders;
import org.springframework.integration.router.RecipientListRouter;
import org.springframework.integration.scripting.dsl.Scripts;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.util.StringUtils;

import java.util.Map;
import java.util.function.Function;

@Slf4j
@Configuration
public class SpringIntConfig {

    @Autowired
    private ApplicationContext context;

    @Bean
    @ServiceActivator(inputChannel = "initChannel", outputChannel = "scriptChannel")
    public <T extends Message, R extends Message> Function<T, R> initHandler() {
        return new Function<T, R>() {
            @Override
            public Message apply(Message message) {
                log.info("initHandler:: {}, {}", message.getHeaders(), message.getPayload());
                return MessageBuilder.withPayload("").build();
            }
        };
    }

    @Bean
    @ServiceActivator(inputChannel = "scriptChannel")
    public MessageProcessor scriptHandler() {
        return Scripts
//                .processor("classpath:scripts/script.js")
                .processor("file:C:\\Users\\SangguiSim\\IdeaProjects\\spring-int\\src\\main\\resources\\scripts\\script.js")
                .variables(Map.of("$context", context, "$log", LoggerFactory.getLogger("ScriptLogger")))
                .refreshCheckDelay(10_000L).getObject();
    }

    @Bean
    @Router(inputChannel = "mqttInputChannel")
    public RecipientListRouter router() {
        RecipientListRouter router = new RecipientListRouter();
        router.addRecipient("initChannel", message -> {
            MessageHeaders headers = message.getHeaders();
            String payload = (String) message.getPayload();
            return StringUtils.endsWithIgnoreCase(headers.get(MqttHeaders.RECEIVED_TOPIC, String.class), "config") && "init".equals(payload);
        });
        router.setDefaultOutputChannelName("scriptChannel");
        return router;
    }

}
