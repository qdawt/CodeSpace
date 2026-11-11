package J05007;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Date;

public class main {
    public static void main(String[] args) throws ParseException{
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        NhanVien[] nv = new NhanVien[n];
        SimpleDateFormat fm = new SimpleDateFormat("dd/MM/yyyy");
        for(int i = 0;i<n;i++){
            String ten = sc.nextLine().trim();
            String sex = sc.nextLine().trim();
            String ngaysinh = sc.nextLine().trim();
            Date db = fm.parse(ngaysinh);
            String diachi = sc.nextLine().trim();
            String soThue = sc.nextLine().trim();
            String ngayKyHD = sc.nextLine().trim();
            nv[i] = new NhanVien(ten, sex, db, diachi, soThue, ngayKyHD);
        }
        Arrays.sort(nv);
        for(int i = 0;i<n;i++){
            System.out.println(nv[i]);
        }
    }
}

class NhanVien implements Comparable<NhanVien> {
    private String ten;
    private String sex;
    private Date ngaysinh;
    private String diachi;
    private String soThue;
    private String ngayKyHD;
    private String maNV;
    private static int stt = 1;
    public NhanVien( String ten, String sex, Date ngaysinh, String diachi, String soThue, String ngayKyHD) {
        this.maNV = String.format("%05d", stt++);
        this.ten = ten;
        this.sex = sex;
        this.ngaysinh = ngaysinh;
        this.diachi = diachi;
        this.soThue = soThue;
        this.ngayKyHD = ngayKyHD;
    }
    @Override 
    public int compareTo(NhanVien other){
        return this.ngaysinh.compareTo(other.ngaysinh);
    }

    @Override 
    public String toString(){
        SimpleDateFormat db = new SimpleDateFormat("dd/MM/yyyy");
        return String.format("%s %s %s %s %s %s %s", maNV, ten, sex, db.format(ngaysinh), diachi, soThue, ngayKyHD);
    }
}