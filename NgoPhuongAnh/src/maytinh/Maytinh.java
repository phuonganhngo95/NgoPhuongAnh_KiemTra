package maytinh;

import java.util.Scanner;

public class Maytinh implements IMaytinh {
    protected String code;
    protected String name;
    protected double price;

    public Maytinh() {
    }

    public Maytinh(String code, String name, double price) {
        this.code = code;
        this.name = name;
        this.price = price;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public void inputInfor() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Nhập code: ");
            code = sc.nextLine();
            System.out.print("Nhập name: ");
            name = sc.nextLine();
            System.out.print("Nhập price: ");
            price = sc.nextDouble();
        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    @Override
    public void displayInfor() {
        System.out.println("Code: " + code);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
    }

    @Override
    public void changeInfor() {
        inputInfor();
    }
}
