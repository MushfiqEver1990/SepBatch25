package student;

public class GitChange {
    public int sum(int a, int b) {
        // Remove the redeclaration of a and b
        System.out.println("sum is = " + (a + b)); // This will print the sum
        return a + b; // Return the sum as well
    }

    public static void main(String[] args) {
        GitChange obj = new GitChange();
        int result = obj.sum(25, 15); // Example to call the sum method
        System.out.println("Returned sum: " + result);
    }
}
