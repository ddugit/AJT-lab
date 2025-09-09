package mapds;
import java.util.*;

public class Mapds 
{
     public static void main(String[] args) 
     {
        Map<String,Integer> studentgrades =new HashMap<>();
    
        studentgrades.put("Alice", 95);
        studentgrades.put("Bob", 85);
        studentgrades.put("Charlie", 75);
     
        Iterator<Map.Entry<String, Integer>> entryIterator = studentgrades.entrySet().iterator();
    
        while (entryIterator.hasNext())
        {
        Map.Entry<String, Integer> entry = entryIterator.next();
        String studentName = entry.getKey();
        Integer score = entry.getValue();
        System.out.println("Student: " + studentName + ", Score: " + score);
        
        }
       
    }
    
}
