package ru.nexo.animalgram.exteption;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message){
        super(message);
    }
    public String getMessageError(String message){
        return getMessage();
    }
}


