// package J05017;

// public class HoaDon implements Comparable<HoaDon> {
//     private String name;
//     private long cu;
//     private long moi;
//     private String makh;
//     private static int stt = 1;
//     public HoaDon(String name, long cu, long moi) {
//         this.makh = String.format("KH%02d", stt++);
//         this.name = name;
//         this.cu = cu;
//         this.moi = moi;
//     }
//     public long tong() {
//         long sonuoc = moi - cu;

//         if (sonuoc <= 50) {
//             return (long)(sonuoc * 100 * 1.02);
//         } 
//         else if (sonuoc <= 100) {
//             return (long)((50 * 100 + (sonuoc - 50) * 150) * 1.03);
//         } 
//         else {
//             return (long)((50 * 100 + 50 * 150 + (sonuoc - 100) * 200) * 1.05);
//         }
//     }
//     @Override 
//     public int compareTo(HoaDon other){
//         return Long.compare(other.tong(), this.tong());
//     }
//     @Override 
//     public String toString(){
//         return String.format("%s %s %d", makh, name, tong());
//     }
// }
