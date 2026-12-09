package task01;

import java.util.List;

public abstract class LibraryItem {
    private int id;
    

    private String title;
    

    private int year;
    

    private boolean available;
    
    public LibraryItem(int id , String title , int year , boolean available){
        this.id = id;
        this.title = title;
        this.year = year;
        this.available = available;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
    public boolean isAvailable() {
        return available;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    
    public abstract int getLoanPeriodDays();
}
