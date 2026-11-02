package J05005;

import java.text.SimpleDateFormat;
import java.util.Date;

public class SinhVien implements Comparable<SinhVien> {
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
    public String name(){
        ten = ten.toLowerCase();
        String[] line = ten.split("\\s+");
        StringBuilder res = new StringBuilder();
        for(String word : line){
            StringBuilder sb = new StringBuilder(word);
            sb.setCharAt(0, Character.toUpperCase(sb.charAt(0)));
            res.append(sb).append(" ");
        }
        return res.toString().trim();
    }

    @Override 
    public int compareTo(SinhVien other){
        int compareGPA = Double.compare(other.gpa, this.gpa);
        // if(compareGPA == 0){
        //     return this.maSV.compareTo(other.maSV);
        // }
        return compareGPA;
    }

    @Override 
    public String toString(){
        SimpleDateFormat dt = new SimpleDateFormat("dd/MM/yyyy");
        return String.format("%s %s %s %s %.2f", maSV, name(), lop, dt.format(ngaysinh), gpa);
    }
}
