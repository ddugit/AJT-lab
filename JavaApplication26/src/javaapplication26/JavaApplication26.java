package javaapplication26;
//simple calculator using lambda programming
@FunctionalInterface
interface MathOperation{
    int operation(int a,int b);
}

public class JavaApplication26 {
    
    static int operate(int a,int b, MathOperation mo){
    return mo.operation(a,b);
}
    public static void main(String[] args) {
        MathOperation addition = (int a,int b)->a+b;
        MathOperation subtraction = (int a,int b)->a-b;
        MathOperation multiplication = (int a,int b)->a*b;
        System.out.println("addition is:"+(operate(10,20,addition)));
        System.out.println("addition is:"+(operate(10,20,subtraction)));
        System.out.println("addition is:"+(operate(10,20,multiplication)));
      
    }
    
}
