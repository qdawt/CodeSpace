// package J05013;

// public class TinhDiem implements Comparable<TinhDiem> {
//     private String name;
//     private double diemlythuyet;
//     private double diemthuchanh;
//     private String mathisinh;
//     private static int stt = 1;
//     public TinhDiem(String name, double diemlythuyet, double diemthuchanh) {
//         this.mathisinh = String.format("TS%02d", stt++);
//         this.name = name;
//         this.diemlythuyet = diemlythuyet;
//         this.diemthuchanh = diemthuchanh;
//     }
//     public double diemthucte(){
//         double lt = diemlythuyet;
//         double th = diemthuchanh;
//         if (lt > 10 ){
//             lt /= 10;
//         } 
//         if (th > 10){
//             th /= 10;
//         }
//         return (lt + th)/2;
//     }
//     public String danhgia(){
//         if(diemthucte() < 5) return "TRUOT";
//         if(diemthucte()< 8) return "CAN NHAC";
//         if(diemthucte() < 9.5) return "DAT";
//         else return "XUAT SAC";
//     }
//     @Override 
//     public int compareTo(TinhDiem other){
//         return Double.compare(other.diemthucte(), this.diemthucte());
//     }
//     @Override 
//     public String toString(){
//         return String.format("%s %s %.2f %s", mathisinh, name, diemthucte(), danhgia());
//     }
// }
