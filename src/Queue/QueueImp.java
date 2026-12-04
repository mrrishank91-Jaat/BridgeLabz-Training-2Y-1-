package Queue;

public class QueueImp {
    int[] arr = new int[5];
    int front;
    int rear;
    int size;

    public void display() {
        int index = front;
        for (int i = 0; i < size; i++) {
            System.out.println(arr[index]);
            index = (index + 1) % arr.length;
        }
    }

    public void enQueue(int data) {
        if (size == arr.length) {
            System.out.println("Queue is full");
            return;
        }
        arr[rear] = data;
        rear = (rear + 1) % arr.length;
        size++;
    }

    public void deQueue() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return;
        }
        int data = arr[front];
        front = (front + 1) % arr.length;
        size--;
        System.out.println(data + " element removed");
    }

    public void deQueu() {
        deQueue();
    }

    public static void main(String[] args) {
        QueueImp q1 = new QueueImp();

        q1.enQueue(10);
        q1.enQueue(20);
        q1.enQueue(30);
        q1.enQueue(40);
        q1.enQueue(50);

        q1.enQueue(60);

        q1.display();

        q1.deQueu();
        q1.deQueu();
        q1.deQueu();
        q1.deQueu();
        q1.deQueu();

        q1.deQueu();

        q1.display();
    }
}