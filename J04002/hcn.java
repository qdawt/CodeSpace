// package J04002;

// public class hcn {
//     private double chieudai;
//     private double chieurong;
//     private String color;
//     public hcn(double chieudai, double chieurong, String color) {
//         this.chieudai = chieudai;
//         this.chieurong = chieurong;
//         this.color = color;
//     }
//     public double findArea(){
//         return chieudai * chieurong;
//     }

//     public double findPerimeter(){
//         return (chieudai + chieurong)*2;
//     }

//     public String getColor(){
//         color = color.toLowerCase();
//         StringBuilder sb = new StringBuilder(color);
//         sb.setCharAt(0, Character.toUpperCase(sb.charAt(0)));
//         return sb.toString();
//     }
//     @Override 
//     public String toString(){
//         return String.format("%.0f %.0f %s", findPerimeter(), findArea(), getColor());
//     }
// }
