// package J05011;

// import java.text.SimpleDateFormat;

// public class TinhGio implements Comparable<TinhGio>{
//     private String playercode;
//     private String name;
//     private int giovao;
//     private int giora;
//     public TinhGio(String playercode, String name, int giovao, int giora) {
//         this.playercode = playercode;
//         this.name = name;
//         this.giovao = giovao;
//         this.giora = giora;
//     }
//     public int tongtg(){
//         return giora - giovao;
//     }
//     public String giochoi(){
//         int t = tongtg();
//         return (t/60) + " gio " + (t%60) + " phut";
//     }
//     @Override 
//     public int compareTo(TinhGio other){
//         return Integer.compare(other.tongtg(), this.tongtg());
//     }

//     @Override 
//     public String toString(){
//         return String.format("%s %s %s", playercode, name, giochoi());
//     }
// }
