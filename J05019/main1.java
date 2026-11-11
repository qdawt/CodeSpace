
package J05019;

import java.util.Scanner;

public class main1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine().trim());
        LuongMua[] Lgmua = new LuongMua[n];

        String[] tenTram = new String[10];
        double[] tongMua = new double[10];
        int[] tongPhut = new int[10];

        int soTram = 0;

        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine().trim();
            String batdau = sc.nextLine().trim();
            String ketthuc = sc.nextLine().trim();
            double mua = Double.parseDouble(sc.nextLine().trim());

            Lgmua[i] = new LuongMua(ten, batdau, ketthuc, mua);

            int vitri = -1;

            for (int j = 0; j < soTram; j++) {
                if (tenTram[j].equals(ten)) {
                    vitri = j;
                    break;
                }
            }

            if (vitri == -1) {
                vitri = soTram;
                tenTram[soTram] = ten;
                soTram++;
            }

            tongMua[vitri] += Lgmua[i].getMua();
            tongPhut[vitri] += Lgmua[i].getThoigian();
        }

        for (int i = 0; i < soTram; i++) {
            double tb = tongMua[i] / tongPhut[i] * 60;

            System.out.printf("T%02d %s %.2f%n",
                    i + 1, tenTram[i], tb);
        }
    }
}
