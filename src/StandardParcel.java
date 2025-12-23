public class StandardParcel extends Parcel {

    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super();
        this.weight=weight;
        this.description=description;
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
        return super.calculateDeliveryCost(weight);
    }



}
