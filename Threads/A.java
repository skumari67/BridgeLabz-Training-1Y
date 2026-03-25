
class User implements Runnable {
    String name;

    User(String name) { this.name = name; }

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " checking balance | Priority: " 
                                + Thread.currentThread().getPriority());
            try { Thread.sleep(2000); } 
            catch (Exception e) {}
        }
    }
}

class A {
    public static void main(String[] args) {
        Thread p = new Thread(new User("Premium"));
        Thread r = new Thread(new User("Regular"));
        Thread b = new Thread(new User("Basic"));

        p.setPriority(10);
        r.setPriority(5);
        b.setPriority(1);

        p.start(); r.start(); b.start();
    }
}