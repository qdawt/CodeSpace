// package J05020;

// public class SinhVien implements Comparable<SinhVien> {
//     private String masv;
//     private String ten;
//     private String lop;
//     private String email;
//     public SinhVien(String masv, String ten, String lop, String email) {
//         this.masv = masv;
//         this.ten = ten;
//         this.lop = lop;
//         this.email = email;
//     }
//     @Override 
//     public int compareTo(SinhVien other){
//         int cmp = this.lop.compareTo(other.lop);
//         if( cmp != 0 ){
//             return cmp;
//         }
//         return this.masv.compareTo(other.masv);
//     }
//     @Override 
//     public String toString(){
//         return String.format("%s %s %s %s", masv, ten, lop, email);
//     }
// }
