package J05007;

import java.text.SimpleDateFormat;
import java.util.Date;

public class NhanVien implements Comparable<NhanVien> {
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
