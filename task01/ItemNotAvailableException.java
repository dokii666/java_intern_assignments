package task01;

public class ItemNotAvailableException extends Exception {
    public ItemNotAvailableException(String message){
        super("Item is not available");
    }
}
