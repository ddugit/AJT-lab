/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package singleton;

/**
 *
 * @author User1
 */
class car{
String name;
private static car c=null;
private car(String name){
this.name=name;
}
public static car getcar(String name){
    if(c==null){
        c=new car(name);
    return c;
    }
    else{
    return c;
    }
}

        
}
public class Singleton {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        car c1 = car.getcar("mustang");
        car c2 = car.getcar("porsche");
        System.out.println(c1.name);
        System.out.println(c2.name);
    }
    
}
