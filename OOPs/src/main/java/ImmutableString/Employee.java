package ImmutableString;

final class Employee {
    private final int id;
    private final String name;
    private final int departmentId;

    public Employee(int id, String name, int departmentId){
        this.id= id;
        this.name= name;
        this.departmentId = departmentId;
    }
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getDepartmentId() {
        return departmentId;
    }

}
