public class Queue16 {
    int[] data;
    int front;
    int rear;
    int size;
    int max;
    public Queue16(int n) {
        max = n;
        data = new int[max];
        size = 0;
        front = rear = -1;
    }
    public boolean isEmpety() {
        if (size == 0) {
            return true;
        } else {
            return false;
        }
    }
    public boolean isFull() {
        if (size == max) {
            return true;
        } else {
            return false;
        }
    }
    public void peek() {
        if (!isEmpety()) {
            System.out.println("elemen terdepan : " + data[front]);
        } else {
            System.out.println("queue masih kosong");
        }
    }
    public void print() {
        if (isEmpety()) {
            System.out.println("queue masih kosong");
        } else {
            int i = front;
            while (i !=rear) {
                System.out.println(data[i] + "");
                i = (i + 1) % max;
            }
            System.out.println(data[i] + " ");
            System.out.println("jumlah elemen = " + size);
        }
    }
    public void clear() {
        if (!isEmpety()) {
            front = rear = -1;
            size = 0;
            System.out.println("queue berhasil dikosongkan");
        } else {
            System.out.println("queue masih kosong");
        }
    }
    public void Enqueue(int dt) {
        if (isFull()) {
            System.out.println("queue sudah penuh");
            System.exit(0);
        } else {
            if (isEmpety()) {
                front = rear = 0;
            } else {
                if (rear == max - 1) {
                    rear = 0;
                } else {
                    rear++;
                }
            }
            data[rear] = dt;
            size++;
        }
    }
    public int dequeue() {
        int dt = 0;
        if (isEmpety()) {
            System.out.println("queue masih kosong");
            System.exit(0);
        } else {
            dt = data[front];
            size--;
            if (isEmpety()) {
                front = rear = -1;
            } else {
                if (front == max -1) {
                    front = 0;
                } else {
                    front++;
                }
            }
        }
        return dt;
    }

}
