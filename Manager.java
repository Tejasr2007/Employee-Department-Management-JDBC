public class Manager extends Employee {

    public Manager(int id, String name, double salary, Department department) {
        super(id, name, salary, department);
    }

    @Override
    public String getRole() {
        return "Manager";
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.20;
    }
}