class Solution {
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ArrayList<Integer> list = new ArrayList<>();
        ListNode curr = head;
        
        while (curr != null) {
            list.add(curr.val);
            curr = curr.next;
        }

        Collections.sort(list);

        ListNode cur = head;
        int i = 0;
        while (cur != null && i < list.size()) {
            cur.val = list.get(i);
            i++;
            cur = cur.next;
        }

        return head;
    }
}