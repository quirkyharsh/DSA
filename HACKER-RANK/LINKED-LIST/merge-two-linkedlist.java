import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner scanner = new Scanner(System.in);
if (!scanner.hasNextInt()) {
    return;
}
int tests = scanner.nextInt();

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

for (int t = 0; t < tests; t++) {
    int n1 = scanner.nextInt();
    Node headA = null, tailA = null;
    for (int i = 0; i < n1; i++) {
        Node node = new Node(scanner.nextInt());
        if (headA == null) {
            headA = tailA = node;
        } else {
            tailA.next = node;
            tailA = node;
        }
    }

    int n2 = scanner.nextInt();
    Node headB = null, tailB = null;
    for (int i = 0; i < n2; i++) {
        Node node = new Node(scanner.nextInt());
        if (headB == null) {
            headB = tailB = node;
        } else {
            tailB.next = node;
            tailB = node;
        }
    }

    Node dummy = new Node(0);
    Node tail = dummy;
    while (headA != null && headB != null) {
        if (headA.data <= headB.data) {
            tail.next = headA;
            headA = headA.next;
        } else {
            tail.next = headB;
            headB = headB.next;
        }
        tail = tail.next;
    }
    tail.next = (headA != null) ? headA : headB;

    StringBuilder sb = new StringBuilder();
    for (Node curr = dummy.next; curr != null; curr = curr.next) {
        if (sb.length() > 0) {
            sb.append(' ');
        }
        sb.append(curr.data);
    }
    System.out.println(sb.toString());
}
    }
}