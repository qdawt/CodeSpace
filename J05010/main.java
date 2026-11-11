package J05010;

import java.text.ParseException;
import java.util.Arrays;
import java.util.Scanner;

public class main {
    public static void main(String[] args) throws ParseException{
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        MatHang[] mh = new MatHang[n];
        for(int i = 0;i<n;i++){
            String ten = sc.nextLine().trim();
            String nhom = sc.nextLine().trim();
            double giamua = Double.parseDouble(sc.nextLine().trim());
            double giaban = Double.parseDouble(sc.nextLine().trim());
            mh[i] = new MatHang(ten, nhom, giamua, giaban);
        }
        Arrays.sort(mh);
        for(int i = 0;i<n;i++){
            System.out.println(mh[i]);
        }
    }
}

class MatHang implements Comparable<MatHang>{
    private String ten;
    private String nhom;
    private double giamua;
    private double giaban;
    private String mahang;
    private static int stt = 1;
    public MatHang(String ten, String nhom,double giamua, double giaban) {
        this.mahang = String.format("%d", stt++);
        this.ten = ten;
        this.nhom = nhom;
        this.giamua = giamua;
        this.giaban = giaban;
    }
    public double loinhuan(){
        return giaban - giamua;
    }
    @Override 
    public int compareTo(MatHang other){
        int compareloinhuan = Double.compare(other.loinhuan(), this.loinhuan());
        return compareloinhuan;
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %.2f", mahang, ten, nhom, loinhuan());
    }
}