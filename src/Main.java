import model.*;   // Импорт всех классов из папки model
import services.*; // Импорт ParcelBox

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    // Список для объектов, поддерживающих трекинг
    private static List<Trackable> trackableItems = new ArrayList<>();

    // Создаем три коробки для разных типов
    private static ParcelBox<StandardParcel> standardBox = new ParcelBox<>(100);
    private static ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(50);
    private static ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(30);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = readPositiveInt();

            switch (choice) {
                case 1: addParcel(); break;
                case 2: sendParcels(); break;
                case 3: calculateCosts(); break;
                case 4: trackParcels(); break;
                case 5: showBoxContent(); break;
                case 100: running = false; break;
                default:
                    System.out.println("Неверный выбор. Попробуйте еще раз.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\nВыберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Обновить статус трекинга");
        System.out.println("5 — Показать содержимое коробки");
        System.out.println("100 — Завершить");
    }

    private static void addParcel() {
        System.out.println("Выберите тип: 1-Стандартная, 2-Хрупкая, 3-Скоропортящаяся");
        int type = readPositiveInt();
        if(type > 3){
            System.out.println("Неверный тип посылки.");
            return;
        }
        System.out.print("Описание: ");
        String desc = scanner.nextLine();

        System.out.print("Вес: ");
        int weight = readPositiveInt();

        System.out.print("Адрес: ");
        String address = scanner.nextLine();

        System.out.print("День отправки: ");
        int day = readPositiveInt();

        Parcel parcel = null;
        if (type == 1) {
            parcel = new StandardParcel(desc, weight, address, day);
            standardBox.addParcel((StandardParcel) parcel);
        } else if (type == 2) {
            parcel = new FragileParcel(desc, weight, address, day);
            trackableItems.add((FragileParcel) parcel);
            fragileBox.addParcel((FragileParcel)parcel);
        } else if (type == 3) {
            System.out.print("Срок хранения (дней): ");
            int ttl = readPositiveInt(); // Защита здесь
            parcel = new PerishableParcel(desc, weight, address, day, ttl);
            perishableBox.addParcel((PerishableParcel)parcel);
        }

        if (parcel != null) {
            allParcels.add(parcel);
            System.out.println("Посылка добавлена!");
        }
    }

    private static void sendParcels() {
        for (Parcel p : allParcels) {
            p.packageItem();
            p.deliver();
        }
    }

    private static void calculateCosts() {
        int total = 0;
        for (Parcel p : allParcels) {
            total += p.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость доставки: " + total);
    }

    private static void trackParcels() {
        if (trackableItems.isEmpty()) {
            System.out.println("Нет посылок с поддержкой трекинга.");
            return;
        }
        System.out.print("Введите новое местоположение: ");
        String location = scanner.nextLine();
        for (Trackable item : trackableItems) {
            item.reportStatus(location);
        }
    }
    private static void showBoxContent() {
        System.out.println("Какую коробку показать? 1-Обычные, 2-Хрупкие, 3-Скоропортящиеся");
        int type = readPositiveInt();
        List<? extends Parcel> parcels = null;

        if (type == 1){
            parcels = standardBox.getAllParcels();
        }
        else if (type == 2){
            parcels = fragileBox.getAllParcels();
        }
        else if (type == 3){
            parcels = perishableBox.getAllParcels();
        }
        else {
            System.out.println("Неверный тип коробки.");
            return;
        }
        System.out.println("Содержимое коробки:");
        for (Parcel p : parcels) {
            System.out.println("- " + p.getDescription() + " (вес: " + p.getWeight() + ")");
        }
    }

    private static int readPositiveInt() {
        while (true) {
            String input = scanner.nextLine();
            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                } else {
                    System.out.print("Ошибка! Число должно быть больше 0: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Ошибка! Введите целое положительное число: ");
            }
        }
    }
}



