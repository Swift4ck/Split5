import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private List<T> parcels;
    private int maxWeight;
    private int usedWeight;

    public ParcelBox(int maxWeight) {
        this.parcels = new ArrayList<>();
        this.maxWeight = maxWeight;
        this.usedWeight = 0;
    }

    public void addParcel(T parcel) {
        if (usedWeight + parcel.getWeight() <= maxWeight) {
            parcels.add(parcel);
            usedWeight += parcel.getWeight();
        } else {
            System.out.println("Превышен максимальный вес коробки. Посылка не добавлена.");
        }
    }

    public List<T> getAllParcels() {
        return parcels;
    }
}
