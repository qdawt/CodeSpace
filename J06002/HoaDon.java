// package J06002;

// public class HoaDon implements Comparable<HoaDon>{
//     private String maHDin;
//     private String maHDout;
//     private long soluong;
//     private static int stt = 1;
//     private QuanAo qa;
//     public HoaDon(String maHDin, long soluong, QuanAo qa) {
//         this.maHDout = String.format("%s-%03d", maHDin, stt++);
//         this.maHDin = maHDin;
//         this.soluong = soluong;
//         this.qa = qa;
//     }
//     public long loaisp(){
//         char c = maHDin.charAt(maHDin.length()-1);
//         if(c=='1') return qa.getGia1();
//         else if(c=='2') return qa.getGia2();
//         else return 0;
//     }
//     public long getTienThuong(){
//         long tien = loaisp()*soluong;
//         if(soluong >=150) return (tien)*50/100;
//         else if(soluong >= 100) return (tien)*30/100;
//         else if(soluong >= 50) return (tien)*15/100;
//         else return 0;
//     }
//     public long sum(){
//         return (loaisp() * soluong) - getTienThuong();
//     }
//     @Override 
//     public int compareTo(HoaDon other){
//         int ss = Long.compare(other.sum(), this.sum());
//         return ss;
//     }
//     @Override 
//     public String toString(){
//         return String.format("%s %s %d %d", maHDout, qa.getTenloai(), getTienThuong(), sum());
//     }
// }
