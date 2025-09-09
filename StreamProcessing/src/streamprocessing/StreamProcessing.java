/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package streamprocessing;
/**
 * Prithvirajsinh Barad
 */
import java.util.*;
class workItem{
    String id;
    String title;
    String assignee;
    String priority;

    @Override
    public String toString() {
        return "workItem{" + "id=" + id + ", title=" + title + ", assignee=" + assignee + ", priority=" + priority + ", status=" + status + ", estimatedHours=" + estimatedHours + '}';
    }
    String status;
    Double estimatedHours;

    public workItem(String id, String title, String assignee, String priority, String status, Double estimatedHours) {
        this.id = id;
        this.title = title;
        this.assignee = assignee;
        this.priority = priority;
        this.status = status;
        this.estimatedHours = estimatedHours;
    }
    

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAssignee() {
        return assignee;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public Double getEstimatedHours() {
        return estimatedHours;
    }

  
}

public class StreamProcessing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        List<workItem> list = new ArrayList<>();
        //workItem w1;
        list.add(new workItem("1","Stream","Vasu","low","in_progress",1.00));
        list.add(new workItem("2","Lambda","Manan","high","blocked",2.00));
        list.add(new workItem("3","Builder","Prit","Urgent","archieved",1.00));
        list.add(new workItem("4","java","tom_cruise","low","in_progress",5.00));
        list.stream()
                .filter(state->"in_progress".equalsIgnoreCase(state.getStatus())
                        &&"tom_cruise".equalsIgnoreCase(state.getAssignee()))
                .forEach(System.out::println);
        
         list.stream()
                .filter(state->("urgent".equalsIgnoreCase(state.getPriority())
                        ||"high".equalsIgnoreCase(state.getPriority()))&& 8.0 >=state.getEstimatedHours())
                .forEach(System.out::println);
        
    }
    
}
