public class PerishableParcel extends Parcel  {

    private int timeToLive;
    private int currentDay;

    public PerishableParcel(String description, int weight, String deliveryAddress,
                                        int sendDay, int timeToLive, int currentDay) {
        super();
        this.timeToLive = timeToLive;
        this.weight=weight;
        this.description=description;
        this.sendDay=sendDay;
        this.currentDay=currentDay;
        this.deliveryAddress=deliveryAddress;
    }

    @Override
    public void packageItem(String description) {
        super.packageItem(description);
    }

    @Override
    public void deliver(String description, String deliveryAddress) {
        super.deliver(description, deliveryAddress);
    }

    @Override
    public int calculateDeliveryCost(int weight) {
        int costFinish = weight * COST_PERISHABLE;
        return costFinish;
    }

    public boolean isExpired(int currentDay) {
        return (sendDay + timeToLive) < currentDay;
    }


    public int getCurrentDay() {
        return currentDay;
    }
}
