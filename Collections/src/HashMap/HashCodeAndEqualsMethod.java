package HashMap;

import java.util.HashMap;

public class HashCodeAndEqualsMethod {
    static void main() {
        HashMap<Person, String>  map = new HashMap<>();
        Person p1= new Person("Komal", 1);
        Person p2 = new Person("Aarya", 2);
        Person p3 = new Person("Komal", 1);

        map.put(p1, "engineer");
        map.put(p2, "designer");
        map.put(p3, "manager");

        System.out.println(map.size());
        System.out.println(map.get(p1));
        System.out.println(map.get(p3));

    }

}

class Person{
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private String name;
    private int id;

    public Person(String name, int id){
        this.id= id;
        this.name= name;
    }
}
