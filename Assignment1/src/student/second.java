package student;
public class second {
    // assignment (((((10+2)+2)-2)*2)/2)    
    public int sum(int a, int b) {
        int c = a + b;
        System.out.println("sum: " + c);
        return c;
    }
    public int sub(int a, int b) {
        int c = a - b;
        System.out.println("sub: " + c);
        return c;
    }
    public int mul(int a, int b) {
        int c = a * b;
        System.out.println("mul: " + c);
        return c;
    }
    public int div(int a, int b) {
        int c = a / b;
        System.out.println("div: " + c);
        return c;
    }
    public static void main(String[] args) {
        second a1 = new second();
        int result1 = a1.sum(10, 2);      
        int result2 = a1.sum(result1, 2); 
        int result3 = a1.sub(result2, 2); 
        int result4 = a1.mul(result3, 2); 
        int finalResult = a1.div(result4, 2); 

        System.out.println("Final Result = " + finalResult);
    }
}