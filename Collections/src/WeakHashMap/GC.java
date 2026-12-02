package WeakHashMap;

public class GC {
    static void main() {
        Phone phone = new Phone("apple", "promax 16");
        System.out.println(phone);

    }
}
class Phone{
    public Phone(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    String brand;
    String model;

    @Override
    public String toString() {
        return "Phone{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}
