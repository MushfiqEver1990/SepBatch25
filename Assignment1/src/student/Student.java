package student;

public class Student {
        int age, rollNo;
		public void display1()
		{
		System.out.println("display1 is the method");
		}
	    public void display2()
	    {
	    System.out.println("display2 is the method");
	    }
	    public static void main(String[] args) 
	     {
	    	// Object 1: Deepak
	    	Student Deepak=new Student();
	    	Deepak.age=32;
	    	Deepak.rollNo=1;
	    	System.out.println("Deepak's Age: " + Deepak.age);
	        System.out.println("Deepak's Roll No: " + Deepak.rollNo);
	    	Deepak.display1();
	    	Deepak.display2();
	    	// Object 2: Deep
	    	Student Deep=new Student();
	    	Deep.age=35;
	    	Deep.rollNo=2;
	    	System.out.println("Deep's Age: " + Deep.age);
	        System.out.println("Deep's Roll No: " + Deep.rollNo);
	    	Deep.display1();
	    	Deep.display2();
	    }
}
