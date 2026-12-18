
class PrintJob {
    String jobId;
    String studentName;
    String documentName;
    int pages;

    PrintJob(String jobId, String studentName,
             String documentName, int pages) {
        this.jobId = jobId;
        this.studentName = studentName;
        this.documentName = documentName;
        this.pages = pages;
    }

    public String toString() {
        return jobId + " | " + studentName +
                " | " + documentName +
                " | Pages: " + pages;
    }
}

class CircularArrayQueue {
    private PrintJob[] queue;
    private int front;
    private int count;
    private int capacity;

    CircularArrayQueue() {
        capacity = 4;
        queue = new PrintJob[capacity];
        front = 0;
        count = 0;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getFront() {
        return isEmpty() ? -1 : front;
    }

    public int getRear() {
        return isEmpty() ? -1 :
                (front + count - 1) % capacity;
    }

    public void enqueue(PrintJob job) {
        if (isFull()) {
            expandCapacity();
        }

        int rear = (front + count) % capacity;
        queue[rear] = job;
        count++;

        System.out.println(job.jobId + " added successfully.");
    }

    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty. No job to print.");
            return;
        }

        System.out.println("Printing: " + queue[front]);

        queue[front] = null;
        front = (front + 1) % capacity;
        count--;

        if (count == 0) {
            front = 0;
        }
    }

    public void displayAll() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        for (int i = 0; i < count; i++) {
            int index = (front + i) % capacity;
            System.out.println(queue[index]);
        }
    }

    public void expandCapacity() {
        int newCapacity = capacity * 2;
        PrintJob[] newQueue = new PrintJob[newCapacity];

        for (int i = 0; i < count; i++) {
            newQueue[i] = queue[(front + i) % capacity];
        }

        queue = newQueue;
        capacity = newCapacity;
        front = 0;

        System.out.println("Capacity expanded to " + capacity);
    }
}

public class PrintJobQueue {
    public static void main(String[] args) {

        CircularArrayQueue q = new CircularArrayQueue();

        PrintJob j101 = new PrintJob(
                "J101", "Warsame", "Assignment.docx", 5);

        PrintJob j102 = new PrintJob(
                "J102", "Ahmed", "Report.pdf", 10);

        PrintJob j103 = new PrintJob(
                "J103", "Amina", "Research.docx", 8);

        PrintJob j104 = new PrintJob(
                "J104", "Hassan", "Project.pdf", 12);

        PrintJob j105 = new PrintJob(
                "J105", "Maryan", "Notes.docx", 4);

        PrintJob j106 = new PrintJob(
                "J106", "Abdi", "Book.pdf", 15);

        PrintJob j107 = new PrintJob(
                "J107", "Fatima", "Exam.docx", 6);

        System.out.println("===== STEP 1: NEW QUEUE =====");

        System.out.println("Size: " + q.size());
        System.out.println("Empty: " + q.isEmpty());
        q.dequeue();

        System.out.println("\n===== STEP 2: ENQUEUE J101-J104 =====");

        q.enqueue(j101);
        q.enqueue(j102);
        q.enqueue(j103);
        q.enqueue(j104);

        System.out.println("Size: " + q.size());
        System.out.println("Full: " + q.isFull());
        System.out.println("Capacity: " + q.getCapacity());

        System.out.println("\n===== STEP 3: DEQUEUE TWICE =====");

        q.dequeue();
        q.dequeue();

        System.out.println("Size: " + q.size());

        System.out.println("\n===== STEP 4: WRAP AROUND =====");

        q.enqueue(j105);
        q.enqueue(j106);

        System.out.println("Front: " + q.getFront());
        System.out.println("Rear: " + q.getRear());
        System.out.println("Size: " + q.size());

        System.out.println("\n===== STEP 5: EXPANSION =====");

        q.enqueue(j107);

        System.out.println("Capacity: " + q.getCapacity());
        System.out.println("Size: " + q.size());

        System.out.println("\n===== STEP 6: DISPLAY ALL =====");

        q.displayAll();

        System.out.println("\nDEQUEUE ALL JOBS:");

        while (!q.isEmpty()) {
            q.dequeue();
        }

        System.out.println("Size: " + q.size());
        System.out.println("Empty: " + q.isEmpty());

        System.out.println("\n===== STEP 7: EXPAND SEPARATELY =====");

        q.enqueue(j101);
        q.enqueue(j102);

        int oldSize = q.size();

        q.expandCapacity();

        System.out.println("New Capacity: " + q.getCapacity());
        System.out.println("Size: " + q.size());

        q.displayAll();

        System.out.println("\n===== TESTING COMPLETED =====");
    }
}
