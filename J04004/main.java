package CodeSpace.J04004;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();
        long d = sc.nextLong();

        tong p = new tong(a, b);
        tong q = new tong(c, d);

        tong sum = p.cong(q);

        System.out.println(sum);
    }
}

class tong {
    private long tu;
    private long mau;
    public tong(long tu, long mau) {
        this.tu = tu;
        this.mau = mau;
    }
    public long gcd(long a,long b){
        if(b==0) return a;
        return gcd(b,a%b);
    }
    public tong cong(tong p){
        long tumoi = (this.tu * p.mau) + (p.tu *this.mau);
        long maumoi = this.mau * p.mau;
        long ucln = gcd(tumoi,maumoi);
        tumoi /= ucln;
        maumoi /= ucln;
        return new tong(tumoi, maumoi);
    }
    @Override 
    public String toString(){
        return tu + "/" + mau;
    }
}
