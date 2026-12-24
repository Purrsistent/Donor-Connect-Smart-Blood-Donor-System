
package DonorConnect;

public class DonorLinkedList {

    Node head;

    // Add a donor record at the end
    public void addDonor(String data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
        } else {

            Node current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }
    }

    // Get donor record at a specific position
    public String getDonor(int index) {

        Node current = head;
        int count = 0;

        while (current != null) {

            if (count == index) {
                return current.data;
            }

            current = current.next;
            count++;
        }

        return null;
    }

    // Delete donor record at a specific position
    public void deleteDonor(int index) {

        if (head == null) {
            return;
        }

        if (index == 0) {
            head = head.next;
            return;
        }

        Node current = head;

        for (int i = 0; current != null && i < index - 1; i++) {
            current = current.next;
        }

        if (current != null && current.next != null) {
            current.next = current.next.next;
        }
    }

    // Count total donor records
    public int size() {

        int count = 0;
        Node current = head;

        while (current != null) {
            count++;
            current = current.next;
        }

        return count;
    }
}
