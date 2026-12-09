package task01;

public class BorrowLimitExceededException extends Exception {
    public BorrowLimitExceededException(String message){
        super("Your borrowing has unfortunately exceeded the limit");
    }
}
