public class PhoneCase extends PhoneDecorator {

    public PhoneCase(Phone phone) {
        super(phone);
    }

    @Override
    public String getDescription() {
        return phone.getDescription() + ", Phone Case";
    }

    @Override
    public double getCost() {
        return phone.getCost() + 800.0;
    }
}