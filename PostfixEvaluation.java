// Evaluate a Postfix Expression
// Topic: Stack

// Problem: Evaluate a postfix expression using a stack.

// In postfix notation, the operator appears after the operands.

import java.util.Scanner;
import java.util.Stack;

public class PostfixEvaluation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter postfix expression: ");
        String expression = sc.nextLine();

        Stack<Integer> stack = new Stack<>();

        String[] tokens = expression.trim().split("\\s+");

        try {
            for (String token : tokens) {

                if (token.matches("-?\\d+")) {
                    stack.push(Integer.parseInt(token));
                }

                else {
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException();
                    }

                    int b = stack.pop();
                    int a = stack.pop();

                    int result;

                    switch (token) {

                        case "+":
                            result = a + b;
                            break;

                        case "-":
                            result = a - b;
                            break;

                        case "*":
                            result = a * b;
                            break;

                        case "/":
                            if (b == 0) {
                                throw new ArithmeticException();
                            }
                            result = a / b;
                            break;

                        default:
                            throw new IllegalArgumentException();
                    }

                    stack.push(result);
                }
            }

            if (stack.size() != 1) {
                throw new IllegalArgumentException();
            }

            System.out.println("Result: " + stack.pop());

        } catch (ArithmeticException e) {
            System.out.println("Division by zero is not allowed.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid postfix expression.");
        }

        sc.close();
    }
}