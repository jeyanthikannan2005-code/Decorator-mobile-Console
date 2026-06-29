public abstract class PhoneDecorator implements Phone {

    protected Phone phone;

    public PhoneDecorator(Phone phone) {
        this.phone = phone;
    }

    @Override
    public String getDescription() {
        return phone.getDescription();
    }

    @Override
    public double getCost() {
        return phone.getCost();
    }
}
