public class QueueAntrian09 {
    NodeAntrian09 front, rear;
    int size = 0;
    int max = 10; 

    boolean isEmpty() {
        return front == null;
    }
    boolean isFull() {
        return size == max;
    }
    void clear() {
        front = rear = null;
        size = 0;
        System.out.println("Antrian berhasil dikosongkan.");
    }
    void enqueue(MahasiswaAntrian09 mhs) {
        if (isFull()) {
            System.out.println("Antrian penuh!");
            return;
        }
        NodeAntrian09 newNode = new NodeAntrian09(mhs);
        if (isEmpty()) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
        System.out.println("Mahasiswa masuk antrian.");
    }
    void dequeue() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
        } else {
            System.out.println("Memanggil:");
            front.data.tampil();
            front = front.next;
            size--;

            if (front == null) {
                rear = null;
            }
        }
    }
    void peekFront() {
        if (!isEmpty()) {
            System.out.println("Antrian terdepan:");
            front.data.tampil();
        } else {
            System.out.println("Antrian kosong");
        }
    }
    void peekRear() {
        if (!isEmpty()) {
            System.out.println("Antrian terakhir:");
            rear.data.tampil();
        } else {
            System.out.println("Antrian kosong");
        }
    }
    void print() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            NodeAntrian09 temp = front;
            System.out.println("Daftar Antrian:");

            while (temp != null) {
                temp.data.tampil();
                temp = temp.next;
            }
        }
    }
    void jumlah() {
        System.out.println("Jumlah mahasiswa dalam antrian: " + size);
    }
}