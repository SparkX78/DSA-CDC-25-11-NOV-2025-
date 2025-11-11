public class DSA_97 {
    static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val= val;
            this.next = next;
        }

        public static ListNode swap(ListNode head, int k){
            int length = 0;
            if(head == null) return null;
            ListNode curr = head;
            while(curr != null){
                length++;
                curr = curr.next;
            }
            if(k > length) return null;
            ListNode first = head;
            for(int i = 1; i < k; i++){
                first = first.next;
            }
            ListNode second = head;
            for(int i = 1; i < length-k+1; i++){
                second = second.next;
            }
            int temp = first.val;
            first.val = second.val;
            second.val = temp;

            return head;

        }
        public static void PrintList(ListNode head){
            ListNode temp = head;
            while(temp != null){
                System.out.print(temp.val + "->");
                temp = temp.next;
            }
            System.out.println("null");
        }
    }
    public static void main(String args[]){
        ListNode node = new ListNode(12);
        node.next = new ListNode(13);
        node.next.next = new ListNode(14);
        node.next.next.next = new ListNode(15);
        node.next.next.next.next = new ListNode(16);

        int k = 2;
        System.out.println("ORIGINAL LINKED LIST");
        node.PrintList(node);

        System.out.println("AFTER SWAPPING : ");
        node.swap(node, k);
        node.PrintList(node);

    }
    
}
