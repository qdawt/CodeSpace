// package J06001;

// public class HoaDon {
//     private String maHDin;
//     private String maHDout;
//     private int soLuong;
//     private static int stt = 1;
//     private QuanAo qa;
    
//     public HoaDon(String maHDin, int soLuong, QuanAo qa) {
//         this.maHDout = String.format("%s-%03d", maHDin, stt++);
//         this.maHDin = maHDin;
//         this.soLuong = soLuong;
//         this.qa = qa;
//     }
//     public int loaisp(){
//         char c = maHDin.charAt(maHDin.length()-1);
//         if(c == '1') return qa.getGia1();
//         else if(c == '2') return qa.getGia2();
//         else return 0;
//     }
//     public int getGiamgia(){
//         int tien = loaisp()*soLuong;
//         if(soLuong>=150) return (tien)*50/100;
//         else if(soLuong >=100) return (tien)*30/100;
//         else if(soLuong >= 50) return (tien)*15/100;
//         else return 0;
//     }
//     public int getSum(){
//         return loaisp()*soLuong - getGiamgia();
//     }
//     @Override 
//     public String toString(){
//         return String.format("%s %s %d %d", maHDout, qa.getTenloai(),getGiamgia(), getSum());
//     }
// }
