package Executer;

public class Fetch implements Runnable{
    public void run() {
        int[] arr = { 2,5,3,5,4,22};

        try{
            for(int i=0; i<arr.length; i++){
                if(arr[i]==3){
                    System.out.println(i);
                }
                Thread.sleep(1000);
            }
        }
        catch (Exception e){
            System.out.println("Number does not exist");
        }
    }
}
