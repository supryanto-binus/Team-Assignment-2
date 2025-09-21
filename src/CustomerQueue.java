public class CustomerQueue {

    private Node front;
    private Node rear;
    private int size;

    public CustomerQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void push(Customer customer) {
        Node newNode = new Node(customer);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;

        System.out.println(
            "Customer " + customer.getName() + " added to queue."
        );
        displayQueue();
    }

    public Customer pop() {
        if (front == null) {
            System.out.println("Queue is empty! No customer to serve.");
            return null;
        }

        Customer servedCustomer = front.customer;
        front = front.next;

        if (front == null) {
            rear = null;
        }
        size--;

        System.out.println("Serving customer: " + servedCustomer.getName());
        displayQueue();
        return servedCustomer;
    }

    public void displayQueue() {
        if (front == null) {
            System.out.println("Queue Status: EMPTY");
            System.out.println("Total customers in queue: 0");
            System.out.println("-----------------------------------");
            return;
        }

        System.out.println("Queue Status:");
        Node current = front;
        int position = 1;

        while (current != null) {
            System.out.println(
                "Position " + position + ": " + current.customer
            );
            current = current.next;
            position++;
        }

        System.out.println("Total customers in queue: " + size);
        System.out.println("-----------------------------------");
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int getSize() {
        return size;
    }

    public Customer peek() {
        if (front != null) {
            return front.customer;
        }
        return null;
    }
}
