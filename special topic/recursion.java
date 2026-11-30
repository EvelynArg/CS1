// Class for the linked list example
class Node {

    int data;
    Node next;

    // Constructor
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}


public class recursion {

    // This method is an example of recursion.
    // The method calls itself using n - 1.
    public static int factorial(int n) {

        // Base case: this stops the recursion.
        if (n == 0) {
            return 1;
        }

        // Recursive call
        return n * factorial(n - 1);
    }


    public static void main(String[] args) {

        // Problem 1:

        int[][] nums = {
            {5, 10, 15},
            {20, 25, 30}
        };

        for (int r = 0; r < nums.length; r++) {
            for (int c = 0; c < nums[r].length; c++) {
                System.out.println("nums[" + r + "][" + c + "] = " + nums[r][c]);
            }
        }


        // Problem 2:
        // What is recursion?
       //Recursion is when a method calls itself to solve a problem until it reaches a base case that stops it. 
       //For example, factorial can use recursion because factorial(10) calls factorial(9), then factorial(8), and continues until it reaches 0.
       //10 * 9 * 8 * 7 * 6 * 5 * 4 * 3 * 2 * 1 = 3628800

        int f = factorial(10);

        System.out.println("Factorial of 10: " + f);

        // What is a linked list?
        //A linked list is a group of nodes connected together. Each node has some data and a reference to the next node.
        //For example, if one node has 10 and the next node has 20, they can be connected like 10 -> 20 -> null

        Node first = new Node(10);
        Node second = new Node(20);

        first.next = second;

        System.out.println("First node: " + first.data);//first node: the value is 10 
        System.out.println("Second node: " + first.next.data);//Here,  first.next references the next node (second.data), whose value is 20
        System.out.println("Second node: " + second.data);//first.next.data have the same value to second.data because frist.next references second.data
    }
}