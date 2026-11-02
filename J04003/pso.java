// package J04003;

// public class pso {
//     private int tuso;
//     private int mauso;
//     public pso(int tuso, int mauso) {
//         this.tuso = tuso;
//         this.mauso = mauso;
//         int g = gcd(Math.abs(tuso), Math.abs(mauso));
//         this.tuso /= g;
//         this.mauso /= g;
//         if(this.mauso < 0){
//             tuso = -tuso;
//             mauso = -mauso;
//         }
//     }
//     public int gcd(int a, int b){
//         if(b==0) return a;
//         return gcd(b,a%b);
//     }
//     public String phanso(){
//         return tuso + "/" + mauso;
//     }
// }
