public class FragileParcel extends Parcel implements Trackable{

    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super();
        this.weight=weight;
        this.description=description;
        this.deliveryAddress=deliveryAddress;
    }

    @Override
    public void packageItem(String description) {
        System.out.println("Посылка " + description + "обёрнута в защитную плёнку");
        System.out.println("Посылка " + description + " упакована");
    }

    @Override
    public void deliver(String description, String deliveryAddress) {
        super.deliver(description, deliveryAddress);
    }

    @Override
    public int calculateDeliveryCost(int weight) {
        int costFinish = weight *  COST_FRAGILE;
        return costFinish;
    }

    public void reportStatus(String newLocation){
        System.out.println("Хрупкая посылка " + description + "изменила местоположение на" + newLocation);
    }

}
