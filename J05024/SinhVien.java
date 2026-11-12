// package J05024;

// public class SinhVien {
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
//     public String nganh(){
//         if(masv.substring(3,7).equals("DCCN")){
//             if(lop.startsWith("E")) return "";
//             return "Cong nghe thong tin";
//         }
//         else if(masv.substring(3,7).equals("DCKT")) return "Ke Toan";
//         else if(masv.substring(3,7).equals("DCAT")){
//             if(lop.startsWith("E")) return "";
//             return "An toan thong tin";
//         }
//         else if(masv.substring(3,7).equals("DCVT")) return "Vien thong";
//         else return "Dien tu";
//     }
//     @Override 
//     public String toString(){
//         return String.format("%s %s %s %s", masv, ten, lop, email);
//     }
// }
