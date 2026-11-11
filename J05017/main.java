
import java.util.Arrays;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        HoaDon[] hd = new HoaDon[n];
        for(int i = 0;i<n;i++){
            String name = sc.nextLine().trim();
            long cu = Long.parseLong(sc.nextLine().trim());
            long moi = Long.parseLong(sc.nextLine().trim());
            hd[i] = new HoaDon(name, cu, moi);
        }
        Arrays.sort(hd);
        for(int i = 0;i<n;i++){
            System.out.println(hd[i])   ;
        }
    }
}

class HoaDon implements Comparable<HoaDon> {
    private String name;
    private long cu;
    private long moi;
    private String makh;
    private static int stt = 1;
    public HoaDon(String name, long cu, long moi) {
        this.makh = String.format("KH%02d", stt++);
        this.name = name;
        this.cu = cu;
        this.moi = moi;
    }
    public long tong() {
        long sonuoc = moi - cu;

        if (sonuoc <= 50) {
            return Math.round(sonuoc * 100 * 1.02);
        } 
        else if (sonuoc <= 100) {
            return Math.round((50 * 100 + (sonuoc - 50) * 150) * 1.03);
        } 
        else {
            return Math.round((50 * 100 + 50 * 150 + (sonuoc - 100) * 200) * 1.05);
        }
    }
    @Override 
    public int compareTo(HoaDon other){
        return Long.compare(other.tong(), this.tong());
    }
    @Override 
    public String toString(){
        return String.format("%s %s %d", makh, name, tong());
    }
}
