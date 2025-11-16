import java.util.Arrays;

public class EmployeeBook {
    public Employee employees[] = new Employee[10];

    //Добавление людей в массив сотрудников при переполнении возвращает false
    public boolean addEmploy(Employee employee) {
        boolean fill = false;
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                this.employees[i] = employee;
                fill = true;
                break;
            } else {
                fill = false;
            }
        }
        System.out.println(fill);
        return fill;
    }

    // Вывод списка всех сотрудников со всеми данными
    public void printAllEmploy() {
        int i = 0;
        for (Employee employee : employees) {
            if (employees[i] != null) {
                System.out.println(employees[i]);
                i++;
            } else {
                break;
            }
        }
    }

    // Подсчет среднего значения зарплаты сотрудников
    public void middleSalary() {
        int midSalary = 0;
        int count = 0;
        Employee employee;
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null) {
                employee = this.employees[i];
                midSalary = midSalary + employee.getSalary();
                count++;
            } else {
                break;
            }
        }
        System.out.println("Средняя зарплата сотрудников равна " + midSalary / count);
    }

    // Подсчет и вывод налогов для сотрудников
    public void taxEmployee(String tax) {
        double taxEmploye = 0;
        Employee employee;
        String metod = "PROPORTIONAL";
        if (tax.equals(metod) == true) { //Выбор метода подсчета налогов
            for (int i = 0; i < employees.length; i++) {
                if (employees[i] != null) {
                    employee = this.employees[i];
                    taxEmploye = employee.getSalary() * 0.13;
                    System.out.println(employee + " налог " + taxEmploye + " ставка 13%");
                }
            }
        } else {
            for (int i = 0; i < employees.length; i++) {
                if (employees[i] != null) {
                    int taxRate = 0;
                    int salary = 0;
                    employee = this.employees[i];
                    salary = employee.getSalary();
                    // Выбор налоговой ставки от размера заработной платы
                    if (salary > 150 && salary <= 350) {
                        taxRate = 1;
                    }
                    if (salary > 350) {
                        taxRate = 2;
                    }
                    // Выбор формулы рассчета
                    switch (taxRate) {
                        case 0:
                            taxEmploye = employee.getSalary() * 0.13;
                            System.out.println(employee + " налог " + taxEmploye + " ставка 13%");
                            break;
                        case 1:
                            taxEmploye = employee.getSalary() * 0.17;
                            System.out.println(employee + " налог " + taxEmploye + " ставка 17%");
                            break;
                        default:
                            taxEmploye = employee.getSalary() * 0.21;
                            System.out.println(employee + " налог " + taxEmploye + " ставка 21%");
                    }
                }
            }
        }
    }

    // Индексация зарплаты для сотрудников
    public void indexSalary(int otdel, int index) {
        Employee employee;
        int employeIndex = 0;
        for (int i = 0; i < employees.length; i++) {
            int employeOtdel = 0;
            if (employees[i] != null) {
                employee = this.employees[i];
                employeOtdel = employee.getOtdel();
                if (employeOtdel == otdel) {
                    employeIndex = employee.getSalary() + (employee.getSalary() * index / 100);
                    this.employees[i].setSalary(employeIndex);
                    System.out.println(employee + " изменена на " + index + " %");
                }
            }
        }
    }

    // Вывод сотрудника нужного отдела с зарплатой выше заданной
    public void firstEmploy(int otdel, int salary) {
        Employee employee;
        int otdelEmploy;
        int salaryEmploy;
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null) {
                employee = this.employees[i];
                otdelEmploy = employee.getOtdel();
                salaryEmploy = employee.getSalary();
                if (otdelEmploy == otdel && salaryEmploy > salary) {
                    System.out.println("Отдел " + otdel + " заработная плата больше " + salary);
                    employee.printShortInfo();
                    break;
                }
            } else {
                break;
            }
        }
    }

    // Поиск первых employeeNumber сотрудников с зарплатой меньше wage
    public void minSalary(int wage, int employeeNumber) {
        int i = 0;
        int count = 0;
        int salary = 0;
        Employee employee;
        while (i < (employees.length - 1)) {
            if (employees[i] != null) {
                employee = this.employees[i];
                salary = employee.getSalary();
                if (salary < wage && count <= employeeNumber) {
                    System.out.println(employee);
                    count++;
                }
                if (count >= employeeNumber) {
                    break;
                }
                //count++;
            } else {
                break;
            }
            i++;
        }
        System.out.println("Первые " + count + " сотрудников с зарплатой меньше " + wage);
    }

    // Проверка есть ли сотрудник с данной зарплатой
    public boolean equals(Employee employee) {
        boolean contrast = false;
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == employee) {
                return true;
            }
            if (employees[i] == null) {
                return false;
            }
            if (employees[i].getSalary() == employee.getSalary()) {
                contrast = true;
            }
        }
        return contrast;
    }
    // Поиск и вывод данных сотрудника по id
    public void searchId(int id) {
        Employee employee;
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null) {
                employee = this.employees[i];
                if (employee.getId() == id)
                    System.out.println(employee);
            }
        }
    }
}
