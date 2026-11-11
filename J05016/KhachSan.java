// package J05016;

// import java.time.LocalDate;
// import java.time.format.DateTimeFormatter;
// import java.time.format.DateTimeFormatterBuilder;
// import java.time.temporal.ChronoUnit;

// public class KhachSan implements Comparable<KhachSan>{
//     private String ten;
//     private String sophong;
//     private String ngaynhanphong;
//     private String ngaytraphong;
//     private long tiendichvu;
//     private String makh;
//     private static int stt = 1;
//     public KhachSan(String ten, String sophong, String ngaynhanphong, String ngaytraphong, long tiendichvu) {
//         this.makh = String.format("KH%02d", stt++);
//         this.ten = ten;
//         this.sophong = sophong;
//         this.ngaynhanphong = ngaynhanphong;
//         this.ngaytraphong = ngaytraphong;
//         this.tiendichvu = tiendichvu;
//     }
//     public long tang(){
//         if(sophong.charAt(0)=='1') return 25;
//         if(sophong.charAt(0) == '2') return 34;
//         if(sophong.charAt(0) == '3') return 50;
//         else return 80;
//     }
//     public long tongngay(){
//         DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//         LocalDate nhan = LocalDate.parse(ngaynhanphong, f);
//         LocalDate tra = LocalDate.parse(ngaytraphong, f);
//         return ChronoUnit.DAYS.between(nhan, tra) + 1;
//     }
//     public long sum(){
//         return tongngay() * tang() + tiendichvu;
//     }
//     @Override 
//     public int compareTo(KhachSan other){
//         return Long.compare(other.sum(), this.sum());
//     }
//     @Override 
//     public String toString(){
//         return String.format("%s %s %s %d %d",makh, ten, sophong, tongngay(), sum());
//     }
// }
