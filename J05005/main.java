package J05005;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Scanner;

public class main {
    public static void main(String[] args) throws ParseException{
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        SinhVien[] sv = new SinhVien[n];
        SimpleDateFormat fm = new SimpleDateFormat("dd/MM/yyyy");
        for(int i = 0;i<n;i++){
            String ten = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String ngaysinh = sc.nextLine().trim();
            Date db = fm.parse(ngaysinh);
            double gpa = Double.parseDouble(sc.nextLine().trim());
            sv[i] = new SinhVien(ten, lop, db, gpa);
        }
        Arrays.sort(sv); // sort truoc khi sout
        for(int i = 0;i<n;i++){
            System.out.println(sv[i]);
        }
    }
}

class SinhVien implements Comparable<SinhVien> { // implements = thuc hien so sanh 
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

    @Override // them 1 override so sanh truoc khi in 
    public int compareTo(SinhVien other){ // tao 1 ham so sanh
        int compareGPA = Double.compare(other.gpa, this.gpa); // so sanh theo gia tri minh muon tim ( o day la so sanh gpa -> double.compare)
        // if(compareGPA == 0){
        //     return this.maSV.compareTo(other.maSV);
        // }
         
        // so sanh tang dan thi this -> other
        // so sanh giam dan thi other -> this
        return compareGPA;
    }

    @Override 
    public String toString(){
        SimpleDateFormat dt = new SimpleDateFormat("dd/MM/yyyy");
        return String.format("%s %s %s %s %.2f", maSV, name(), lop, dt.format(ngaysinh), gpa);
    }
}
