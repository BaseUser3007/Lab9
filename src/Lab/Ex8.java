package Lab;

public class Ex8 {
    static void main(String[] args) {
        MyList list = new MyList();

        list.createTail(3);
        list.addFirst(10);
        list.addLast(10);
        list.insert(4, 12);
        System.out.println(list.toStringRec());

        list.removeFirst();
        list.removeLast();
        list.remove(3);
        System.out.println(list.toStringRec());

        MyList recList = new MyList();
        recList.createHeadRec(6);
        recList.createTail(0);
        System.out.println(recList.toStringRec());
    }
}

class MyList{
    private Node head = null;

    private static class Node { // КЛАСС - СТРУКТУРА ЭЛЕМЕНТА СПИСКА
        public int value; // значение
        public Node next;  // поле - ссылка (указатель) на следующий узел

        Node(int value, Node next) { // конструктор класса
            this.value = value;
            this.next = next;
        }
    }

    public void createHead(int n) {
        head = null;
        for (int i = n - 1; i >= 0; i--) {
            head = new Node(i, head);
        }
    }

    public void createTail(int n) {
        if (n <= 0) return;
        head = new Node(0, null);
        Node ref = head;
        for (int i = 1; i < n; i++) {
            ref.next = new Node(i, null);
            ref = ref.next;
        }
    }

    @Override
    public String toString() {
        String temp = "";
        Node ref = head;
        while (ref != null) {
            temp = " " + ref.value;
            ref = ref.next;
        }
        return temp;
    }

    public void addFirst(int value) {
        head = new Node(value, head);
    }

    public void addLast(int value) {
        if (head == null) {
            head = new Node(value, null);
            return;
        }
        Node ref = head;
        while (ref.next != null) {
            ref = ref.next;
        }
        ref.next = new Node(value, null);
    }

    public void insert(int index, int value) {
        if (index == 0) {
            addFirst(value);
            return;
        }
        Node ref = head;
        for (int i = 0; i < index - 1 && ref != null; i++) {
            ref = ref.next;
        }
        if (ref != null) {
            ref.next = new Node(value, ref.next);
        }
    }

    public void removeFirst() {
        if (head != null) head = head.next;
    }

    public void removeLast() {
        if (head == null || head.next == null) {
            head = null;
            return;
        }
        Node ref = head;
        while (ref.next.next != null) {
            ref = ref.next;
        }
        ref.next = null;
    }

    public void remove(int index) {
        if (index == 0) {
            removeFirst();
            return;
        }
        Node ref = head;
        for (int i = 0; i < index - 1 && ref != null; i++) {
            ref = ref.next;
        }
        if (ref != null && ref.next != null) {
            ref.next = ref.next.next;
        }
    }

    public void createHeadRec(int n) {
        head = nextHead(0, n);
    }

    private Node nextHead(int current, int last) {
        if(current == last)
            return null;
        return new Node(current, nextHead(current + 1, last));
    }

    public void createTailRec(int n) {
        if (n <= 0) return;
        head = nextTail(0, n);
    }

    private Node nextTail(int current, int last) {
        if(current == last)
            return null;
        Node node = new Node(current, null);
        node.next = nextTail(current + 1, last);
        return node;
    }

    public String toStringRec() {
        return nextString(head);
    }

    private String nextString(Node ref) {
        if(ref == null)
            return "";
        return " " + ref.value + nextString(ref.next);
    }
}


