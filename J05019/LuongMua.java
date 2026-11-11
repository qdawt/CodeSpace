
package J05019;

public class LuongMua {
    private String ten;
    private String batdau;
    private String ketthuc;
    private double mua;

    public LuongMua(String ten, String batdau, String ketthuc, double mua) {
        this.ten = ten;
        this.batdau = batdau;
        this.ketthuc = ketthuc;
        this.mua = mua;
    }

    public int doiphut(String time) {
        String[] a = time.split(":");
        int gio = Integer.parseInt(a[0]);
        int phut = Integer.parseInt(a[1]);
        return gio * 60 + phut;
    }

    public int thoigian() {
        return doiphut(ketthuc) - doiphut(batdau);
    }

    public double sum() {
        return (mua / thoigian()) * 60;
    }

    public String getTen() {
        return ten;
    }

    public double getMua() {
        return mua;
    }

    public int getThoigian() {
        return thoigian();
    }
}
