package task01;

public class NotFoundException extends Exception{
    public NotFoundException(String message){
        super("Unfortunately , we cannot find the thing that you are looking for!");
    }
}
