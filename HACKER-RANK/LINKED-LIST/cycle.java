Scanner scanner = new Scanner(System.in);
if (!scanner.hasNextInt()) {
    return;
}
int tests = scanner.nextInt();

class SinglyLinkedListNode {
    int data;
    SinglyLinkedListNode next;

    SinglyLinkedListNode(int data) {
        this.data = data;
    }
}

for (int t = 0; t < tests; t++) {
    if (!scanner.hasNextInt()) {
        break;
    }
    int n = scanner.nextInt();
    SinglyLinkedListNode head = null;
    SinglyLinkedListNode tail = null;
    SinglyLinkedListNode[] nodes = new SinglyLinkedListNode[Math.max(0, n)];

    for (int i = 0; i < n; i++) {
        if (!scanner.hasNextInt()) {
            break;
        }
        SinglyLinkedListNode node = new SinglyLinkedListNode(scanner.nextInt());
        nodes[i] = node;
        if (head == null) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
    }

    int cycleIndex = -1;
    if (scanner.hasNextInt()) {
        cycleIndex = scanner.nextInt();
    }
    if (tail != null && cycleIndex >= 0 && cycleIndex < n) {
        tail.next = nodes[cycleIndex];
    }

    SinglyLinkedListNode slow = head;
    SinglyLinkedListNode fast = head;
    boolean hasCycle = false;

    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        if (slow == fast) {
            hasCycle = true;
            break;
        }
    }

    System.out.println(hasCycle ? 1 : 0);
}