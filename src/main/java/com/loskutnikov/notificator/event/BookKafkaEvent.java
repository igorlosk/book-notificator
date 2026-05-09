package com.loskutnikov.notificator.event;

public record BookKafkaEvent(
        Long bookId,
        EventType eventType,
        Book book
) {
}
