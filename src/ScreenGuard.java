public class ScreenGuard extends PhoneDecorator {

    public ScreenGuard(Phone phone) {
        super(phone);
    }

    @Override
    public String getDescription() {
        return phone.getDescription() + ", Screen Guard";
    }

    @Override
    public double getCost() {
        return phone.getCost() + 500.0;
    }
}
