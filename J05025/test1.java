package J05025;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class test1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<GiaoVien> gv = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for(int i = 0;i<n;i++){
            String ten = sc.nextLine().trim();
            String mon = sc.nextLine().trim();
            gv.add(new GiaoVien(ten, mon));
        }
        Collections.sort(gv);
        for(GiaoVien x : gv){
            System.out.println(x);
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
