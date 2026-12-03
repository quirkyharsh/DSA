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
    if (!scanner.hasNextInt()) {
        break;
    }
    int mergeNodeNum = scanner.nextInt();

    if (!scanner.hasNextInt()) {
        break;
    }
    int n1 = scanner.nextInt();
    Node head1 = null, tail1 = null;
    Node[] list1Nodes = new Node[Math.max(0, n1)];
    for (int i = 0; i < n1; i++) {
        if (!scanner.hasNextInt()) {
            break;
        }
        Node node = new Node(scanner.nextInt());
        list1Nodes[i] = node;
        if (head1 == null) {
            head1 = tail1 = node;
        } else {
            tail1.next = node;
            tail1 = node;
        }
    }

    if (!scanner.hasNextInt()) {
        break;
    }
    int n2 = scanner.nextInt();
    Node head2 = null, tail2 = null;
    for (int i = 0; i < n2; i++) {
        if (!scanner.hasNextInt()) {
            break;
        }
        Node node = new Node(scanner.nextInt());
        if (head2 == null) {
            head2 = tail2 = node;
        } else {
            tail2.next = node;
            tail2 = node;
        }
    }

    if (tail2 != null && mergeNodeNum >= 0 && mergeNodeNum < n1) {
        tail2.next = list1Nodes[mergeNodeNum];
    }

    Node ptrA = head1;
    Node ptrB = head2;
    while (ptrA != ptrB) {
        ptrA = (ptrA != null) ? ptrA.next : head2;
        ptrB = (ptrB != null) ? ptrB.next : head1;
    }

    if (ptrA != null) {
        System.out.println(ptrA.data);
    }
}
    }
}