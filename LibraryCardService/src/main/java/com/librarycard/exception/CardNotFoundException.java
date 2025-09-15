package com.librarycard.exception;

public class CardNotFoundException extends RuntimeException
{
    public CardNotFoundException(String message)
    {
        super(message);
    }

}
