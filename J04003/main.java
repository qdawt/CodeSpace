package J04003;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long tuso = sc.nextLong();
        long mauso = sc.nextLong();

        pso PhanSo = new pso(tuso, mauso);

        System.out.println(PhanSo);
    }
}

class pso {
    private long tuso;
    private long mauso;
    public pso(long tuso, long mauso) {
        this.tuso = tuso;
        this.mauso = mauso;
        long g = gcd(Math.abs(tuso), Math.abs(mauso));
        this.tuso /= g;
        this.mauso /= g;
        if(this.mauso < 0){
            tuso = -tuso;
            mauso = -mauso;
        }
    }
    public long gcd(long a, long b){
        if(b==0) return a;
        return gcd(b,a%b);
    }
    @Override 
    public String toString(){
        return tuso + "/" + mauso;
    }
}
