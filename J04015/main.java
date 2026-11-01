package CodeSpace.J04015;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String mangaString = sc.nextLine();
        String name = sc.nextLine();
        int luong = sc.nextInt();
        giaovien gv = new giaovien(mangaString, name, luong);
        System.out.println(gv);
    }
}

class giaovien {
    private String mangachString;
    private String name;
    private int luong;
    
    public giaovien(String mangachString, String name, int luong) {
        this.mangachString = mangachString;
        this.name = name;
        this.luong = luong;
    }

    public int chucvu(){
        if(mangachString.substring(0,2).equals("HT")) return 2000000;
        else if(mangachString.substring(0,2).equals("HP")) return 900000;
        else return 500000;
    }

    public int heso(){
        return Integer.parseInt(mangachString.substring(2,4));
    }

    public int sum(){
        return (luong * heso()) + chucvu();
    }

    @Override 
    public String toString(){
        return String.format("%s %s %s %d %d", mangachString, name, heso(), chucvu(), sum());
    }
}