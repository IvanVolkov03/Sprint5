package services;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private List<T> items = new ArrayList<>();
    private final int maxWeight;
    private int currentWeight = 0;

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public void addParcel(T parcel) {
        if (currentWeight + parcel.getWeight() > maxWeight) {
            System.out.println("Ошибка: Превышен максимальный вес коробки! Посылка <<"
                    + parcel.getDescription() + ">> не добавлена.");
        } else {
            items.add(parcel);
            currentWeight += parcel.getWeight();
            System.out.println("Посылка <<" + parcel.getDescription() + ">> успешно добавлена в коробку.");
        }
    }

    public List<T> getAllParcels() {
        return items;
    }

    public void setItems(List<T> items) {
        this.items = items;
    }

    public int getMaxWeight() {
        return maxWeight;
    }

    public int getCurrentWeight() {
        return currentWeight;
    }

    public void setCurrentWeight(int currentWeight) {
        this.currentWeight = currentWeight;
    }
}
