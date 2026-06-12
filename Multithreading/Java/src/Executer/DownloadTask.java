package Executer;

public class DownloadTask implements Runnable {
        public void run() {
            System.out.println(Thread.currentThread().getName() + " Downloading...");
            try { Thread.sleep(1000); } catch (Exception e) {}
        }
    }

