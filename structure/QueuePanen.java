package structure;

import model.Panen;

public class QueuePanen {
    private Panen[] data;
    private int front, rear, size;

    public QueuePanen(int kapasitas) {
        data = new Panen[kapasitas];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(Panen panen) {
        if (size == data.length) {
            System.out.println("Antrian truk penuh!");
            return;
        }
        rear = (rear + 1) % data.length;
        data[rear] = panen;
        size++;
    }

    public Panen dequeue() {
        if (isEmpty()) return null;
        Panen result = data[front];
        front = (front + 1) % data.length;
        size--;
        return result;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Tambahkan method toArray()
    public Panen[] toArray() {
        Panen[] result = new Panen[size];
        for (int i = 0; i < size; i++) {
            int index = (front + i) % data.length;
            result[i] = data[index];
        }
        return result;
    }
}
