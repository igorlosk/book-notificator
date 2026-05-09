package com.loskutnikov.notificator.event;

public record Book(
        Long id,

        String name,

        Long authorId,

        Integer publicationYear,

        Integer pageNumber,

        Integer cost
) {
}
