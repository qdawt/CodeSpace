package J05010;

public class MatHang implements Comparable<MatHang>{
    private String ten;
    private String nhom;
    private double giamua;
    private double giaban;
    private String mahang;
    private static int stt = 1;
    public MatHang(String ten, String nhom,double giamua, double giaban) {
        this.mahang = String.format("%d", stt++);
        this.ten = ten;
        this.nhom = nhom;
        this.giamua = giamua;
        this.giaban = giaban;
    }
    public double loinhuan(){
        return giaban - giamua;
    }
    @Override 
    public int compareTo(MatHang other){
        int compareloinhuan = Double.compare(other.loinhuan(), this.loinhuan());
        return compareloinhuan;
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %.2f", mahang, ten, nhom, loinhuan());
    }
}
