public class Customer {

    private String name;

    private  String phone;

    private Car car;

    public Customer(String name, Car car, String phone) {
        this.name = name;
        this.car = car;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public Car getCar() {
        return car;
    }

    public String getPhone() {
        return phone;
    }
}
