package J05003;

import java.util.Scanner;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Main03 {
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        SinhVien[] dsSV = new SinhVien[n];
        SimpleDateFormat fm = new SimpleDateFormat("dd/MM/yyyy");
        for(int i = 0;i<n;i++){
            String ten = sc.nextLine();
            String lop = sc.nextLine();
            String date = sc.nextLine();
            Date db = fm.parse(date);
            double gpa = Double.parseDouble(sc.nextLine());
            dsSV[i] = new SinhVien(ten, lop, db, gpa);
        }
        for(int i = 0;i<n;i++){
            System.out.println(dsSV[i]);
        }
    }
}

class SinhVien {
    private String ten;
    private String lop;
    private Date ngaysinh;
    private double gpa;
    private String maSV;
    private static int stt = 1;
    public SinhVien(String ten, String lop, Date ngaysinh, double gpa) {
        this.maSV = String.format("B20DCCN%03d", stt++);
        this.ten = ten;
        this.lop = lop;
        this.ngaysinh = ngaysinh;
        this.gpa = gpa;
    }
    @Override 
    public String toString(){
        SimpleDateFormat dt = new SimpleDateFormat("dd/MM/yyyy");
        return String.format("%s %s %s %s %.2f", maSV, ten, lop, dt.format(ngaysinh), gpa);
    }
}
