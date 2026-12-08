package ug.scoops;

public class ServingMain {
    public static void main(String[] args) {
        Serving cone = new Cone();
        Serving tub = new Tub();

        System.out.println(cone.name() + " costs " + cone.price());
        System.out.println(tub.name() + " costs " + tub.price());
    }
}