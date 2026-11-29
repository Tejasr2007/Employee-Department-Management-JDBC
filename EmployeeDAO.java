import java.sql.*;

public class EmployeeDAO {

    public void addDepartment(Department department) {
        String query = "INSERT INTO departments VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, department.getDepartmentId());
            ps.setString(2, department.getDepartmentName());

            ps.executeUpdate();
            System.out.println("Department added successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void addEmployee(Employee employee) {
        String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, employee.getEmployeeId());
            ps.setString(2, employee.getEmployeeName());
            ps.setString(3, employee.getRole());
            ps.setDouble(4, employee.getSalary());
            ps.setInt(5, employee.getDepartment().getDepartmentId());

            ps.executeUpdate();
            System.out.println("Employee added successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private Employee createEmployee(int id, String name, String role,
                                    double salary, Department department) {
        switch (role) {
            case "Developer":
                return new Developer(id, name, salary, department);

            case "Tester":
                return new Tester(id, name, salary, department);

            case "Manager":
                return new Manager(id, name, salary, department);

            default:
                return new Employee(id, name, salary, department);
        }
    }

    public void displayEmployees() {
        String query = "SELECT e.*, d.departmentName FROM employees e " +
                       "JOIN departments d ON e.departmentId = d.departmentId " +
                       "ORDER BY d.departmentName";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Department department = new Department(
                    rs.getInt("departmentId"),
                    rs.getString("departmentName")
                );

                Employee employee = createEmployee(
                    rs.getInt("employeeId"),
                    rs.getString("employeeName"),
                    rs.getString("role"),
                    rs.getDouble("salary"),
                    department
                );

                System.out.println("Employee ID: " + employee.getEmployeeId());
                System.out.println("Name: " + employee.getEmployeeName());
                System.out.println("Role: " + employee.getRole());
                System.out.println("Department: " + department.getDepartmentName());
                System.out.println("Salary: " + employee.getSalary());
                System.out.println("Bonus: " + employee.calculateBonus());
                System.out.println("-------------------------");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void searchEmployee(int employeeId) {
        String query = "SELECT e.*, d.departmentName FROM employees e " +
                       "JOIN departments d ON e.departmentId = d.departmentId " +
                       "WHERE e.employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, employeeId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Department department = new Department(
                        rs.getInt("departmentId"),
                        rs.getString("departmentName")
                    );

                    Employee employee = createEmployee(
                        rs.getInt("employeeId"),
                        rs.getString("employeeName"),
                        rs.getString("role"),
                        rs.getDouble("salary"),
                        department
                    );

                    System.out.println("Employee ID: " + employee.getEmployeeId());
                    System.out.println("Name: " + employee.getEmployeeName());
                    System.out.println("Role: " + employee.getRole());
                    System.out.println("Department: " + department.getDepartmentName());
                    System.out.println("Salary: " + employee.getSalary());
                    System.out.println("Bonus: " + employee.calculateBonus());
                } else {
                    System.out.println("Employee not found!");
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayDepartmentWise(int departmentId) {
        String query = "SELECT e.*, d.departmentName FROM employees e " +
                       "JOIN departments d ON e.departmentId = d.departmentId " +
                       "WHERE d.departmentId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, departmentId);

            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;

                while (rs.next()) {
                    found = true;
                    System.out.println(
                        rs.getInt("employeeId") + " | " +
                        rs.getString("employeeName") + " | " +
                        rs.getString("role") + " | " +
                        rs.getString("departmentName")
                    );
                }

                if (!found) {
                    System.out.println("No employees found in this department!");
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}