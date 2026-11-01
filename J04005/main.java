package CodeSpace.J04005;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String datebirth = sc.nextLine();
        double diem1 = sc.nextDouble();
        double diem2 = sc.nextDouble();
        double diem3 = sc.nextDouble();
        ThiSinh sv = new ThiSinh(name, datebirth, diem1, diem2, diem3);
        System.out.println(sv);
    }
}

class ThiSinh {
    private String name;
    private String datebirth;
    private double diem1;
    private double diem2;
    private double diem3;
    public ThiSinh(String name, String datebirth, double diem1, double diem2, double diem3) {
        this.name = name;
        this.datebirth = datebirth;
        this.diem1 = diem1;
        this.diem2 = diem2;
        this.diem3 = diem3;
    }

    public double sum(){
        return diem1 + diem2 + diem3;
    }

    @Override
    public String toString(){
        return name + " " + datebirth + " " + sum();
    }
}