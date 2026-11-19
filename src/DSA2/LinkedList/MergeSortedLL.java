package DSA2.LinkedList;

import java.util.LinkedList;

/**
 * Find the mid with slow and fast pointer
 * Break the LL into two at mid
 * Call merged sort separately
 * Merge two sorted LL
 */
public class MergeSortedLL {
    public static void main(String[] args) {

    }

    public Node sortList(Node A) {
        if(A == null || A.next == null){
            return A;
        }

        Node mid = findMiddle(A);
        Node second = mid.next;
        mid.next = null;
        Node left = sortList(A);
        Node right = sortList(second);
        return merge(left, right);

    }

    public Node findMiddle(Node A){
        Node temp = A;
        Node slow = temp;
        Node fast = temp.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;

    }

    public Node merge(Node left, Node right) {
        Node dummy = new Node(0);
        Node tail = dummy;

        while (left != null && right != null) {
            if (left.value <= right.value) {
                tail.next = left;
                left = left.next;
            } else {
                tail.next = right;
                right = right.next;
            }
            tail = tail.next;
        }

        tail.next = (left != null) ? left : right;
        return dummy.next;
    }

}
