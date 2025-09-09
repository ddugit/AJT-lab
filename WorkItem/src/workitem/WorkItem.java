package WorkItem;
import java.util.*;
import java.util.stream.*;

class Product
{
    private String id;
    private String title;
    private String asignee;
    private String priority;
    private String status;
    private double estimatedHours;
    
    Product(String id,
            String title,
            String asignee,
            String priority,
            String status,
            double estimatedHours)
    {
        this.id=id;
        this.title=title;
        this.asignee=asignee;
        this.priority=priority;
        this.status=status;
        this.estimatedHours=estimatedHours;
    }
    
    public String getid()
    {
        return id;
    }
    public String gettitle()
    {
        return title;
    }
    public String getasignee()
    {
        if(asignee==null)
        return "null";
        return asignee;
    }
    public String getpriority()
    {
        return priority;
    }
    public String getstatus()
    {
        return status;
    }
    public double getestimatedHours()
    {
        return estimatedHours;
    }
    
    @Override 
    public String toString()
    {
        return "Id ="+id+"\nTitle ="+title+"\nAssignee ="+asignee+"\npriority ="
                +priority+"\nstatus = "+status+"\nEstimatedHours = "+estimatedHours;  
    }
}
public class WorkItem 
{

    public static void main(String[] args) 
    {
        List<Product> li=Arrays.asList(new Product("P45","jdbc","keya","HIGH","IN_PROGRESS",5.00),
                                       new Product("P21","java","pinal","HIGH","IN_PROGRESS",8.00),
                                       new Product("P64","AD","tulsi","URGENT","DONE",5.00),
                                       new Product("P47","AJT","kanisha","URGENT","TODO",12.00),
                                       new Product("P75","SE",null,"LOW","BLOCKED",12.00));
        System.out.println("Category 1:");
        List<Product> l1 = li 
                .stream()
                .filter(e->e.getstatus().equalsIgnoreCase("IN_PROGRESS"))
                .filter(e->e.getasignee().equalsIgnoreCase("pinal"))
                .collect(Collectors.toList());
        l1.forEach(e->System.out.println(e.toString()));
        
        
        System.out.println("category 2:");
        List<Product> l2= li
                .stream()
                .filter(e->e.getpriority().equalsIgnoreCase("HIGH")||e.getpriority().equalsIgnoreCase("URGENT"))
                .filter(e->e.getestimatedHours()<8)
                .collect(Collectors.toList());
        l2.forEach(e->System.out.println(e.toString()));
        
        
        System.out.println("category 3:");
        List<Product> l3= li
                .stream()
                .filter(e->!e.getstatus().equalsIgnoreCase("DONE"))
                .filter(e->e.getasignee().equals("null"))
                .collect(Collectors.toList());
        l3.forEach(e->System.out.println(e.toString()));
    }
    
}
