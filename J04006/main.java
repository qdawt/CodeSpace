package CodeSpace.J04006;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;
import java.util.Date;

public class main {
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String Class = sc.nextLine();
        String datebirth = sc.nextLine();
        float gpa = Float.parseFloat(sc.nextLine());

        SimpleDateFormat fm = new SimpleDateFormat("dd/MM/yyyy");
        Date db = fm.parse(datebirth);

        SinhVien sv = new SinhVien(name, Class, db, gpa);
        System.out.println(sv);
    }
}

class SinhVien {
    private String name;
    private String Class;
    private Date datebirth;
    private float gpa;
    public SinhVien(String name, String class1, Date datebirth, float gpa) {
        this.name = name;
        Class = class1;
        this.datebirth = datebirth;
        this.gpa = gpa;
    }
    @Override 
    public String toString(){
        SimpleDateFormat dt = new SimpleDateFormat("dd/MM/yyyy");
        return String.format("B20DCCN001 %s %s %s %.2f", name, Class, dt.format(datebirth), gpa);
    }
}
 