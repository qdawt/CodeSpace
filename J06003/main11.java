
package J06003;

import java.util.Scanner;

public class main11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.next().trim());
        int m = Integer.parseInt(sc.next().trim());
        sc.nextLine();
        HocSinh[] hs = new HocSinh[n];
        for(int i = 0; i < n; i++) {
            String masv = sc.nextLine().trim();
            String tensv = sc.nextLine().trim();
            String sdt = sc.nextLine().trim();
            int nhom = Integer.parseInt(sc.nextLine().trim());

            hs[i] = new HocSinh(masv, tensv, sdt, nhom);
        }
        BaiTapNhom[] btn = new BaiTapNhom[m + 1];

        for(int i = 1; i <= m; i++) {
            String tenbtl = sc.nextLine().trim();
            btn[i] = new BaiTapNhom(tenbtl);
        }

        for(int i = 0; i < n; i++) {
            int nhom = hs[i].getNhom();
            btn[nhom].them(hs[i]);
        }

        int q = Integer.parseInt(sc.nextLine().trim());
        for(int i = 0; i < q; i++) {
            int x = Integer.parseInt(sc.nextLine().trim());
            btn[x].hienthi(x);
        }
    }
}
