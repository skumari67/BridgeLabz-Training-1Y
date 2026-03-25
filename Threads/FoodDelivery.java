
class Order implements Runnable {
    int id, time;

    Order(int id, int time) {
        this.id = id; this.time = time;
    }

    public void run() {
        try {
            System.out.println("Order " + id + " Picked up");
            Thread.sleep(time * 1000);

            System.out.println("Order " + id + " In Transit");
            Thread.sleep(time * 1000);

            System.out.println("Order " + id + " Delivered by "
                    + Thread.currentThread().getName());
        } catch (Exception e) {}
    }
}

class FoodDelivery {
    public static void main(String[] args) {
        Thread t1 = new Thread(new Order(1, 2));
        Thread t2 = new Thread(new Order(2, 3));

        t1.setPriority(10);
        t2.setPriority(5);

        t1.start(); t2.start();
    }
}