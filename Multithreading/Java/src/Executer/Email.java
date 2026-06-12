package Executer;
public class Email implements Runnable {
    public void run() {
        System.out.println(Thread.currentThread().getName() + " Sending Email...");
    }
}