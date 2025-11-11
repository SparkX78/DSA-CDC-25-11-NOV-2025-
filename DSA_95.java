public class DSA_95 {
    static class ListNode{
        int data;
        ListNode next;
        ListNode(int data){
            this.data = data;
            this.next = next;
        }

        public static ListNode MergeIN_Between(ListNode list1, ListNode list2, int a, int b){
            ListNode preA = list1;
            for(int i = 0; i < a-1; i++){
                preA = preA.next;
            }
            ListNode preB = preA.next;
            for(int i = 0; i < b-a; i++){
                preB = preB.next;
            }
            preA.next = list2;
            ListNode tail = list2;
            while(tail.next != null){
                tail = tail.next;
            }
            tail.next = preB.next;
            preB.next = null;

            return list1;

        }
        public static void printList(ListNode head){
            ListNode temp = head;
            while(temp != null){
                System.out.print(temp.data + " ->");
                temp = temp.next;
            }
            System.out.println();
        }
        
    }
    public static void main(String args[]){
        ListNode node1 = new ListNode(12);
        node1.next = new ListNode(25);
        node1.next.next = new ListNode(26); 
        node1.next.next.next = new ListNode(15);
        
        ListNode node2 = new ListNode(13);
        node2.next = new ListNode(14);
        int a = 1;
        int b = 2;
        System.out.println("BEFORE MERGING : ");
        node1.printList(node1);
        node2.printList(node2);

        System.out.println("AFTER MERGING : ");
        node1.MergeIN_Between(node1, node2, a, b);
        node1.printList(node1);

    }

    

    
}
