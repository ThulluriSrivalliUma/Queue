public class Queue {
    Node front=null;
    Node rear=null;
    public boolean isEmpty() {
        return front==null;
    }

    public void enqueue(int data){
        Node newNode=new Node(data);
        if (rear==null) {
            front=rear=newNode;
        } else {
            rear.next=newNode;
            rear=newNode;
        }
        System.out.println(data+" enqueued");
    }
    public void dequeue() {
        if (front==null) {
            System.out.println("Queue is empty.");
        } else {
            System.out.println(front.data+" dequeued");
            front=front.next;
            if (front==null) {
                rear=null;
            }
        }
    }
    public void display() {
        if (front==null) {
            System.out.println("Queue is empty");
            return;
        }
        Node temp=front;
        System.out.print("Queue: ");
        while (temp!=null) {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
}