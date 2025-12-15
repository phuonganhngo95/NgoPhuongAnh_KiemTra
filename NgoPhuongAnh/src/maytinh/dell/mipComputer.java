package maytinh.dell;

import maytinh.Maytinh;
import maytinh.apple.apple;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class mipComputer {
    private static ArrayList<Maytinh> maytinhs = new ArrayList<>();

    public static void input() {
        System.out.println("Nhập thông tin máy Dell:");
        for (int i = 1; i <= 3; i++) {
            System.out.println(i + ")");
            Dell dell = new Dell();
            dell.inputInfor();
            maytinhs.add(dell);
        }

        System.out.println("\nNhập thông tin máy Apple:");
        for (int i = 1; i <= 3; i++) {
            System.out.println(i + ")");
            apple apple = new apple();
            apple.inputInfor();
            maytinhs.add(apple);
        }
    }

    public static void display() {
        for (int i = 0; i < maytinhs.size(); i++) {
            System.out.println((i+1) + ")");
            maytinhs.get(i).displayInfor();
        }
    }

    public static void sort() {
        System.out.println("\nDANH SÁCH TRƯỚC KHI SẮP XẾP:");
        display();

        maytinhs.sort(new Comparator<Maytinh>() {
            @Override
            public int compare(Maytinh o1, Maytinh o2) {
                int warranty1 = 0, warranty2 = 0;

                if (o1 instanceof Dell) {
                    warranty1 = ((Dell) o1).getWarranty();
                } else if (o2 instanceof apple) {
                    warranty1 = ((apple) o1).getWarranty();
                }

                if (o2 instanceof Dell) {
                    warranty2 = ((Dell) o2).getWarranty();
                } else if (o2 instanceof apple) {
                    warranty2 = ((apple) o2).getWarranty();
                }

                return Integer.compare(warranty1, warranty2);
            }
        });

        System.out.println("\nDANH SÁCH SAU KHI SẮP XẾP:");
        display();
    }

    public static void search() {
        System.out.println("\nDANH SÁCH TÌM KIẾM:");
        boolean found = false;
        for (Maytinh mt : maytinhs) {
            if (mt.getName().equalsIgnoreCase("apple") && mt instanceof apple) {
                mt.displayInfor();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy máy tên apple");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int lc;

        do {
            System.out.println("\n1. Input");
            System.out.println("2. Display");
            System.out.println("3. Sort");
            System.out.println("4. Search");
            System.out.println("5. Exit");

            try {
                System.out.print("Nhập lựa chọn: ");
                lc = Integer.parseInt(sc.nextLine());

                switch (lc) {
                    case 1:
                        input();
                        break;
                    case 2:
                        System.out.println("\nDANH SÁCH MÁY TÍNH:");
                        display();
                        break;
                    case 3:
                        sort();
                        break;
                    case 4:
                        search();
                        break;
                    case 5: System.exit(0);
                    default:
                        System.out.println("Lựa chọn không hợp lệ");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lựa chọn không phù hợp");
                lc = 0;
            }
        } while (lc != 5);
    }
}
