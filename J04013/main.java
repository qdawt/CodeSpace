package CodeSpace.J04013;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String masv = sc.nextLine();
        String name = sc.nextLine();
        double diemtoan = sc.nextDouble();
        double diemly = sc.nextDouble();
        double diemhoa = sc.nextDouble();
        Point p = new Point(masv, name, diemtoan, diemly, diemhoa);
        System.out.println(p);
    }
}

class Point {
    private String masv;
    private String name;
    private double diemtoan;
    private double diemly;
    private double diemhoa;
    public Point(String masv, String name, double diemtoan, double diemly, double diemhoa) {
        this.masv = masv;
        this.name = name;
        this.diemtoan = diemtoan;
        this.diemly = diemly;
        this.diemhoa = diemhoa;
    }
    public double sum(){
        return (diemtoan * 2) + diemly + diemhoa;
    }

    public double diemkhuvuc(){
        if (masv.substring(0,3).equals("KV1")){
            return 0.5;
        }
        else if (masv.substring(0,3).equals("KV2")){
            return 1.0;
        }
        else return 2.5;
    }
    
    private String format(double a){
        if(a == (int)a){
            return String.valueOf((int)a);
        }
        else return String.format("%.1f", (double)a);
    }

    @Override 
    public String toString(){
        if (diemkhuvuc() + sum() <24) return String.format("%s %s %s %s TRUOT", masv, name, format(diemkhuvuc()), format(sum()));
        else return String.format("%s %s %s %s TRUNG TUYEN", masv, name, format(diemkhuvuc()), format(sum()));
    }
}