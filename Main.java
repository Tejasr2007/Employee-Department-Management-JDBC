import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        while (true) {
            System.out.println("\n===== EMPLOYEE DEPARTMENT MANAGEMENT =====");
            System.out.println("1. Add Department");
            System.out.println("2. Add Employee");
            System.out.println("3. Display All Employees");
            System.out.println("4. Search Employee");
            System.out.println("5. Display Employees Department-wise");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Department ID: ");
                    int deptId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Department Name: ");
                    String deptName = sc.nextLine();

                    Department department = new Department(deptId, deptName);
                    dao.addDepartment(department);
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int empId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String empName = sc.nextLine();

                    System.out.print("Enter Role (Developer/Tester/Manager): ");
                    String role = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    System.out.print("Enter Department ID: ");
                    int departmentId = sc.nextInt();

                    if (salary < 0) {
                        System.out.println("Salary cannot be negative!");
                        break;
                    }

                    Department empDepartment =
                        new Department(departmentId, "");

                    Employee employee;

                    switch (role.toLowerCase()) {
                        case "developer":
                            employee = new Developer(
                                empId, empName, salary, empDepartment
                            );
                            break;

                        case "tester":
                            employee = new Tester(
                                empId, empName, salary, empDepartment
                            );
                            break;

                        case "manager":
                            employee = new Manager(
                                empId, empName, salary, empDepartment
                            );
                            break;

                        default:
                            System.out.println("Invalid employee role!");
                            break;
                    }

                    if (role.equalsIgnoreCase("Developer") ||
                        role.equalsIgnoreCase("Tester") ||
                        role.equalsIgnoreCase("Manager")) {

                        dao.addEmployee(employee);
                        System.out.println("Calculated Bonus: " +
                                           employee.calculateBonus());
                    }
                    break;

                case 3:
                    dao.displayEmployees();
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();

                    dao.searchEmployee(searchId);
                    break;

                case 5:
                    System.out.print("Enter Department ID: ");
                    int searchDeptId = sc.nextInt();

                    dao.displayDepartmentWise(searchDeptId);
                    break;

                case 6:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}