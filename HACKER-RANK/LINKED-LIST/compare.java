import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner scanner = new Scanner(System.in);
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
    Node head1 = null, tail1 = null;
    for (int i = 0; i < n1; i++) {
        Node node = new Node(scanner.nextInt());
        if (head1 == null) {
            head1 = tail1 = node;
        } else {
            tail1.next = node;
            tail1 = node;
        }
    }

    int n2 = scanner.nextInt();
    Node head2 = null, tail2 = null;
    for (int i = 0; i < n2; i++) {
        Node node = new Node(scanner.nextInt());
        if (head2 == null) {
            head2 = tail2 = node;
        } else {
            tail2.next = node;
            tail2 = node;
        }
    }

    Node p1 = head1, p2 = head2;
    boolean equal = true;
    while (p1 != null && p2 != null) {
        if (p1.data != p2.data) {
            equal = false;
            break;
        }
        p1 = p1.next;
        p2 = p2.next;
    }
    if (p1 != null || p2 != null) {
        equal = false;
    }

    System.out.println(equal ? 1 : 0);
}
    }
}