public class MobileShop {

    public static void main(String[] args) {

        Phone phone1 = new AndroidPhone();

        Phone phone2 = new ScreenGuard(new AndroidPhone());

        Phone phone3 = new PhoneCase(
                            new ScreenGuard(
                                new AndroidPhone()));

        Phone phone4 = new Earbuds(
                            new WirelessCharger(
                                new PhoneCase(
                                    new Iphone())));

        display(phone1);
        display(phone2);
        display(phone3);
        display(phone4);
    }

    public static void display(Phone phone) {
        System.out.println("Description : " + phone.getDescription());
        System.out.println("Cost        : " + phone.getCost());
        System.out.println();
    }
}