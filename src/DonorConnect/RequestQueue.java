
package DonorConnect;

public class RequestQueue {

    Node front;
    Node rear;
    int count = 0;

    class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    // Add request at the rear
    public void enqueue(String data) {

        Node newNode = new Node(data);

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        count++;
    }

    // Remove oldest request from the front
    public String dequeue() {

        if (front == null) {
            return null;
        }

        String data = front.data;

        front = front.next;

        if (front == null) {
            rear = null;
        }

        count--;

        return data;
    }

    // Get request at a specific position
    public String getRequest(int index) {

        Node current = front;
        int position = 0;

        while (current != null) {

            if (position == index) {
                return current.data;
            }

            current = current.next;
            position++;
        }

        return null;
    }

    // Delete request at a specific position
    public void removeAt(int index) {

        if (index < 0 || index >= count) {
            return;
        }

        if (index == 0) {
            dequeue();
            return;
        }

        Node current = front;

        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }

        Node removed = current.next;
        current.next = removed.next;

        if (removed == rear) {
            rear = current;
        }

        count--;
    }

    // Return total requests
    public int size() {
        return count;
    }
}
