
public abstract class Parcel {
    protected String description;
    protected int weight;
    protected String deliveryAddress;
    protected int sendDay;
    public static final int COST_STANDART = 2;
    public static final int COST_FRAGILE = 3;
    public static final int COST_PERISHABLE = 4;

    public void packageItem(String description) {
        System.out.println("Посылка " + description + " упакована");
    }

    public void deliver(String description, String deliveryAddress) {
        System.out.println("Посылка " + description + " доставлена по адресу " + deliveryAddress);
    }

    public int calculateDeliveryCost(int weight) {
        int costFinish = weight * COST_STANDART;
        return costFinish;
    }

    public int getWeight() {
        return weight;
    }
}
