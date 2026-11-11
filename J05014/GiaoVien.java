// package J05014;

// public class GiaoVien implements Comparable<GiaoVien>{
//     private String ten;
//     private String maxettuyen;
//     private double diemtin;
//     private double diemchuyenmon;
//     private String magv;
//     private static int stt = 1;
//     public GiaoVien(String ten, double diemtin, String maxettuyen, double diemchuyenmon) {
//         this.magv = String.format("GV%02d", stt++);
//         this.ten = ten;
//         this.maxettuyen = maxettuyen;
//         this.diemtin = diemtin;
//         this.diemchuyenmon = diemchuyenmon;
//     }
//     public String monhoc(){
//         if(maxettuyen.charAt(0) == 'A') return "TOAN";
//         if(maxettuyen.charAt(0) == 'B') return "LY";
//         else return "HOA";
//     }
//     public double diemuutien(){
//         if(maxettuyen.charAt(1) == '1') return 2.0;
//         if(maxettuyen.charAt(1) == '2') return 1.5;
//         if(maxettuyen.charAt(1) == '3') return 1.0;
//         else return 0.0;
//     }
//     public double sum(){
//         return (diemtin*2) + diemchuyenmon + diemuutien();
//     }
//     public String trungtuyen(){
//         if(sum() < 18) return "LOAI";
//         else return "TRUNG TUYEN";
//     }
//     @Override 
//     public int compareTo(GiaoVien other){
//         return Double.compare(other.sum(), this.sum());
//     }
//     @Override 
//     public String toString(){
//         return String.format("%s %s %s %.1f %s", magv, ten, monhoc(), sum(), trungtuyen());
//     }
// }
