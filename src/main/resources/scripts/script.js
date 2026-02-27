try {
//    console.log(payload)
//    console.log(headers)
//    console.log(JSON.stringify(this))
    $log.info("{}", $context.getBean("mqttOutboundGateway"));
    $log.info("{}", "1234");
} catch (e) {
    $log.error("what is the error", e);
}