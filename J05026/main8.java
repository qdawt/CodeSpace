package J05026;

import java.util.ArrayList;
import java.util.Scanner;

public class main8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<GiaoVien> gv = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for(int i = 0;i<n;i++){
            String ten = sc.nextLine().trim();
            String mon = sc.nextLine().trim();
            gv.add(new GiaoVien(ten, mon));
        }
        int q = Integer.parseInt(sc.nextLine().trim());
        for(int i = 0;i<q;i++){
            String nganh = sc.nextLine().trim();
            String[] a = nganh.split("\\s+");
            String maMon = "";
            for(String x : a){
                maMon += x.charAt(0);
            }
            System.out.println("DANH SACH GIANG VIEN BO MON " + maMon.toUpperCase() + ":");
            for(GiaoVien x : gv){
                if(x.boMon().toUpperCase().equalsIgnoreCase(maMon)){
                    System.out.println(x);
                }
            }
        }
        sc.close();
    }
}

class GiaoVien {
    private String ten;
    private String mon;
    private String magv;
    private static int stt = 1;
    public GiaoVien(String ten, String mon) {
        this.magv = String.format("GV%02d", stt++);
        this.ten = ten;
        this.mon = mon;
    }
    public String boMon(){
        String[] a = mon.trim().split("\\s+");
        String kq = "";
        for(String x : a){
            kq += x.charAt(0);
        }
        return kq.toUpperCase();
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s", magv, ten, boMon());
    }
}
