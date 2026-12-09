package task01;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private List<LibraryItem> borrowedItems;
    public List<LibraryItem> getBorrowedtems() {
        return borrowedItems;
    }
    public void addBorrowedItem(LibraryItem item) {
        borrowedItems.add(item);
    }

    public void removeBorrowedItem(LibraryItem item) {
        borrowedItems.remove(item);
    }
   
    private int id;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    private String name;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Member(List<LibraryItem> borrowedItems ,  int id , String name){
        this.borrowedItems = new ArrayList<>();
        this.id = id;
        this.name = name;
    }
       
}

    
    
