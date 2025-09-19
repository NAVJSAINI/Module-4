import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Stack;

public class Matchgroupingsymbols {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java MatchGroupingSymbols <filename>");
            return;
        }

        Stack<Character> stack = new Stack<>();

        try (Scanner input = new Scanner(new File(args[0]))) {
            while (input.hasNextLine()) {
                String line = input.nextLine();
                for (char ch : line.toCharArray()) {
                    if (ch == '(' || ch == '{' || ch == '[') {
                        stack.push(ch);
                    } else if (ch == ')' || ch == '}' || ch == ']') {
                        if (stack.isEmpty() || !isMatching(stack.pop(), ch)) {
                            System.out.println("Grouping symbols do NOT match.");
                            return;
                        }
                    }
                }
            }

            if (stack.isEmpty()) {
                System.out.println("Grouping symbols match correctly.");
            } else {
                System.out.println("Grouping symbols do NOT match.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + args[0]);
        }
    }

    private static boolean isMatching(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }
}
