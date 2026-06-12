import Executer.DownloadTask;
import Executer.Email;
import Executer.Fetch;
import Executer.Login;

import java.util.Scanner;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        ExecutorService executor = Executors.newFixedThreadPool(2);
    try {
//        for (int i = 1; i <= 5; i++) {
//         ExecutorService r = Executors.newFixedThreadPool(2);
          executor.submit(new Login(name));
          executor.submit(new Email());

    }
    finally {
        executor.shutdown();
    }



        ExecutorService execute = Executors.newFixedThreadPool(2);
        try {
            for (int i = 1; i <= 5; i++) {
                execute.submit(new Fetch());

            }
        }
        finally {
            executor.shutdown();
        }


    }


    }
