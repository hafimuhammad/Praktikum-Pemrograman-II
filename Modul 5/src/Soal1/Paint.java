package Soal1;

public class Paint {
    private double coverge;

    public Paint(double c){
        this.coverge = c;
    }

    public double amount (Shape s){
    System.out.println ("Computing amount for " + s);
    return s.area() / coverge;
    }
}
