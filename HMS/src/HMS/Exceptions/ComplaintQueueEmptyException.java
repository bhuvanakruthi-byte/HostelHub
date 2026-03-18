package HMS.Exceptions;

public class ComplaintQueueEmptyException extends Exception{

    public ComplaintQueueEmptyException(String msg){
        super(msg);
    }
}