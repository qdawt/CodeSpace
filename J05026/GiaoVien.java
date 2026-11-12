// package J05026;

// public class GiaoVien {
//     private String ten;
//     private String mon;
//     private String magv;
//     private static int stt = 1;
//     public GiaoVien(String ten, String mon) {
//         this.magv = String.format("GV%02d", stt++);
//         this.ten = ten;
//         this.mon = mon;
//     }
//     public String boMon(){
//         String[] a = mon.trim().split("\\s+");
//         String kq = "";
//         for(String x : a){
//             kq += x.charAt(0);
//         }
//         return kq.toUpperCase();
//     }
//     @Override 
//     public String toString(){
//         return String.format("%s %s %s", magv, ten, boMon());
//     }
// }
