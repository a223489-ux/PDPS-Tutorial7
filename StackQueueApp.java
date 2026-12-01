import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class StackQueueApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            sc.close();
            return;
        }

        int T = Integer.parseInt(sc.nextLine().trim());

        for (int t = 0; t < T; t++) {
            if (!sc.hasNextLine()) {
                break;
            }
            String line = sc.nextLine();
            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (int i = 0; i < line.length(); i++) {
                char ch = line.charAt(i);
                if (Character.isLetter(ch)) {
                    stack.push(ch);
                } else if (ch == '*') {
                    if (!stack.isEmpty()) {
                        queue.add(stack.pop());
                    }
                }
            }

            StringBuilder stackOut = new StringBuilder();
            while (!stack.isEmpty()) {
                stackOut.append(stack.pop());
            }

            StringBuilder queueOut = new StringBuilder();
            while (!queue.isEmpty()) {
                queueOut.append(queue.remove());
            }

            System.out.println("[" + stackOut + "] [" + queueOut + "]");
        }

        sc.close();
    }
}
