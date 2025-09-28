//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.time.LocalDate;
public class Main {

    public static void checkLeapYear(int year){
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год не является високосным");
        }
    }

    public static void suggestAppVersion (int clientOS, int clientDeviceYear) {
        int currentYear = LocalDate.now().getYear();
        if (clientOS == 0 && clientDeviceYear < currentYear) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS == 0 && clientDeviceYear >= currentYear) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear < currentYear) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
    }
        public static int calculateDeliveryDays(int deliveryDistance) {
            if (deliveryDistance > 100){
                return -1;
            }

            int days = 1;
            if (deliveryDistance > 20) {
                days ++;
            }

            if (deliveryDistance > 60){
                days++;
            }

            return days;


    }




    public static void main(String[] args) {

        checkLeapYear(2021);
        checkLeapYear(2024);

        System.out.println();

        suggestAppVersion(0, 2015);
        suggestAppVersion(1, 2025);

        System.out.println();

        int distance = 21;
        int deliveryDays = calculateDeliveryDays(distance);

        if (deliveryDays == -1){
            System.out.println("Доставка в район свыше 100 км не осуществляется");
        } else {
            System.out.println("Потребуется дней: " + deliveryDays);
        }
    }
}