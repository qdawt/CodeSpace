import java.util.Arrays;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        TinhDiem[] td = new TinhDiem[n];
        for(int i = 0;i<n;i++){
            String name = sc.nextLine().trim();
            double diemlythuyet = Double.parseDouble(sc.nextLine().trim());
            double diemthuchanh = Double.parseDouble(sc.nextLine().trim());
            td[i] = new TinhDiem(name, diemlythuyet, diemthuchanh);
        }
        Arrays.sort(td);
        for(int i = 0;i<n;i++){
            System.out.println(td[i]);
        }
    }
}

class TinhDiem implements Comparable<TinhDiem> {
    private String name;
    private double diemlythuyet;
    private double diemthuchanh;
    private String mathisinh;
    private static int stt = 1;
    public TinhDiem(String name, double diemlythuyet, double diemthuchanh) {
        this.mathisinh = String.format("TS%02d", stt++);
        this.name = name;
        this.diemlythuyet = diemlythuyet;
        this.diemthuchanh = diemthuchanh;
    }
    public double diemthucte(){
        double lt = diemlythuyet;
        double th = diemthuchanh;
        if (lt > 10 ){
            lt /= 10;
        } 
        if (th > 10){
            th /= 10;
        }
        return (lt + th)/2;
    }
    public String danhgia(){
        if(diemthucte() < 5) return "TRUOT";
        if(diemthucte()< 8) return "CAN NHAC";
        if(diemthucte() < 9.5) return "DAT";
        else return "XUAT SAC";
    }
    @Override 
    public int compareTo(TinhDiem other){
        return Double.compare(other.diemthucte(), this.diemthucte());
    }
    @Override 
    public String toString(){
        return String.format("%s %s %.2f %s", mathisinh, name, diemthucte(), danhgia());
    }
}