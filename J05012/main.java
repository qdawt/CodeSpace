package J05012;

import java.text.ParseException;
import java.util.Arrays;
import java.util.Scanner;

public class main {
    public static void main(String[] args) throws ParseException{
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        TinhTien[] tt = new TinhTien[n];
        for(int i = 0;i<n;i++){
            String mahang = sc.nextLine().trim();
            String tensp = sc.nextLine().trim();
            long soluong = Long.parseLong(sc.nextLine().trim());
            long dongia = Long.parseLong(sc.nextLine().trim());
            long chietkhau = Long.parseLong(sc.nextLine().trim());
            tt[i] = new TinhTien(mahang, tensp, soluong, dongia, chietkhau);
        }
        Arrays.sort(tt);
        for(int i = 0;i<n;i++){
            System.out.println(tt[i]);
        }
    }
}

class TinhTien implements Comparable<TinhTien> {
    private String mahang;
    private String tensp;
    private long soluong;
    private long dongia;
    private long chietkhau;
    public TinhTien(String mahang, String tensp, long soluong, long dongia, long chietkhau) {
        this.mahang = mahang;
        this.tensp = tensp;
        this.soluong = soluong;
        this.dongia = dongia;
        this.chietkhau = chietkhau;
    }
    public long sum(){
        return (dongia*soluong) - chietkhau;
    }
    @Override 
    public int compareTo(TinhTien other){
        return Long.compare(other.sum(), this.sum());
    }
    @Override 
    public String toString(){
        return String.format("%s %s %d %d %d %d", mahang, tensp, soluong, dongia, chietkhau, sum());
    }
}
