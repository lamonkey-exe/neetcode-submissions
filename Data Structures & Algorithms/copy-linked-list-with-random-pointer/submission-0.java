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
        Map<Node, Node> nodes = new HashMap<>();

        Node curr = head;

        // Create new nodes and place them in map
        while (curr != null) {
            Node copied = new Node(curr.val);
            nodes.put(curr, copied);
            curr = curr.next;
        }

        // Add extra node as null
        // nodes.put(new Node(), null);

        curr = head;

        // Make all nodes point to their next nodes
        while (curr != null) {
            Node n = nodes.get(curr);
            n.next = nodes.get(curr.next);
            n.random = nodes.get(curr.random);
            curr = curr.next;
        }

        return nodes.get(head);
    }
}
