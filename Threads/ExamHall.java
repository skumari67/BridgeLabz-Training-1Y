
class Task extends Thread {
    String name; int delay;

    Task(String n, int d) { name = n; delay = d; }

    public void run() {
        try {
            Thread.sleep(delay);
            System.out.println(name + " started | State: " + getState());
        } catch (Exception e) {}
    }
}

class ExamHall{
    public static void main(String[] args) {
        Task entry = new Task("Entry", 0);
        Task paper = new Task("Paper", 5000);
        Task attend = new Task("Attendance", 10000);

        paper.setPriority(10);
        attend.setPriority(8);
        entry.setPriority(5);

        entry.start(); paper.start(); attend.start();
    }
}