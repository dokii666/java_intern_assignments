package task01;

import java.util.ArrayList;
import java.util.List;

public class Book extends LibraryItem {
private String author;
private String isbn;
public Book(int id , String title , int year , boolean available , String author ,String isbn){
 super(id , title , year , available);
 this.author = author;
 this.isbn = isbn;
}
@Override 
public int getLoanPeriodDays(){
    return 14;
}
}
