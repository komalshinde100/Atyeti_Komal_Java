package ImmutableString;

public class Demo {
    public static void main(String[] args) {

        Employee e = new Employee(101, "Komal", 10);

        System.out.println(e.getId());
        System.out.println(e.getName());
        System.out.println(e.getDepartmentId());
    }
}

//If we don't make the class final, another class
// can extend it (inherit from it). That child class
// can introduce its own variables and methods, which
// might allow the object's state to change and break the
// immutability we want to maintain. That's why we make an
// immutable class final — to prevent inheritance and
// protect its immutability. However, remember that not
// making a class final does not automatically make it
// mutable;
// it just makes immutability harder to guarantee.