package model;

// Абстрактный базовый класс
public abstract class Parcel {
    private String description;
    private int weight;
    private String deliveryAddress;
    private int sendDay;

    public Parcel(String description, int weight, String deliveryAddress, int sendDay) {
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
    }

    // Общий метод упаковки
    public void packageItem() {
        System.out.println("Посылка <<" + description + ">> упакована");
    }

    // Общий метод доставки
    public void deliver() {
        System.out.println("Посылка <<" + description + ">> доставлена по адресу " + deliveryAddress);
    }

    // Абстрактный метод для получения базовой стоимости (свой для каждого типа)
    protected abstract int getBaseRate();

    // Общий метод расчета стоимости, исключающий дублирование формулы
    public int calculateDeliveryCost() {
        return weight * getBaseRate();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public int getSendDay() {
        return sendDay;
    }

    public void setSendDay(int sendDay) {
        this.sendDay = sendDay;
    }
}