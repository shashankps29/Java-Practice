    class   Counter {
        int count = 0;

        public void increment() {
            count++;
        }
    }

    class MyRunnable implements Runnable {
        Counter counter;
        MyRunnable(Counter counter){
            this.counter = counter;
        }

        public void run() {
            for(int i=1;i<=5;i++){

                    counter.increment();

                try{
                    Thread.sleep(1000);
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
        }
    }
     class MyRunnable2 implements Runnable {

         Counter counter;
         MyRunnable2(Counter counter){
             this.counter = counter;
         }
        public void run() {

            for(int i=1;i<=5;i++){

                    counter.increment();

                try{
                    Thread.sleep(1000);
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
        }
    }

