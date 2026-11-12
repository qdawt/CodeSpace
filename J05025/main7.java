package J05025;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class main7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        GiaoVien[] gv = new GiaoVien[n];
        for(int i = 0;i<n;i++){
            String ten = sc.nextLine().trim();
            String mon = sc.nextLine().trim();
            gv[i] = new GiaoVien(ten, mon);
        }
        Arrays.sort(gv);
        for(int i = 0;i<n;i++){
            System.out.println(gv[i]);
        }
    }
}

class GiaoVien implements Comparable<GiaoVien> {
    private String ten;
    private String mon;
    private String magv;
    private static int stt = 1;
    public GiaoVien(String ten, String mon) {
        this.magv = String.format("GV%02d", stt++);
        this.ten = ten;
        this.mon = mon;
    }
    public String ten(){
        String[] a = ten.trim().split("\\s+");
        return a[a.length - 1];
    }
    public String boMon(){
        String[] a = mon.trim().split("\\s+");
        String kq = "";
        for(String x : a){
            kq+= x.charAt(0);
        }
        return kq.toUpperCase();
    }
    @Override 
    public int compareTo(GiaoVien other){
        int c = this.ten().compareTo(other.ten());
        if(c!=0) return c;
        return this.magv.compareTo(other.magv);
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s", magv, ten, boMon());
    }
}
