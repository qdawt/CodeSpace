package J05003;

import java.text.SimpleDateFormat;
import java.util.Date;

public class SinhVien {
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
