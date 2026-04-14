package com.app.bookstore.util;

import java.util.concurrent.atomic.AtomicInteger;

public final class IDGenerator {

    private static final AtomicInteger counter = new AtomicInteger(1);

    public static int generateId() {
        return counter.incrementAndGet();
    }
}
