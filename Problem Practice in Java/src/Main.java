
interface Frosting {
    String getFrostingType();
}

interface Syrup {
    String getSyrupType();
}

class ChocolateFrost implements Frosting {

    @Override
    public String getFrostingType() {
        return "Chocolate Frosting";
    }
}

class StrawberryFrost implements Frosting {

    @Override
    public String getFrostingType() {
        return "Strawberry Frosting";
    }
}

class ChocolateSyrup implements Syrup {

    @Override
    public String getSyrupType() {
        return "Chocolate Syrup";
    }
}

class StrawberrySyrup implements Syrup {

    @Override
    public String getSyrupType() {
        return "Strawberry Syrup";
    }
}

class CakeBaker {

    private Frosting frosting;
    private Syrup syrup;


    public CakeBaker(Frosting frosting, Syrup syrup) {
        this.frosting = frosting;
        this.syrup = syrup;
    }

    public void bakeCake() {
        System.out.println("Cake baked with:");
        System.out.println(frosting.getFrostingType());
        System.out.println(syrup.getSyrupType());
    }
}


public class Main {

    public static void main(String[] args) {

        Frosting frosting = new ChocolateFrost();
        Syrup syrup = new StrawberrySyrup();
        CakeBaker cake = new CakeBaker(frosting, syrup);

        cake.bakeCake();
    }
}