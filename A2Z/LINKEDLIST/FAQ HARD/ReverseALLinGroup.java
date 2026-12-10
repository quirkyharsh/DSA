/*Definition of singly linked list:
class ListNode {
    int val;
    ListNode next;

    ListNode() {
        val = 0;
        next = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
    }

    ListNode(int data1, ListNode next1) {
        val = data1;
        next = next1;
    }
}
 */

class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        ArrayList<Integer> list = new ArrayList<>();

        while(temp != null){
            list.add(temp.val);

            if(temp.val == k){
                break;
            }

            temp = temp.next;
        }

        int i = list.size();

        ListNode tempp = head;

        while(tempp.next != temp){
            tempp.val = list.get(i);
            i--;

            tempp = tempp.next;
        }

        return head;
    }
}