package lab1;

import java.util.ArrayDeque;
import java.util.Deque;

public class Laba11 {
    public boolean checkPairs(String str){
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            }
            else {
                if (stack.isEmpty()) {
                    return false;
                }
                char last = stack.pop();
                if (ch == ')' && last != '(') {
                    return false;
                }
                if (ch == ']' && last != '[') {
                    return false;
                }
                if (ch == '}' && last != '{') {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}