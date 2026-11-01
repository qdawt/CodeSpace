// package CodeSpace.J04004;

// public class tong {
//     private long tu;
//     private long mau;
//     public tong(long tu, long mau) {
//         this.tu = tu;
//         this.mau = mau;
//     }
//     public long gcd(long a,long b){
//         if(b==0) return a;
//         return gcd(b,a%b);
//     }
//     public tong cong(tong p){
//         long tumoi = (this.tu * p.mau) + (p.tu *this.mau);
//         long maumoi = this.mau * p.mau;
//         long ucln = gcd(tumoi,maumoi);
//         tumoi /= ucln;
//         maumoi /= ucln;
//         return new tong(tumoi, maumoi);
//     }
//     @Override 
//     public String toString(){
//         return tu + "/" + mau;
//     }
// }
