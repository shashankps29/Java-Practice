 abstract class Screen {
    void screen1(){
        System.out.println("screen1");
    }
     abstract String screen2();
}
class A extends  Screen {
    void screen1() {
        super.screen1();
    }

    String screen2() {
        return "screen2override";
    }
}

 class B extends  Screen {
     void screen1() {
         super.screen1();
     }


     String screen2() {
         return "screen2override";
     }
 }
 class C extends  A {

    @Override
     void screen1() {
         System.out.println("different");;
     }
     String screen2() {
         return "Different";
     }
 }
