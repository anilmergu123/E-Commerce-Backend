package com.ecommerce.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

/*

1️⃣ Checked vs Unchecked Exceptions (CRITICAL CONCEPT)
🔸 Checked Exception

Extends Exception

MUST be handled or declared

🔸 Unchecked Exception

Extends RuntimeException

NO need to declare or catch

Can be thrown anywhere

📌 RuntimeException is unchecked

2️⃣ ResourceNotFoundException Is Unchecked
public class ResourceNotFoundException extends RuntimeException

So:
Java does NOT force you to write throws

Java does NOT force try-catch

It propagates automatically

That’s why this is valid:

 */