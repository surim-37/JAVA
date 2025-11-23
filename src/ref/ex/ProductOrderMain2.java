package ref.ex;

import java.util.Scanner;

public class ProductOrderMain2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("입력할 주문의 개수를 입력하세요: ");
        int i = scanner.nextInt();
        scanner.nextLine();

        ProductOrder1[] orders = new ProductOrder1[i];
        for(int j = 0; j < orders.length; j++){
            System.out.println((j+1)+"번째 주문 정보를 입력하세요");

            System.out.println("상품명: ");
            String productName = scanner.nextLine();


            System.out.println("가격: ");
            int price = scanner.nextInt();

            System.out.println("수량: ");
            int quantity = scanner.nextInt();
            scanner.nextLine();

            orders[j] = createOrder(productName,price, quantity);

        }

        printOrders(orders);
        int totalAmount = getTotalAmount(orders);
        System.out.println("총 결제 금액: " + totalAmount);
    }

    static ProductOrder1 createOrder(String productName, int price, int quantity) {
        ProductOrder1 order = new ProductOrder1();
        order.productName = productName;
        order.price = price;
        order.quantity = quantity;
        return order;
    }

    static void printOrders(ProductOrder1[] orders) {
        for (ProductOrder1 order : orders) {
            System.out.println(order.productName +" "+ order.price+" "+ order.quantity);
        }
    }

    static int getTotalAmount(ProductOrder1[] orders) {
        int totalAmount = 0;
        for (ProductOrder1 order : orders) {
            totalAmount += order.price * order.quantity;
        }
        return totalAmount;
    }
}

