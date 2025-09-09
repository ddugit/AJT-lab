package lambdademo;
 @FunctionalInterface
 interface MathOperation
{
    int operation(int a,int b);
}

public class Lambdademo {

    public static void main(String[] args) {
         
        MathOperation add=(int a,int b)->a+b;
        MathOperation sub=(int a,int b)->a-b;
        MathOperation mul=(int a,int b)->a*b;
        MathOperation div=(int a,int b)->a/b;
        
        System.out.println("Addition: " +operate(10,25,add));
        System.out.println("Substraction: " +operate(10,25,sub));
        System.out.println("Multiplication: " +operate(10,25,mul));
        System.out.println("Division: " +operate(10,25,div));
    }
    static private int operate(int a,int b, MathOperation op)
    {
        return op.operation(a, b);
    }
}
