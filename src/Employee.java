public class Employee {
    private String surName;
    private String name;
    private String midName;
    private int otdel;
    private int salary;
    private int id = 0;
    private static int count = 1;

    public Employee(String surName, String name, String midName, int otdel, int salary) {
        this.surName = surName;
        this.name = name;
        this.midName = midName;
        this.otdel = otdel;
        this.salary = salary;
        this.id = count++;
    }

    public String getName() {
        return this.name;
    }

    public String getSurName() {
        return this.surName;
    }

    public String getMidName() {
        return this.midName;
    }

    public int getOtdel() {
        return this.otdel;
    }

    public int getSalary() {
        return this.salary;
    }

    public int getId() {
        return this.id;
    }

    public void setOtdel() {
        this.otdel = otdel;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    // Сравнение сотрудников по значению заработной платы
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Employee employee = (Employee) o;
        return salary == employee.salary;
    }

    // Вывод всех данных параметров сотрудника
    public String toString() {
        return "Сотрудник № " + id + ": " + surName + " " + name + " " + midName + " отдел № " + otdel + " заработная плата " + salary + ".";
    }

    // Вывод имени и заработной платы сотрудника
    public void printShortInfo() {
        System.out.println(surName + " " + name + " " + midName + ": заработна плата " + salary);
    }

}