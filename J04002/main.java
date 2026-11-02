package J04002;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] line = sc.nextLine().split("\\s+");
        int chieudai = Integer.parseInt(line[0]);
        int chieurong = Integer.parseInt(line[1]);
        String color = line[2];
        hcn Hcn = new hcn(chieudai, chieurong, color);
        if(chieudai > 0 && chieurong > 0 ){
            System.out.println(Hcn);
        }
        else{
            System.out.println("INVALID");
        }
    }
}

class hcn {
    private int chieudai;
    private int chieurong;
    private String color;
    public hcn(int chieudai, int chieurong, String color) {
        this.chieudai = chieudai;
        this.chieurong = chieurong;
        this.color = color;
    }
    public int findArea(){
        return chieudai * chieurong;
    }

    public int findPerimeter(){
        return (chieudai + chieurong)*2;
    }

    public String getColor(){
        color = color.toLowerCase();
        StringBuilder sb = new StringBuilder(color);
        sb.setCharAt(0, Character.toUpperCase(sb.charAt(0)));
        return sb.toString();
    }
    @Override 
    public String toString(){
        return String.format("%d %d %s", findPerimeter(), findArea(), getColor());
    }
    
}