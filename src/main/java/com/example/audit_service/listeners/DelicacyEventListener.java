package com.example.audit_service.listeners;

import com.example.events_contract.events.DelicacyCreatedEvent;
import com.example.events_contract.events.ProductDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class DelicacyEventListener {
    private static final Logger log = LoggerFactory.getLogger(DelicacyEventListener.class);

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "notification-queue", durable = "true"),
            exchange = @Exchange(name = "delicacy-exchange", type = "topic"),
            key = "delicacy.created"
    ))
    public void handleDelicacyCreatedEvent(DelicacyCreatedEvent event) {
        log.info("Received new delicacy event: {}.", event);
        //TODO: обратно сообщения для изменения price
        //TODO: Также добавить дополнительную стоимость
        log.info("Delicacy price is: {}.",
                event.getProducts().stream().mapToDouble(ProductDto::getPrice).sum());
        // Здесь могла бы быть логика аудита или уведомлений
    }
}
