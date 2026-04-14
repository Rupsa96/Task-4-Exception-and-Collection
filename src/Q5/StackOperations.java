package Q5;

import java.util.Stack;

class StackOperations {

    // Creating stack
    Stack<Integer> stack = new Stack<>();

    // Push method
    void pushElement(int value) {
        stack.push(value);
        System.out.println(value + " pushed into stack.");
    }

    // Pop method
    void popElement() {
        if (!stack.isEmpty()) {
            int removed = stack.pop();
            System.out.println(removed + " popped from stack.");
        } else {
            System.out.println("Stack is empty. Cannot pop.");
        }
    }

    // Check if stack is empty
    void checkEmpty() {
        if (stack.isEmpty()) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Stack is not empty.");
        }
    }
}
