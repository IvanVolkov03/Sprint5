package model;

// Хрупкая посылка
public class FragileParcel extends Parcel implements Trackable {
    private static final int BASE_RATE = 4;

    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public void packageItem() {
        System.out.println("Посылка <<" + super.getDescription() + ">> обёрнута в защитную плёнку");
        super.packageItem(); // Вызов базовой логики для исключения дублирования
    }

    @Override
    protected int getBaseRate() {
        return BASE_RATE;
    }

    @Override
    public void reportStatus(String newLocation) {
        super.setDeliveryAddress(newLocation);
        System.out.println("Хрупкая посылка <<" + super.getDescription() + ">> изменила местоположение на " + newLocation);
    }
}
