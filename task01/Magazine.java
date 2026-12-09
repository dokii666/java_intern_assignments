package task01;

public class Magazine extends LibraryItem {
   private int issueNumber; 
   public Magazine(int id , String title, int year, boolean available, int issueNumber){
        super(id ,title , year , available);
        this.issueNumber = issueNumber;
   }
   @Override 
   public int getLoanPeriodDays(){
        return 7;
   }
}
