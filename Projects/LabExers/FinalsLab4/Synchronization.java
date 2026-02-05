class Wallet {
    int balance = 1000;


    synchronized void buy(String name) {
        if (balance >= 300) {
            balance -= 300;
            System.out.println(name + " bought item. Balance: " + balance);
        } else {
            System.out.println(name + " failed. Not enough money.");
        }
    }
}

public class Synchronization {
    public static void main(String[] args) {
        // Create the Shared Wallet
        Wallet groupWallet = new Wallet();

        Thread t1 = new Thread(() -> groupWallet.buy("Emman"));
        Thread t2 = new Thread(() -> groupWallet.buy("Paquito"));
        Thread t3 = new Thread(() -> groupWallet.buy("Leila"));
        Thread t4 = new Thread(() -> groupWallet.buy("Kiel"));

        //Start them all
        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
