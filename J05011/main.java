package J05011;

import java.text.ParseException;
import java.util.Arrays;
import java.util.Scanner;

public class main {
    static int toMinutes(String s) {
        String[] p = s.trim().split(":");
        return Integer.parseInt(p[0]) * 60 + Integer.parseInt(p[1]);
    }

    public static void main(String[] args) throws ParseException{
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        TinhGio[] tg = new TinhGio[n];
        for(int i = 0;i<n;i++){
            String playercode = sc.nextLine().trim();
            String name = sc.nextLine().trim();
            int giovao = toMinutes(sc.nextLine().trim());
            int giora = toMinutes(sc.nextLine().trim());
            tg[i] = new TinhGio(playercode, name, giovao, giora);
        }
        Arrays.sort(tg);
        for(int i = 0;i<n;i++){
            System.out.println(tg[i]);
        }
    }
}

class TinhGio implements Comparable<TinhGio>{
    private String playercode;
    private String name;
    private int giovao;
    private int giora;
    public TinhGio(String playercode, String name, int giovao, int giora) {
        this.playercode = playercode;
        this.name = name;
        this.giovao = giovao;
        this.giora = giora;
    }
    public int tongtg(){
        return giora - giovao;
    }
    public String giochoi(){
        int t = tongtg();
        return (t/60) + " gio " + (t%60) + " phut";
    }
    @Override 
    public int compareTo(TinhGio other){
        return Integer.compare(other.tongtg(), this.tongtg());
    }

    @Override 
    public String toString(){
        return String.format("%s %s %s", playercode, name, giochoi());
    }
}
