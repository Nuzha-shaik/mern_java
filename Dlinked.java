class Dnode {
    int data;
    Dnode prev;
    Dnode next;
}

class DoublyLinkedList {
    Dnode head;
    Dnode tail;

    void addFirst(int value) {
        Dnode newNode = new Dnode();
        newNode.data = value;

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    void display() {
        Dnode temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String args[]) {
        DoublyLinkedList ob = new DoublyLinkedList();
        ob.addFirst(10);
        ob.addFirst(20);
        ob.display();
    }
}