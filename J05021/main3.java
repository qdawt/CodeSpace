
package J05021;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class main3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SinhVien> sv = new ArrayList<>();

        while (sc.hasNextLine()) {
            String masv = sc.nextLine().trim();

            if (masv.isEmpty()) continue;

            String name = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();

            sv.add(new SinhVien(masv, name, lop, email));
        }

        Collections.sort(sv);

        for (SinhVien x : sv) {
            System.out.println(x);
        }

        sc.close();
    }
}

class SinhVien implements Comparable<SinhVien>{
    private String masv;
    private String name;
    private String lop;
    private String email;
    public SinhVien(String masv, String name, String lop, String email) {
        this.masv = masv;
        this.name = name;
        this.lop = lop;
        this.email = email;
    }
    @Override 
    public int compareTo(SinhVien other){
        return this.masv.compareTo(other.masv);
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %s", masv,name, lop, email);
    }
}
