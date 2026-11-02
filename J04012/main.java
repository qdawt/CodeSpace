package J04012;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int luong = Integer.parseInt(sc.nextLine());
        int ngaycong = Integer.parseInt(sc.nextLine());
        String place = sc.nextLine();

        NV nv  = new NV(name, luong, ngaycong, place);
        System.out.println(nv);
    }
}

class NV {
    private String name;
    private int salaray;
    private int datework;
    private String place;
    public NV(String name, int salaray, int datework, String place) {
        this.name = name;
        this.salaray = salaray;
        this.datework = datework;
        this.place = place;
    }
    private int getLuongThang(){
        return salaray*datework;
    }
    private int getTienThuong(){
        if ( datework >= 25 ) return getLuongThang()*20/100;
        else if (datework >= 22) return getLuongThang()*10/100;
        else return 0;
    }
    private int getPhuCap(){
        if(place.equals("GD")) return 250000;
        if(place.equals("PGD")) return 200000;
        if(place.equals("TP")) return 180000;
        return 150000;
    }
    private int getTong(){
        return getLuongThang() + getTienThuong() + getPhuCap();
    }

    @Override 
    public String toString(){
        return String.format("NV01 %s %d %d %d %d", name, getLuongThang(), getTienThuong(), getPhuCap(), getTong());
    }
}