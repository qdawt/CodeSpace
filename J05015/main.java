import java.util.Arrays;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine().trim());
        DuaXe[] dx = new DuaXe[n];

        for (int i = 0; i < n; i++) {
            String name = sc.nextLine().trim();
            String place = sc.nextLine().trim();
            String time = sc.nextLine().trim();

            dx[i] = new DuaXe(name, place, time);
        }

        Arrays.sort(dx);

        for (int i = 0; i < n; i++) {
            System.out.println(dx[i]);
        }
    }
}

class DuaXe implements Comparable<DuaXe> {
    private String name;
    private String place;
    private String time;

    public DuaXe(String name, String place, String time) {
        this.name = name;
        this.place = place;
        this.time = time;
    }

    public String taoma() {
        StringBuilder sb = new StringBuilder();

        String[] a = place.split("\\s+");
        for (String x : a) {
            sb.append(x.charAt(0));
        }

        String[] b = name.split("\\s+");
        for (String x : b) {
            sb.append(x.charAt(0));
        }

        return sb.toString().toUpperCase();
    }

    public int thoigian() {
        String[] a = time.split(":");

        int gio = Integer.parseInt(a[0]);
        int phut = Integer.parseInt(a[1]);

        int sum = gio * 60 + phut;
        return sum - 6 * 60;
    }

    public long vantoc() {
        double vantoc = 7200.0 / thoigian();
        return Math.round(vantoc);
    }

    @Override
    public int compareTo(DuaXe other) {
        return Integer.compare(this.thoigian(), other.thoigian());
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %d Km/h",
                taoma(), name, place, vantoc());
    }
}
