package com.re.session1.exception;


public class WishLimitExceededException extends RuntimeException {

    public WishLimitExceededException() {
        super("Thần đèn đã hết lượt ước!");
    }

    public WishLimitExceededException(String message) {
        super(message);
    }
}
