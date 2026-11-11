// package J05015;

// public class DuaXe implements Comparable<DuaXe>{
//     private String name;
//     private String place;
//     private String time;
//     private String ma;
//     public DuaXe(String name, String place, String time) {
//         this.name = name;
//         this.place = place;
//         this.time = time;
//     }
//     public String taoma(){
//         StringBuilder sb = new StringBuilder();
//         String[] a = place.split("\\s+");
//         for(String x : a){
//             sb.append(x.charAt(0));
//         }
//         String[] b = name.split("\\s+");
//         for(String x : b){
//             sb.append(x.charAt(0));
//         }
//         return sb.toString().toUpperCase();
//     }
//     public long vantoc(){
//         StringBuilder sb = new StringBuilder();
//         String[] a = time.split(":");
//         int gio = Integer.parseInt(a[0]);
//         int phut = Integer.parseInt(a[1]);
//         int sum = gio*60 + phut;
//         int tongtg = sum - 6*60;
//         double vantoc = 120.0/(tongtg/60.0);
//         return Math.round(vantoc);
//     }
//     @Override 
//     public int compareTo(DuaXe other){
//         return Long.compare(other.vantoc(), this.vantoc());
//     }
//     @Override 
//     public String toString(){
//         return String.format("%s %s %s %d Km/h", taoma(), name, place, vantoc());
//     }
// }
