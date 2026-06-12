package Executer;

import java.util.Scanner;

public class Login implements Runnable  {
    private String name;

    public Login(String name) {
        this.name = name;
    }

    public void run() {

        if ("Shanky".equals(name)) {
            System.out.println(Thread.currentThread().getName() + " Logged In...");
        } else {
            System.out.println("User Not Found! Register First.");
        }
    }
}
