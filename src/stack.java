import java.util.Stack;

public class stack {

    public static void main(String[] args) {


        Stack<String> stack = new Stack<String>();

        stack.push("Math");
        stack.push("physic");
        stack.push("history");

        System.out.println(stack.empty());
        System.out.println(stack.peek());
        System.out.println(stack.firstElement());
        System.out.println(stack.search("Math"));

        System.out.println(stack);


    }
}
