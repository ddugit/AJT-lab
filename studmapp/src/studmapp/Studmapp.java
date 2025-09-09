
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class help{

String id;
String title;
String assignee;
String priority;
String status;
Double estimateHours;
public help(String id,
String title,
 String asssignee,
String priority,
String status,
Double estimateHours){
this.id =id;
this.title= title;
this.assignee= asssignee;
this.priority= priority;
this.status=status;
this.estimateHours= estimateHours;

}

public String toString(){

return id+
title+
  assignee+
 priority+
status;

}



}

class help2{

public static void main(String[] args){


help h1=new help("1","T1","TOM CRUISE","HIGH","IN_PROGRESS",8.9);
help h2=new help("2","T2","TOM CRUISE","URGENT","IN_PROGRESS",7.8);
help h3=new help("3","T3","TOM CRUISE","FF","FF",8.0);
help h4=new help("4","T4","TR","FF","FF",5.6);
List<help> h5=  Arrays.asList(h1,h2,h3,h4);


h5.stream().filter(e->e.assignee.equals("TOM CRUISE")&&e.priority.equals("HIGH")||e.priority
.equals("URGENT")&&e.estimateHours<=8.0&&e.status.equals("")).forEach(System.out::println);


}

}