public class SingleLinkedList09 {
    Node09 head;
    Node09 tail;

    boolean isEmpty() {
        return head == null;
    }
    public void print() {
    if (isEmpty()) {
        System.out.println("Linked list kosong");
    } else {
        Node09 tmp = head;
        System.out.println("Isi Linked List:\t");
        while (tmp != null) {
            tmp.data.tampilInformasi();
            tmp = tmp.next;
        }
        System.out.println("");
    }
}
    public void addFirst(Mahasiswa09 input) {
        Node09 ndInput = new Node09(input, null);
        if (isEmpty()) {
            head = tail = ndInput;
        } else {
            ndInput.next = head;
            head = ndInput;
        }
    }
    public void addLast(Mahasiswa09 input) {
        Node09 ndInput = new Node09(input, null);
        if (isEmpty()) {
            head = tail = ndInput;
        } else {
            tail.next = ndInput;
            tail = ndInput;
        }
    }
    public void insertAfter(String key, Mahasiswa09 input) {
        if (isEmpty()) return;

        Node09 temp = head;
        do {
            if (temp.data.nim.equalsIgnoreCase(key)) {
                Node09 ndInput = new Node09(input, temp.next);
                temp.next = ndInput;
                if (ndInput.next == null) {
                    tail = ndInput;
                }
                break;
            }
            temp = temp.next;
        } while (temp != null);
    }
    public void insertAt(int index, Mahasiswa09 input) {
        if (index < 0) {
            System.out.println("Indeks salah");
            return;
        }
         if (index == 0) {
            addFirst(input);
            return;
         }
         Node09 temp = head;
         for (int i = 0; i < index - 1; i++) {
            if (temp == null) return;
            temp = temp.next;
        }
        Node09 newNode09 = new Node09(input, temp.next);
        temp.next = newNode09;
        
        if (newNode09.next == null) {
            tail = newNode09;
        }
    }
    // MODIFIKASI PRAKTIKUM 2
        public Mahasiswa09 getData(int index) {
            Node09 tmp = head;
            for (int i = 0; i < index; i++) {
                if (tmp == null) return null;
                tmp = tmp.next;
            }
            if (tmp == null) return null;
            return tmp.data;
        }
         public int indexOf(String key) {
            Node09 temp = head;
            int index = 0;
            
            while (temp != null) {
                if (temp.data.nim.equalsIgnoreCase(key)) {
                    return index;
                }
                temp = temp.next;
                index++;
            }
            return -1;
        }
        public void removeFirst() {
            if (isEmpty()) {
                System.out.println("Linked list masih kosong, tidak dapat dihapus! ");
            } else if (head == tail) {
                head = tail = null;
            } else {
                head = head.next;
            }
        }
        public void removeLast() {
            if (isEmpty()) {
                System.out.println("Linked list masih kosong, tidak dapat dihapus!");
            } else if (head == tail) {
                head = tail = null;
            } else {
                Node09 temp = head;
                while (temp.next != tail) {
                    temp = temp.next;
                }
                temp.next = null;
                tail = temp;
            }
        }
        public void remove(String key) {
            if (isEmpty()) {
                System.out.println("Linked List masih kosong, tidak dapat dihapus!");
                return;
            }
            if (head.data.nim.equalsIgnoreCase(key)) {
                removeFirst();
                return;
            }
            Node09 temp = head;
            while (temp.next != null) {
                if (temp.next.data.nim.equalsIgnoreCase(key)) {
                    temp.next = temp.next.next;
                    if (temp.next == null) {
                        tail = temp;
                    }
                    break;
                }
                temp = temp.next;
            }
        }
    public void removeAt(int index) {
        if (isEmpty()) return;
        if (index == 0) {
            removeFirst();
            return;
        }
        Node09 temp = head;
        for (int i = 0; i < index - 1; i++) {
            if (temp == null || temp.next == null) return;
            temp = temp.next;
        }
        temp.next = temp.next.next;
        if (temp.next == null) {
            tail = temp;
        }
    }
}