package J06003;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.ArrayList;
public class test1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.next().trim());
        int m = Integer.parseInt(sc.next().trim());
        sc.nextLine();
        HocSinh[] hs = new HocSinh[n];
        Map<Integer, BaiTapNhom> btn = new LinkedHashMap<>();
        for(int i = 0;i<n;i++){
            String masv = sc.nextLine().trim();
            String tensv = sc.nextLine().trim();
            String sdt = sc.nextLine().trim();
            int nhom = Integer.parseInt(sc.nextLine().trim());
            hs[i] = new HocSinh(masv, tensv, sdt, nhom);
        }
        for(int i = 1;i<=m;i++){
            String tenbtl = sc.nextLine().trim();
            btn.put(i, new BaiTapNhom(tenbtl));
        }
        for(int i = 0;i<n;i++){
            int nhom = hs[i].getNhom();
            btn.get(nhom).them(hs[i]);
        }
        int q = Integer.parseInt(sc.nextLine().trim());
        for(int i = 0;i<q;i++){
            int x = Integer.parseInt(sc.nextLine().trim());
            btn.get(x).hienthi(x);
        }
    }
}

class HocSinh {
    private String masv;
    private String tensv;
    private String sdt;
    private int nhom;
    public HocSinh(String masv, String tensv, String sdt, int nhom) {
        this.masv = masv;
        this.tensv = tensv;
        this.sdt = sdt;
        this.nhom = nhom;
    }
    public String getMasv() {
        return masv;
    }
    public String getTensv() {
        return tensv;
    }
    public String getSdt() {
        return sdt;
    }
    public int getNhom() {
        return nhom;
    }
}

class BaiTapNhom {
    private String tenbtl;
    private ArrayList<HocSinh> dsHS;

    public BaiTapNhom(String tenbtl) {
        this.tenbtl = tenbtl;
        this.dsHS = new ArrayList<>();
    }

    public void them(HocSinh hs) {
        dsHS.add(hs);
    }

    public void hienthi(int nhom) {
        System.out.println("DANH SACH NHOM " + nhom + ":");

        for(HocSinh x : dsHS) {
            System.out.println(x.getMasv() + " " + x.getTensv() + " " + x.getSdt());
        }
        System.out.println("Bai tap dang ky: " + tenbtl);
    }
}
