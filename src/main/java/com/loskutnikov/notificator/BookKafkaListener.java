package com.loskutnikov.notificator;

import com.loskutnikov.notificator.event.BookKafkaEvent;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class BookKafkaListener {

    private final static Logger LOGGER = LoggerFactory.getLogger(BookKafkaListener.class);

    @KafkaListener(topics = "books-topic", containerFactory = "containerFactory")
    public void listenEvents(
            ConsumerRecord<Long, BookKafkaEvent> record
    ){
        LOGGER.info("get book event: event={}", record.value());
    }
}
