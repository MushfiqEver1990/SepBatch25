package student;
//Assignment2------------(((((10*3)+2)*4)-4)/2)
public class secondTwo {
	public int sum(int a, int b){
		int c = a + b;
		System.out.println("sum: " + c);
		return c;
	}
	public int mul(int a, int b)
	{
		int c = a * b;
		System.out.println("mul: " + c);
		return c;
	}
	public int sub(int a, int b)
	{
		int c = a - b;
		System.out.println("sub: " + c);
		return c;
	}
	public int div(int a, int b){
		int c = a / b;
		System.out.println("result is: " + c);
		return c;
	}
	public static void main(String[] args) {
		secondTwo a2 = new secondTwo();
		int result1 = a2.mul(10, 3);
		int result2 = a2.sum(result1, 2);
		int result3 = a2.mul(result2, 4);
		int result4 = a2.sub(result3, 4);
		a2.div(result4, 2);	
	}
}
