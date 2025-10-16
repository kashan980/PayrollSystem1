import java.util.Scanner;

public class PayrollSystem {

    // 1. Interface Payable
    interface Payable {
        double calculateNetSalary();
        void generatePayslip();
    }

    // 2. Abstract Class Employee
    abstract class Employee {
        private String empId;
        private String name;
        private double basicSalary;

        public Employee(String empId, String name, double basicSalary) {
            this.empId = empId;
            this.name = name;
            this.basicSalary = basicSalary;
        }

        // Encapsulation - Getters and Setters
        public String getEmpId() {
            return empId;
        }

        public void setEmpId(String empId) {
            this.empId = empId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getBasicSalary() {
            return basicSalary;
        }

        public void setBasicSalary(double basicSalary) {
            this.basicSalary = basicSalary;
        }

        // Abstract Method
        public abstract double calculateTax();
    }

    // 3. PermanentEmployee
    class PermanentEmployee extends Employee implements Payable {
        private double bonus;

        public PermanentEmployee(String empId, String name, double basicSalary, double bonus) {
            super(empId, name, basicSalary);
            this.bonus = bonus;
        }

        public double getBonus() {
            return bonus;
        }

        public void setBonus(double bonus) {
            this.bonus = bonus;
        }

        @Override
        public double calculateTax() {
            return 0.10 * (getBasicSalary() + bonus);
        }

        @Override
        public double calculateNetSalary() {
            return (getBasicSalary() + bonus) - calculateTax();
        }

        @Override
        public void generatePayslip() {
            System.out.println("----- Payslip (Permanent Employee) -----");
            System.out.println("ID: " + getEmpId());
            System.out.println("Name: " + getName());
            System.out.println("Basic Salary: " + getBasicSalary());
            System.out.println("Bonus: " + bonus);
            System.out.println("Tax: " + calculateTax());
            System.out.println("Net Salary: " + calculateNetSalary());
            System.out.println("----------------------------------------");
        }
    }

    // 4. ContractEmployee
    class ContractEmployee extends Employee implements Payable {
        private int contractDuration;

        public ContractEmployee(String empId, String name, double basicSalary, int contractDuration) {
            super(empId, name, basicSalary);
            this.contractDuration = contractDuration;
        }

        public int getContractDuration() {
            return contractDuration;
        }

        public void setContractDuration(int contractDuration) {
            this.contractDuration = contractDuration;
        }

        @Override
        public double calculateTax() {
            return 0.05 * getBasicSalary();
        }

        @Override
        public double calculateNetSalary() {
            return getBasicSalary() - calculateTax();
        }

        @Override
        public void generatePayslip() {
            System.out.println("----- Payslip (Contract Employee) -----");
            System.out.println("ID: " + getEmpId());
            System.out.println("Name: " + getName());
            System.out.println("Basic Salary: " + getBasicSalary());
            System.out.println("Contract Duration (months): " + contractDuration);
            System.out.println("Tax: " + calculateTax());
            System.out.println("Net Salary: " + calculateNetSalary());
            System.out.println("---------------------------------------");
        }
    }

    // 5. Main Method
    public static void main(String[] args) {
        new PayrollSystem().run();
    }

    // 6. Run Method (Menu-driven program)
    public void run() {
        Scanner sc = new Scanner(System.in);
        Employee[] employees = new Employee[5];
        int count = 0;
        int choice;

        do {
            System.out.println("\nWelcome to Employee Payroll Management System");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Highest Net Salary");
            System.out.println("5. Average Salary");
            System.out.println("6. Generate Payslip");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    if (count >= 5) {
                        System.out.println("Maximum 5 employees allowed!");
                        break;
                    }
                    System.out.print("Enter Employee Type (Permanent/Contract): ");
                    String type = sc.nextLine();

                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();

                    boolean exists = false;
                    for (int i = 0; i < count; i++) {
                        if (employees[i].getEmpId().equals(id)) {
                            exists = true;
                            break;
                        }
                    }
                    if (exists) {
                        System.out.println("Employee ID must be unique!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Basic Salary: ");
                    double salary = sc.nextDouble();
                    if (salary <= 0) {
                        System.out.println("Salary must be positive!");
                        break;
                    }

                    if (type.equalsIgnoreCase("Permanent")) {
                        System.out.print("Enter Bonus: ");
                        double bonus = sc.nextDouble();
                        if (bonus < 0) {
                            System.out.println("Bonus must be positive!");
                            break;
                        }
                        employees[count] = new PermanentEmployee(id, name, salary, bonus);
                    } else if (type.equalsIgnoreCase("Contract")) {
                        System.out.print("Enter Contract Duration (months): ");
                        int duration = sc.nextInt();
                        if (duration <= 0) {
                            System.out.println("Duration must be positive!");
                            break;
                        }
                        employees[count] = new ContractEmployee(id, name, salary, duration);
                    } else {
                        System.out.println("Invalid employee type!");
                        break;
                    }

                    count++;
                    System.out.println("Employee added successfully!");
                    break;

                case 2:
                    System.out.println("ID\tName\tType\tBasic\tBonus/Dur\tTax\tNet");
                    for (int i = 0; i < count; i++) {
                        Employee e = employees[i];
                        String empType = (e instanceof PermanentEmployee) ? "Permanent" : "Contract";
                        double tax = e.calculateTax();
                        double net = ((Payable) e).calculateNetSalary();

                        if (e instanceof PermanentEmployee) {
                            System.out.println(e.getEmpId() + "\t" + e.getName() + "\t" + empType + "\t" +
                                    e.getBasicSalary() + "\t" + ((PermanentEmployee) e).getBonus() + "\t\t" + tax + "\t" + net);
                        } else {
                            System.out.println(e.getEmpId() + "\t" + e.getName() + "\t" + empType + "\t" +
                                    e.getBasicSalary() + "\t" + ((ContractEmployee) e).getContractDuration() + "\t\t" + tax + "\t" + net);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID to search: ");
                    String searchId = sc.nextLine();
                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (employees[i].getEmpId().equals(searchId)) {
                            found = true;
                            Employee e = employees[i];
                            System.out.println("ID: " + e.getEmpId());
                            System.out.println("Name: " + e.getName());
                            System.out.println("Basic Salary: " + e.getBasicSalary());
                            System.out.println("Type: " + (e instanceof PermanentEmployee ? "Permanent" : "Contract"));
                            System.out.println("Tax: " + e.calculateTax());
                            System.out.println("Net Salary: " + ((Payable) e).calculateNetSalary());
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 4:
                    if (count == 0) {
                        System.out.println("No employees!");
                        break;
                    }
                    double maxNet = ((Payable) employees[0]).calculateNetSalary();
                    int index = 0;
                    for (int i = 1; i < count; i++) {
                        double net = ((Payable) employees[i]).calculateNetSalary();
                        if (net > maxNet) {
                            maxNet = net;
                            index = i;
                        }
                    }
                    System.out.println("Employee with Highest Net Salary: " + employees[index].getName() + " (" + maxNet + ")");
                    break;

                case 5:
                    if (count == 0) {
                        System.out.println("No employees!");
                        break;
                    }
                    double sum = 0;
                    for (int i = 0; i < count; i++) {
                        sum += ((Payable) employees[i]).calculateNetSalary();
                    }
                    System.out.println("Average Net Salary: " + (sum / count));
                    break;

                case 6:
                    System.out.print("Enter Employee ID to generate payslip: ");
                    String slipId = sc.nextLine();
                    boolean slipFound = false;
                    for (int i = 0; i < count; i++) {
                        if (employees[i].getEmpId().equals(slipId)) {
                            slipFound = true;
                            ((Payable) employees[i]).generatePayslip();
                            break;
                        }
                    }
                    if (!slipFound) {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 7:
                    System.out.println("Total Employees: " + count);
                    if (count > 0) {
                        double total = 0;
                        for (int i = 0; i < count; i++) {
                            total += ((Payable) employees[i]).calculateNetSalary();
                        }
                        System.out.println("Overall Average Salary: " + (total / count));
                    }
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid option! Try again.");
                    break;
            }

        } while (choice != 7);

        sc.close();
    }
}
