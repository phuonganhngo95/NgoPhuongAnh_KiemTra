package maytinh.apple;

import maytinh.Maytinh;

import java.util.Scanner;

public class apple extends Maytinh {
    private int warranty;

    public apple() {
    }

    public apple(String code, String name, double price, int warranty) {
        super(code, name, price);
        this.warranty = warranty;
    }

    public int getWarranty() {
        return warranty;
    }

    public void setWarranty(int warranty) {
        this.warranty = warranty;
    }

    @Override
    public void inputInfor() {
        Scanner sc = new Scanner(System.in);
        super.inputInfor();
        try {
            System.out.print("Nhập warranty: ");
            warranty = sc.nextInt();
            if (warranty <= 0) {
                throw new Exception("Warranty phải lớn hơn 0");
            }
        } catch (Exception e) {
            System.out.println("Lỗi " + e.getMessage());
        }
    }

    @Override
    public void displayInfor() {
        super.displayInfor();
        System.out.println("Warranty: " + warranty);
    }
}
