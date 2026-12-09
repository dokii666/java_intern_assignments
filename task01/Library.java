package task01;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<LibraryItem> items = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    public Library(List<LibraryItem> items , List<Member> members){
        this.items = items;
        this.members = members;
    }
    public List<LibraryItem> getItems() {
        return items;
    }
    public void setItems(List<LibraryItem> items) {
        this.items = items;
    }
    public List<Member> getMembers() {
        return members;
    }
    public void setMembers(List<Member> members) {
        this.members = members;
    }
    public List<LibraryItem> availableItems(){
        List<LibraryItem> items1 = new ArrayList<>();
        for(LibraryItem item : items){
            if(item.isAvailable()){
                items1.add(item);
            }
        }
        return items1;
    }
    public List<Member> addMembers(Member member){
        for(int i = 0; i < members.size(); i++){
             members.add(member);
        }
        return members;
    }
    public void registerMember(Member newMember) throws IllegalArgumentException{
        for(Member member : members){
            if(member.getId() == newMember.getId()){
                throw new IllegalArgumentException("That is illegal!");
            }
            
        }
        members.add(newMember);
}
 public Member findMemberById(int id) throws NotFoundException{
        for (Member member : members) {
        if (member.getId() == id) {
            return member;
        }
    }
        throw new NotFoundException("Unfortunately , we cannot find the thing that you are looking for!");
    }
}
     
     

