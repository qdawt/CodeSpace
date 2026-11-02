package J04007;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String sex = sc.nextLine();
        String datebirth = sc.nextLine();
        String place = sc.nextLine();
        String phone = sc.nextLine();
        String hd = sc.nextLine();
        HopDong beo = new HopDong(name, sex, datebirth, place, phone, hd);
        System.out.println(beo);
    }
}

class HopDong {
    private String  name;
    private String sex;
    private String datebirth;
    private String place;
    private String phone;
    private String hd;
    public HopDong(String name, String sex, String datebirth, String place, String phone, String hd) {
        this.name = name;
        this.sex = sex;
        this.datebirth = datebirth;
        this.place = place;
        this.phone = phone;
        this.hd = hd;
    }
    @Override
    public String toString(){
        return String.format("00001 %s %s %s %s %s %s", name, sex, datebirth, place, phone, hd);
    }
}