package model;

// Скоропортящаяся посылка
public class PerishableParcel extends Parcel {
    private static final int BASE_RATE = 3;
    private int timeToLive;

    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);
        this.timeToLive = timeToLive;
    }

    public boolean isExpired(int currentDay) {
        // Если (день отправки + время хранения) >= текущий день — всё в порядке
        return (super.getSendDay() + timeToLive) < currentDay;
    }

    @Override
    protected int getBaseRate() {
        return BASE_RATE;
    }

    public int getTimeToLive() {
        return timeToLive;
    }

    public void setTimeToLive(int timeToLive) {
        this.timeToLive = timeToLive;
    }
}