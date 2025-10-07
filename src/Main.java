class EggOrChicken {
    private boolean eggTurn = true;

    public synchronized void sayEgg() {
        for (int i = 0; i < 5; i++) {
            while (!eggTurn) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Яичко");
            eggTurn = false;
            notify();
        }
    }

    public synchronized void sayChicken() {
        for (int i = 0; i < 5; i++) {
            while (eggTurn) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Курочка");
            eggTurn = true;
            notify();
        }
    }
}

class EggThread extends Thread {
    private final EggOrChicken ec;

    public EggThread(EggOrChicken ec) {
        this.ec = ec;
    }

    @Override
    public void run() {
        ec.sayEgg();
    }
}

class ChickenThread extends Thread {
    private final EggOrChicken ec;

    public ChickenThread(EggOrChicken ec) {
        this.ec = ec;
    }

    @Override
    public void run() {
        ec.sayChicken();
    }
}

public class Main {
    public static void main(String[] args) {
        EggOrChicken ec = new EggOrChicken();

        Thread egg = new EggThread(ec);
        Thread chicken = new ChickenThread(ec);

        egg.start();
        chicken.start();

        try {
            egg.join();
            chicken.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Спор решён: дружба победила!");
    }
}
