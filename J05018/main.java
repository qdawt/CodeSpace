import java.util.Arrays;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        HocSinh[] hs = new HocSinh[n];
        for(int i = 0;i<n;i++){
            String name = sc.nextLine().trim();
            double toan = sc.nextDouble();
            double tv = sc.nextDouble();
            double nn = sc.nextDouble();
            double vly = sc.nextDouble();
            double hh = sc.nextDouble();
            double sh = sc.nextDouble();
            double ls = sc.nextDouble();
            double dly = sc.nextDouble();
            double gdcd = sc.nextDouble();
            double cn = Double.parseDouble(sc.nextLine().trim());
            hs[i] = new HocSinh(name, toan, tv, nn, vly, hh, sh, ls, dly, gdcd, cn);
        }
        Arrays.sort(hs);
        for(int i = 0;i<n;i++){
            System.out.println(hs[i]);
        }
    }
}

class HocSinh implements Comparable<HocSinh>{
    private String name;
    private double toan;
    private double tv;
    private double nn;
    private double vly;
    private double hh;
    private double sh;
    private double ls;
    private double dly;
    private double gdcd;
    private double cn;
    private String mahs;
    private static int stt = 1;
    public HocSinh(String name, double toan, double tv, double nn, double vly, double hh, double sh, double ls,
            double dly, double gdcd, double cn) {
        this.mahs = String.format("HS%02d", stt++);
        this.name = name;
        this.toan = toan;
        this.tv = tv;
        this.nn = nn;
        this.vly = vly;
        this.hh = hh;
        this.sh = sh;
        this.ls = ls;
        this.dly = dly;
        this.gdcd = gdcd;
        this.cn = cn;
    }
    public double sum(){
        double tb =  ((toan *2) + (tv *2) + nn + vly + hh + sh + ls + dly + gdcd + cn)/12;
        return Math.round(tb*10.0)/10.0;
    }
    public String rank(){
        if (sum() >= 9) return "XUAT SAC";
        if (sum() >= 8) return "GIOI";
        if (sum() >= 7) return "KHA";
        if (sum() >= 5) return "TB";
        return "YEU";
    }
    @Override 
    public int compareTo(HocSinh other){
        return Double.compare(other.sum(), this.sum());
    }
    @Override 
    public String toString(){
        return String.format("%s %s %.1f %s", mahs, name, sum(), rank());
    }
}
