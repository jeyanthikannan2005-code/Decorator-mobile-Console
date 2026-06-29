public class Earbuds extends PhoneDecorator {

    public Earbuds(Phone phone) {
        super(phone);
    }

    @Override
    public String getDescription() {
        return phone.getDescription() + ", Earbuds";
    }

    @Override
    public double getCost() {
        return phone.getCost() + 2000.0;
    }
}