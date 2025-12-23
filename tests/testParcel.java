
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class testParcel {
    private static StandardParcel standardParcel;
    private static FragileParcel fragileParcel;
    private static PerishableParcel perishableParcel;
    private static ParcelBox<StandardParcel> standartBox;
    private static  ParcelBox<FragileParcel> fragileBox;
    private static  ParcelBox<PerishableParcel> perishableBox;
    private static DeliveryApp deliveryApp;


    @BeforeAll
    public static void beforeAll() {
        standardParcel = new StandardParcel("specifiedDescription", 50,
                                                        "tyda", 15);
        fragileParcel = new FragileParcel("fragileParcel", 50,
                                             "tyda", 15);
        perishableParcel = new PerishableParcel("perishableParcel", 50, "tyda",
                                                                    15 , 5, 25);
        standartBox = new ParcelBox<>(100);
        fragileBox = new ParcelBox<>(100);
        perishableBox = new ParcelBox<>(100);

        deliveryApp = new DeliveryApp();
    }

    @Test
    public void transportationAmountStandard() {
        int finalSum = 100;
        int realSum = standardParcel.calculateDeliveryCost(standardParcel.weight);
        Assertions.assertEquals(finalSum, realSum);
    }

    @Test
    public void transportationAmountFragile() {
        int finalSum = 150;
        int realSum = fragileParcel.calculateDeliveryCost(fragileParcel.weight);
        Assertions.assertEquals(finalSum, realSum);
    }

    @Test
    public void transportationAmountPerishable() {
        int finalSum = 200;
        int realSum = perishableParcel.calculateDeliveryCost(perishableParcel.weight);
        Assertions.assertEquals(finalSum, realSum);
    }

    @Test
    public void packageShouldBeBad(){
        Assertions.assertTrue(perishableParcel.isExpired(perishableParcel.getCurrentDay()));
    }

    @Test
    public void packageShouldGoBad(){
        perishableParcel = new PerishableParcel("perishableParcel", 50, "tyda",
                15 , 5, 5);
        Assertions.assertFalse(perishableParcel.isExpired(perishableParcel.getCurrentDay()));
    }

    @Test
    public void packageIsSuitableByWeightStandart(){
        standartBox.addParcel(standardParcel);
        Assertions.assertTrue(standartBox.getAllParcels().contains(standardParcel));
    }

    @Test
    public void packageDoesNotFitTheWeightStandart(){
        ParcelBox<StandardParcel> standartMiniBox = new ParcelBox<>(20);
        standartMiniBox.addParcel(standardParcel);
        Assertions.assertFalse(standartMiniBox.getAllParcels().contains(standardParcel));
    }

    @Test
    public void packageIsSuitableByWeightFragile(){
        fragileBox.addParcel(fragileParcel);
        Assertions.assertTrue(fragileBox.getAllParcels().contains(fragileParcel));
    }

    @Test
    public void packageDoesNotFitTheWeightFragile(){
        ParcelBox<FragileParcel> fragileBoxMiniBox = new ParcelBox<>(20);
        fragileBoxMiniBox.addParcel(fragileParcel);
        Assertions.assertFalse(fragileBoxMiniBox.getAllParcels().contains(fragileParcel));
    }

    @Test
    public void packageIsSuitableByWeightPerishable(){
        perishableBox.addParcel(perishableParcel);
        Assertions.assertTrue(perishableBox.getAllParcels().contains(perishableParcel));
    }

    @Test
    public void packageDoesNotFitTheWeightPerishable(){
        ParcelBox<PerishableParcel> perishableBoxMiniBox = new ParcelBox<>(20);
        perishableBoxMiniBox.addParcel(perishableParcel);
        Assertions.assertFalse(perishableBoxMiniBox.getAllParcels().contains(perishableParcel));
    }

}
