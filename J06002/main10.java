package J06002;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class main10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Map<String, QuanAo> dsQA = new LinkedHashMap<>();
        for(int i = 0;i<n;i++){
            String maloai = sc.nextLine().trim();
            String tenloai = sc.nextLine().trim();
            long gia1 = Long.parseLong(sc.nextLine().trim());
            long gia2 = Long.parseLong(sc.nextLine().trim());
            QuanAo qa = new QuanAo(maloai, tenloai, gia1, gia2);
            dsQA.put(maloai, qa);
        }
        int m = Integer.parseInt(sc.nextLine().trim());
        HoaDon[] hd = new HoaDon[m];
        for(int i = 0;i<m;i++){
            String[] line = sc.nextLine().trim().split("\\s+");
            String maHDin = line[0];
            long soluong = Long.parseLong(line[1]);
            QuanAo qa =  dsQA.get(maHDin.substring(0,2));
            hd[i] = new HoaDon(maHDin, soluong, qa);
        }
        Arrays.sort(hd);
        for(int i = 0;i<m;i++){
            System.out.println(hd[i]);
        }
    }
}

class QuanAo {
    private String maloai;
    private String tenloai;
    private long gia1;
    private long gia2;
    public QuanAo(String maloai, String tenloai, long gia1, long gia2) {
        this.maloai = maloai;
        this.tenloai = tenloai;
        this.gia1 = gia1;
        this.gia2 = gia2;
    }
    public String getMaloai() {
        return maloai;
    }
    public String getTenloai() {
        return tenloai;
    }
    public long getGia1() {
        return gia1;
    }
    public long getGia2() {
        return gia2;
    }
    
}

class HoaDon implements Comparable<HoaDon>{
    private String maHDin;
    private String maHDout;
    private long soluong;
    private static int stt = 1;
    private QuanAo qa;
    public HoaDon(String maHDin, long soluong, QuanAo qa) {
        this.maHDout = String.format("%s-%03d", maHDin, stt++);
        this.maHDin = maHDin;
        this.soluong = soluong;
        this.qa = qa;
    }
    public long loaisp(){
        char c = maHDin.charAt(maHDin.length()-1);
        if(c=='1') return qa.getGia1();
        else if(c=='2') return qa.getGia2();
        else return 0;
    }
    public long getTienThuong(){
        long tien = loaisp()*soluong;
        if(soluong >=150) return (tien)*50/100;
        else if(soluong >= 100) return (tien)*30/100;
        else if(soluong >= 50) return (tien)*15/100;
        else return 0;
    }
    public long sum(){
        return (loaisp() * soluong) - getTienThuong();
    }
    @Override 
    public int compareTo(HoaDon other){
        int ss = Long.compare(other.sum(), this.sum());
        return ss;
    }
    @Override 
    public String toString(){
        return String.format("%s %s %d %d", maHDout, qa.getTenloai(), getTienThuong(), sum());
    }
}
