
import java.util.Arrays;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        KhachSan[] ks = new KhachSan[n];
        for(int i = 0 ;i<n;i++){
            String ten = sc.nextLine().trim();
            String sophong = sc.nextLine().trim();
            String ngaynhanphong = sc.nextLine().trim();
            String ngaytraphong = sc.nextLine().trim();
            long tiendichvu = Long.parseLong(sc.nextLine().trim());
            ks[i] = new KhachSan(ten, sophong, ngaynhanphong, ngaytraphong, tiendichvu);
        }
        Arrays.sort(ks);
        for(int i = 0;i<n;i++){
            System.out.println(ks[i]);
        }
    }
}

class KhachSan implements Comparable<KhachSan>{
    private String ten;
    private String sophong;
    private String ngaynhanphong;
    private String ngaytraphong;
    private long tiendichvu;
    private String makh;
    private static int stt = 1;
    public KhachSan(String ten, String sophong, String ngaynhanphong, String ngaytraphong, long tiendichvu) {
        this.makh = String.format("KH%02d", stt++);
        this.ten = ten;
        this.sophong = sophong;
        this.ngaynhanphong = ngaynhanphong;
        this.ngaytraphong = ngaytraphong;
        this.tiendichvu = tiendichvu;
    }
    public long tang(){
        if(sophong.charAt(0)=='1') return 25;
        if(sophong.charAt(0) == '2') return 34;
        if(sophong.charAt(0) == '3') return 50;
        else return 80;
    }
    public long tongngay(){
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate nhan = LocalDate.parse(ngaynhanphong, f);
        LocalDate tra = LocalDate.parse(ngaytraphong, f);
        return ChronoUnit.DAYS.between(nhan, tra) + 1;
    }
    public long sum(){
        return tongngay() * tang() + tiendichvu;
    }
    @Override 
    public int compareTo(KhachSan other){
        return Long.compare(other.sum(), this.sum());
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %d %d",makh, ten, sophong, tongngay(), sum());
    }
}
