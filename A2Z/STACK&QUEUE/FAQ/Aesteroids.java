import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (int num : asteroids) {
            if (stack.isEmpty()) {
                stack.push(num);
            } else if (stack.peek() > 0 && num > 0) {
                stack.push(num);
            } else if (stack.peek() > 0 && num < 0) {
                boolean numAlive = true;

                while (!stack.isEmpty() && stack.peek() > 0 && num < 0) {
                    int top = stack.peek();
                    int size = Math.abs(num);

                    if (top < size) {
                        stack.pop(); // top explodes; keep checking next asteroid on stack
                    } else if (top == size) {
                        stack.pop(); // both explode
                        numAlive = false;
                        break;
                    } else {
                        numAlive = false; // num explodes
                        break;
                    }
                }

                if (numAlive) {
                    stack.push(num);
                }
            } else {
                stack.push(num);
            }
        }

        int[] ans = new int[stack.size()];
        for (int i = ans.length - 1; i >= 0; i--) {
            ans[i] = stack.pop();
        }
        return ans;
    }
}