package J05012;

public class TinhTien implements Comparable<TinhTien> {
    private String mahang;
    private String tensp;
    private long soluong;
    private long dongia;
    private long chietkhau;
    public TinhTien(String mahang, String tensp, long soluong, long dongia, long chietkhau) {
        this.mahang = mahang;
        this.tensp = tensp;
        this.soluong = soluong;
        this.dongia = dongia;
        this.chietkhau = chietkhau;
    }
    public long sum(){
        return (dongia*soluong) - chietkhau;
    }
    @Override 
    public int compareTo(TinhTien other){
        return Long.compare(other.sum(), this.sum());
    }
    @Override 
    public String toString(){
        return String.format("%s %s %d %d %d %d", mahang, tensp, soluong, dongia, chietkhau, sum());
    }
}
