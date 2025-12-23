import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {


    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static final ArrayList<Trackable> tracking = new ArrayList<>();
    private static final ParcelBox<StandardParcel> standartBox = new ParcelBox<>(300);
    private static final ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(300);
    private static final ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(300);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    tracking();
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }


    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 - Указать местоположение для всех доступных посылок");
        System.out.println("0 — Завершить");
    }

    private static void tracking() {
        System.out.println("Укажите местоположение");
        String outReport = scanner.next();
        for (Trackable track : tracking) {
            track.reportStatus(outReport);
        }
    }

    // реализуйте методы ниже

    private static void addParcel() {
        String type;
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        System.out.println("Какой тип посылки? 1 - Стандартный. 2 - Хрупкий. 3 - Скоропортящийся");
        int packageType = scanner.nextInt();
        scanner.nextLine();
        if (0 > packageType || packageType > 3) {
            System.out.println("Такого типа к сожалению ещё нет");
            return;
        }
        System.out.println("Укажите пожалуйста описание");
        String specifiedDescription = scanner.next();
        System.out.println("Укажите пожалуйса вес");
        int specifiedWeight = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Куда отправляем?");
        String specifiedAddress = scanner.next();
        System.out.println("Укажите день отправки, от 1 до 31");
        int specidiedDay = scanner.nextInt();
        if (0 > specidiedDay || specidiedDay > 31) {
            System.out.println("В месяце может быть от 1 до 31 дней");
            return;
        }
        scanner.nextLine();
        if (packageType == 1) {
            StandardParcel standardParcel = new StandardParcel(specifiedDescription, specifiedWeight,
                    specifiedAddress, specidiedDay);
            standartBox.addParcel(standardParcel);
            allParcels.add(standardParcel);
        } else if (packageType == 2) {
            FragileParcel fragileParcel = new FragileParcel(specifiedDescription, specifiedWeight,
                    specifiedAddress, specidiedDay);
            tracking.add(fragileParcel);
            fragileBox.addParcel(fragileParcel);
            allParcels.add(fragileParcel);
        } else if (packageType == 3) {
            System.out.println("Укажите срок годности");
            int expirationDate = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Укажите текущий день, от 1 до 31");
            int currentDay = scanner.nextInt();
            if (0 > currentDay || currentDay > 31) {
                System.out.println("В месяце может быть от 1 до 31 дней");
                return;
            }
            scanner.nextLine();
            PerishableParcel perishableParcel = new PerishableParcel(specifiedDescription, specifiedWeight,
                    specifiedAddress, specidiedDay, expirationDate, currentDay);
            if (!perishableParcel.isExpired(currentDay)) {
                perishableBox.addParcel(perishableParcel);
                allParcels.add(perishableParcel);
            } else {
                System.out.println("Посылка не может быть отправлена, срок годности подходит к концу");
            }
        }
    }

    private static void sendParcels() {
        // Пройти по allParcels, вызвать packageItem() и deliver()
        for (Parcel all : allParcels) {
            all.packageItem(all.description);
            all.deliver(all.description, all.deliveryAddress);
        }
    }

    private static void calculateCosts() {
        // Посчитать общую стоимость всех доставок и вывести на экран
        for (Parcel all : allParcels) {
            System.out.println("Стоимтось вашей доставки составит:" + all.calculateDeliveryCost(all.weight));
        }
    }

}


/*
 private static void addParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        System.out.println("Какой тип посылки? 1 - Стандартный. 2 - Хрупкий. 3 Скоропортящийся");
        int packageType = scanner.nextInt();
        System.out.println("Укажите пожалуйста описание");
        String specifiedDescription = scanner.nextLine();
        System.out.println("Укажите пожалуйса вес");
        int specifiedWeight = scanner.nextInt();
        System.out.println("Куда отправляем?");
        String specifiedAddress = scanner.nextLine();
        System.out.println("Укажите день отправки");
        int specidiedDay = scanner.nextInt();
        if (packageType == 1) {
            StandardParcel standardParcel = new StandardParcel(specifiedDescription, specifiedWeight,
                    specifiedAddress, specidiedDay);
            allParcels.add(standardParcel);
        } else if (packageType == 2) {
            FragileParcel fragileParcel = new FragileParcel(specifiedDescription, specifiedWeight,
                    specifiedAddress, specidiedDay);
            allParcels.add(fragileParcel);
        } else if (packageType == 3) {
            System.out.println("Укажите срок годности");
            int expirationDate = scanner.nextInt();
            PerishableParcel perishableParcel = new PerishableParcel(specifiedDescription, specifiedWeight,
                    specifiedAddress, specidiedDay, expirationDate);
            tracking.add(perishableParcel);
            allParcels.add(perishableParcel);
        }
    }
 */