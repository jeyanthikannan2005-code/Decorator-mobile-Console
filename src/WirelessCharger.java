public class WirelessCharger extends PhoneDecorator {

    public WirelessCharger(Phone phone) {
        super(phone);
    }

    @Override
    public String getDescription() {
        return phone.getDescription() + ", Wireless Charger";
    }

    @Override
    public double getCost() {
        return phone.getCost() + 2500.0;
    }
}