package Stack;

import java.util.Stack;

public class StackDemo {
    static void main() {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        System.out.println(stack);
        Integer removedElement = stack.pop();
//        Integer removedElement = stack.pop();
//        Integer removedElement = stack.pop();
        System.out.println(removedElement);
        System.out.println(stack.size());
        Integer peek = stack.peek();
        System.out.println(peek);


    }
}
