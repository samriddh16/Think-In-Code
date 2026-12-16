import java.util.Stack;

class ListNode3 {
    int val;
    ListNode3 next;

    ListNode3() {}

    ListNode3(int val) {
        this.val = val;
    }

    ListNode3(int val, ListNode3 next) {
        this.val = val;
        this.next = next;
    }
}

public class LinkL4_AddTwoNumbers_II {
    public static void printList(ListNode3 head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static ListNode3 addTwoNumbers(ListNode3 l1, ListNode3 l2) {
        Stack<Integer> stack1 = new Stack<>();
        ListNode3 head = null;
        ListNode3 temp = null;
        while(l1 != null) {
            stack1.push(l1.val);
            l1 = l1.next;
        }
        Stack<Integer> stack2 = new Stack<>();
        while(l2 != null) {
            stack2.push(l2.val);
            l2 = l2.next;
        }

        int value=0,carry=0;
        while(!stack1.isEmpty() && !stack2.isEmpty()) {
            value = stack1.pop() + stack2.pop() + carry;
            carry = value / 10;
            value=value%10;

            head = new ListNode3(value);
            head.next = temp;
            temp = head;
        }
        while (!stack1.isEmpty()) {
            value = stack1.pop() + carry;
            carry = value / 10;
            value=value%10;

            head = new ListNode3(value);
            head.next = temp;
            temp = head;
        }
        while (!stack2.isEmpty()) {
            value = stack2.pop() + carry;
            carry = value / 10;
            value=value%10;

            head = new ListNode3(value);
            head.next = temp;
            temp = head;
        }
        if(carry>0){
            head = new ListNode3(carry);
            head.next = temp;
        }
        return head;
    }

    public static void main(String[] args) {
        ListNode3 l1 = new ListNode3(7);
        l1.next = new ListNode3(2);
        l1.next.next = new ListNode3(4);
        l1.next.next.next = new ListNode3(3);

        ListNode3 l2 = new ListNode3(5);
        l2.next = new ListNode3(6);
        l2.next.next = new ListNode3(4);
//        l2.next.next.next = new ListNode3(9);

        ListNode3 result = addTwoNumbers(l1, l2);
        printList(result);
    }
}
