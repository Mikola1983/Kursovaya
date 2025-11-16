//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Employee employ1 = new Employee("Иванов", "Иван", "Иванович", 1, 70);
        Employee employ2 = new Employee("Петров", "Петр", "Петрович", 2, 100);
        Employee employ3 = new Employee("Николаев", "Николай", "Николаевич", 4, 150);
        Employee employ4 = new Employee("Селивоненко", "Артем", "Олегович", 5, 200);
        Employee employ5 = new Employee("Капитонов", "Андрей", "Евгеньевич", 1, 250);
        Employee employ6 = new Employee("Портных", "Ольга", "Васильевна", 2, 300);
        Employee employ7 = new Employee("Лесков", "Антон", "Дмитриевич", 3, 350);
        Employee employ8 = new Employee("Аполлонов", "Евгений", "Алексеевич", 3, 175);
        Employee employ9 = new Employee("Алексеев", "Дмитрий", "Анатольевич", 5, 380);
        Employee employ10 = new Employee("Снежинский", "Руслан", "Олегович", 3, 100);

        System.out.println(employ1);
        System.out.println(employ10);

        // Проверка метода класса Emplolyee сравнение по зп
        System.out.println(employ2.equals(employ10));
        // Проверка метода класса Employee вывод имени и зп сотрудника
        employ5.printShortInfo();
        // Инициализация книги списка сотрудников
        EmployeeBook book = new EmployeeBook();
        // Частичное заполнение книги если нет места возвращает false
        book.addEmploy(employ1);
        book.addEmploy(employ2);
        book.addEmploy(employ3);
        book.addEmploy(employ4);
        book.addEmploy(employ5);
        book.addEmploy(employ8);
        book.addEmploy(employ9);
        book.addEmploy(employ10);
        System.out.println(); // Разделение для лучшей читаемости в консоли
        // Проверка метода класса EmployeeBook вывод всех сотрудников со всеми данными - не выводятся поля null
        book.printAllEmploy();
        // Проверка метода для подсчета срендней зарплаты всех сотрудников
        book.middleSalary();
        System.out.println();
        // Проверка метода для подсчета и вывода налогов сотрудников(ставка считается плоской или прогрессивной шкалой)
        book.taxEmployee("Pкщпкуыышму");
        System.out.println();
        // Проверка метода для индексации заработной платы сотрудников (выборка по номеру отдела, увеличение на введенный процент)
        book.indexSalary(5, -5);
        System.out.println();
        // Проверка метода поиска по отделу и заработной плате
        book.firstEmploy(5, 100);
        System.out.println();
        // Проверка метода поиска первых employeeNumber сотрудников с зарплатой меньше wage
        book.minSalary(200, 3);
        System.out.println();
        // Проверка метода equals класса EmployeBook поиск по зарплате
        System.out.println(book.equals(employ7));
        System.out.println();
        // Проверка поиска и вывода данных сотрудника по id
        book.searchId(4);
        System.out.println();
        //Проверка заполнения свободных ячеек массива сотрудников
        book.addEmploy(employ6);
        book.addEmploy(employ7);
        book.addEmploy(employ2);
    }
}
