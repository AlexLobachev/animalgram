package ru.nexo.animalgram.exteption;

public class UserAlreadyExistException extends RuntimeException{
    private String email;
    public UserAlreadyExistException(String message, String email) {
        super(message);
        this.email = email;
    }
    public String getMessageError(String email){
        return getMessage() +" = "+ email;
    }

}
