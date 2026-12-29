/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        // copy node attach to next
        for (Node cur = head; cur != null; cur = cur.next.next) {
            Node node = new Node(cur.val);
            node.next = cur.next;
            cur.next = node;

        }

        // traverse cur node of random
        for (Node cur = head; cur != null; cur = cur.next.next) {
            if (cur.random != null) {
                cur.next.random = cur.random.next; // copy random
            }
        }

        Node dummy = new Node(0);
        Node tail = dummy;
        for (Node cur = head; cur != null; cur = cur.next, tail = tail.next) {
            Node copy = cur.next;
            tail.next = copy;
            cur.next = copy.next;
        }
        return dummy.next;
    }
}
