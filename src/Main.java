import java.util.Scanner;

class Time implements Comparable<Time> {
    private int gio, phut, giay;

    public Time() {
        gio = phut = giay = 0;
    }

    public Time(int gio, int phut, int giay) {
        this.gio = gio;
        this.phut = phut;
        this.giay = giay;
    }

    public int getGio() {
        return gio;
    }

    public int getPhut() {
        return phut;
    }

    public int getGiay() {
        return giay;
    }

    public void setGio(int gio) {
        this.gio = gio;
    }

    public void setPhut(int phut) {
        this.phut = phut;
    }

    public void setGiay(int giay) {
        this.giay = giay;
    }

    public void chuanHoa() {
        phut += giay / 60;
        giay = giay % 60;
        gio += phut / 60;
        phut = phut % 60;
    }

    public void nhap(Scanner scanner) {
        System.out.print("Nhap gio: ");
        gio = scanner.nextInt();
        do {
            System.out.print("Nhap phut (0-59): ");
            phut = scanner.nextInt();
        } while (phut < 0 || phut > 59);
        do {
            System.out.print("Nhap giay (0-59): ");
            giay = scanner.nextInt();
        } while (giay < 0 || giay > 59);
        chuanHoa();
    }

    public void xuat() {
        System.out.printf("%02d:%02d:%02d", gio, phut, giay);
    }

    public void tangMotGiay() {
        giay++;
        chuanHoa();
    }

    @Override
    public int compareTo(Time o) {
        int valueA = gio * 3600 + phut * 60 + giay;
        int valueB = o.gio * 3600 + o.phut * 60 + o.giay;
        if (valueA > valueB) return 1;
        else if (valueA < valueB) return -1;
        else return 0;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Time t1 = new Time();
        Time t2 = new Time();
        System.out.println("Nhap thoi gian 1 (gio phut giay): ");
        t1.nhap(sc);
        System.out.println("Nhap thoi gian 2 (gio phut giay): ");
        t2.nhap(sc);
        System.out.print("Thoi gian lon hon: ");
        if (t1.compareTo(t2) > 0) {
            t1.xuat();
        } else if (t1.compareTo(t2) < 0) {
            t2.xuat();
        } else {
            System.out.print("Hai thoi gian bang nhau");
        }
        System.out.println("\nTang thoi gian thu nhat moi giay:");
        for (int i = 0; i < 10; i++) {
            t1.tangMotGiay();
            t1.xuat();
            System.out.println();
        }
    }
}