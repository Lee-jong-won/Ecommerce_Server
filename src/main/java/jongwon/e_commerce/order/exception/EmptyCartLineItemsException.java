package jongwon.e_commerce.order.exception;

public class EmptyCartLineItemsException extends RuntimeException{

    public EmptyCartLineItemsException(String message){
        super(message);
    }

}
