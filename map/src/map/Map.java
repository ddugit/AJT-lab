package Map;
import java.util.*;

class Student {
    int rn;
    String name;
    int marks;
    Student(int rn,String name,int marks)
    {
        this.rn = rn;
        this.name = name;
        this.marks = marks;
    }
}
public class Map 
{
    
    public static void main(String[] args) 
    {
       ArrayList<Student> SIt=new ArrayList<>();
       SIt.add(new Student(45,"keya",20));
       SIt.add(new Student(21,"pinal",30));
       SIt.add(new Student(64,"tulsi",28));
       
       ArrayList<Student> SCe=new ArrayList<>();
       SCe.add(new Student(22,"palak",36));
       SCe.add(new Student(12,"vidhi",30));
       SCe.add(new Student(30,"harmi",32));
       
       Map<String,List<Student>> Dep =new HashMap<>();
       Dep.put("IT",SIt);
       Dep.put("CE",SCe);
       
       Map<String,Map<String,List<Student>>> College =new HashMap<>();
       College.put("DDU",Dep);
       College.put("Nirma",Dep);
       
       for(String c:College.keySet())
       {
           if(c.equals("DDU"))
           {
               for(String d:Dep.keySet())
               {
                   if(c.equals("CE"))
                   {
                       for(Student s: SIt)
                       {
                           if(s.marks>25)
                           System.out.println(s.rn +" "+ s.name+" "+s.marks);
                       }
                   }
               }
           }
       }
    }
    
}
