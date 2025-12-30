package model;

// Стандартная посылка
public class StandardParcel extends Parcel {
    private static final int BASE_RATE = 2;

    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    protected int getBaseRate() {
        return BASE_RATE;
    }
}