
class Ticket extends Thread {
    int id; String type;

    Ticket(int id, String type) {
        this.id = id; this.type = type;
    }

    public void run() {
        try {
            System.out.println("Ticket " + id + " (" + type + ") started by "
                    + getName());

            Thread.sleep((int)(Math.random() * 5000));

            System.out.println("Ticket " + id + " completed");
        } catch (Exception e) {}
    }
}

class TicketingSystem {
    public static void main(String[] args) {
        Ticket t1 = new Ticket(1, "Critical");
        Ticket t2 = new Ticket(2, "Query");

        t1.setPriority(10);
        t2.setPriority(2);

        t1.start(); t2.start();
    }
}