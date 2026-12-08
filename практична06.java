package semester1.practice06;

import java.util.Locale;

public class Practice06 {
    public static void main(String[] args) {

        // 1
        {
            Student s1 = new Student();
            s1.name = "Денис";
            s1.age = 19;
            s1.gpa = 4.75;
            System.out.println(s1.name + ", " + s1.age + ", " + s1.gpa);
        }

        // 2
        {
            Car car1 = new Car();
            car1.brand = "Toyota";
            car1.model = "Camry";
            car1.year = 2021;
            car1.speed = 180;

            Car car2 = new Car();
            car2.brand = "BMW";
            car2.model = "M5";
            car2.year = 2023;
            car2.speed = 250;

            System.out.println(car1.brand + " " + car1.model + " (" + car1.year + "), " + car1.speed + " км/год");
            System.out.println(car2.brand + " " + car2.model + " (" + car2.year + "), " + car2.speed + " км/год");
            System.out.println("Новіший рік випуску у car2: " + (car2.year > car1.year));
        }

        // 3
        {
            Book emptyBook = new Book();
            System.out.println(emptyBook.title + ", " + emptyBook.author + ", " + emptyBook.pages + ", " + emptyBook.isRead);
        }

        // 4
        {
            Rectangle rect = new Rectangle();
            rect.width = 7.5;
            rect.height = 4.0;
            double area = rect.width * rect.height;
            double perimeter = 2 * (rect.width + rect.height);
            System.out.println("Площа: " + area + ", Периметр: " + perimeter);
        }

        // 5
        {
            Product prod = new Product();
            prod.name = "Монітор";
            prod.price = 6500.0;
            prod.quantity = 8;
            System.out.println("Вартість партії (" + prod.name + "): " + (prod.price * prod.quantity) + " грн");
        }

        // 6
        {
            Smartphone phone = new Smartphone();
            phone.model = "Phone X";
            phone.batteryLevel = 100;
            phone.isTurnedOn = true;

            phone.batteryLevel -= 35;
            if (phone.batteryLevel <= 0) {
                phone.batteryLevel = 0;
                phone.isTurnedOn = false;
            }
            System.out.println(phone.model + ": заряд " + phone.batteryLevel + "%, увімкнено: " + phone.isTurnedOn);
        }

        // 7
        {
            Point2D pA = new Point2D();
            pA.x = 0;
            pA.y = 0;

            Point2D pB = new Point2D();
            pB.x = 3;
            pB.y = 4;

            double distance = Math.sqrt(Math.pow(pB.x - pA.x, 2) + Math.pow(pB.y - pA.y, 2));
            System.out.println("Відстань: " + distance);
        }

        // 8
        {
            Student first = new Student();
            first.name = "Іван";
            Student second = first;
            second.name = "Петро";
            System.out.println(first.name);
        }

        // 9
        {
            Greeter greeter = new Greeter();
            greeter.sayHello();
            greeter.sayHelloTo("Олексій");
        }

        // 10
        {
            Animal cat = new Animal();
            cat.species = "Кіт";
            cat.name = "Мурчик";
            cat.printInfo();
            cat.makeSound();

            Animal dog = new Animal();
            dog.species = "Собака";
            dog.name = "Рекс";
            dog.printInfo();
            dog.makeSound();
        }

        // 11
        {
            Counter counter = new Counter();
            counter.increment();
            counter.increment();
            counter.increment();
            counter.decrement();
            counter.printCount();
        }

        // 12
        {
            TrafficLight light = new TrafficLight();
            light.changeColor("Червоний");
            light.showSignal();
            light.changeColor("Жовтий");
            light.showSignal();
            light.changeColor("Зелений");
            light.showSignal();
        }

        // 13
        {
            Player player = new Player();
            player.nickname = "Shadow";
            player.health = 100;
            player.takeDamage(40);
            player.heal(20);
            player.takeDamage(100);
        }

        // 14
        {
            Lamp lamp = new Lamp();
            lamp.status();
            lamp.toggle();
            lamp.status();
            lamp.toggle();
            lamp.status();
        }

        // 15
        {
            Stopwatch sw = new Stopwatch();
            sw.addSeconds(125);
            sw.displayTime();
            sw.tick();
            sw.displayTime();
        }

        // 16
        {
            Printer printer = new Printer();
            printer.model = "LaserJet";
            printer.paperCount = 10;
            printer.printDocument("Звіт", 6);
            printer.printDocument("Книга", 10);
        }

        // 17
        {
            SimpleCalculator calc = new SimpleCalculator();
            int sum = calc.add(10, 5);
            int diff = calc.subtract(10, 5);
            int prod = calc.multiply(10, 5);
            double quot = calc.divide(10, 4);
            System.out.println(sum + ", " + diff + ", " + prod + ", " + quot);
        }

        // 18
        {
            Circle circle = new Circle();
            circle.radius = 5.0;
            System.out.println("Площа: " + circle.getArea());
            System.out.println("Довжина кола: " + circle.getCircumference());
        }

        // 19
        {
            TemperatureConverter converter = new TemperatureConverter();
            double f = converter.celsiusToFahrenheit(25.0);
            double c = converter.fahrenheitToCelsius(f);
            System.out.println("25°C -> " + f + "°F -> " + c + "°C");
        }

        // 20
        {
            NumberChecker checker = new NumberChecker();
            int[] testNums = {7, 12, -5};
            for (int n : testNums) {
                System.out.println(n + ": парне=" + checker.isEven(n) + ", додатне=" + checker.isPositive(n) + ", просте=" + checker.isPrime(n));
            }
        }

        // 21
        {
            CurrencyExchange exchange = new CurrencyExchange();
            exchange.usdRate = 41.5;
            double usd = exchange.toUSD(10000);
            System.out.printf(Locale.US, "10000 UAH = %.2f USD%n", usd);
        }

        // 22
        {
            Employee emp = new Employee();
            emp.name = "Андрій";
            emp.baseSalary = 30000.0;
            emp.bonusPercentage = 15.0;
            System.out.println("Повна зарплата: " + emp.calculateTotalSalary());
            System.out.println("Податок: " + emp.calculateTax());
        }

        // 23
        {
            TextFormatter formatter = new TextFormatter();
            System.out.println(formatter.formatTitle("привіт світ"));
            System.out.println("Голосних: " + formatter.countVowels("Java Programming"));
        }

        // 24
        {
            Triangle tr = new Triangle();
            tr.a = 3;
            tr.b = 4;
            tr.c = 5;
            System.out.println("Валідний: " + tr.isValid());
            System.out.println("Периметр: " + tr.getPerimeter());
            System.out.println("Площа: " + tr.getArea());
        }

        // 25
        {
            SecretVault vault = new SecretVault();
            System.out.println(vault.verifyCode("Pass123"));
            System.out.println(vault.verifyCode("wrong"));
        }

        // 26
        {
            UserAccount acc = new UserAccount();
            acc.setCredentials("user1", "qwerty");
            System.out.println("Вхід: " + acc.login("user1", "qwerty"));
            acc.changePassword("qwerty", "newpass");
            System.out.println("Вхід з новим паролем: " + acc.login("user1", "newpass"));
        }

        // 27
        {
            BankAccount account = new BankAccount();
            account.deposit(500);
            System.out.println("Зняття 700: " + account.withdraw(700));
            System.out.println("Зняття 200: " + account.withdraw(200));
            System.out.println("Баланс: " + account.getBalance());
        }

        // 28
        {
            Thermometer thermo = new Thermometer();
            thermo.setTemperature(22.5);
            thermo.setTemperature(-300.0);
            System.out.println("Температура: " + thermo.getTemperature());
        }

        // 29
        {
            CarSpeedometer speedo = new CarSpeedometer();
            speedo.accelerate(150);
            speedo.accelerate(120);
            System.out.println("Швидкість: " + speedo.getSpeed());
            speedo.brake(300);
            System.out.println("Швидкість після гальмування: " + speedo.getSpeed());
        }

        // 30
        {
            Person p1 = new Person();
            p1.setName("Олена");
            p1.setAge(21);
            p1.printSummary();

            Person p2 = new Person();
            p2.setName("Максим");
            p2.setAge(150);
            p2.printSummary();
        }

        // 31
        {
            DiscountCard card = new DiscountCard();
            card.addPurchase(3000);
            card.printCardInfo();
            card.addPurchase(4000);
            card.printCardInfo();
            card.addPurchase(5000);
            card.printCardInfo();
        }

        // 32
        {
            SmartDoorLock lock = new SmartDoorLock();
            lock.enterPin(1111);
            lock.enterPin(2222);
            lock.enterPin(3333);
            lock.enterPin(1234);
        }

        // 33
        {
            GradeBook gb = new GradeBook();
            gb.setData("Олег", new int[]{85, 92, 78, 96, 65});
            System.out.println("Середній: " + gb.getAverage());
            System.out.println("Макс: " + gb.getHighestGrade());
            System.out.println("Мін: " + gb.getLowestGrade());
        }

        // 34
        {
            ArrayStats stats = new ArrayStats();
            stats.setNumbers(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
            System.out.println("Парних: " + stats.countEvens() + ", Непарних: " + stats.countOdds() + ", Сума: " + stats.calculateSum());
        }

        // 35
        {
            ShoppingCart cart = new ShoppingCart();
            cart.addItem(100.0);
            cart.addItem(200.0);
            cart.addItem(300.0);
            System.out.println("Сума до знижки: " + cart.getTotalCost());
            cart.applyDiscount(15.0);
            System.out.println("Сума після знижки 15%: " + cart.getTotalCost());
        }

        // 36
        {
            TemperatureTracker tracker = new TemperatureTracker();
            tracker.setTemps(new double[]{12.0, 15.5, 18.0, 14.2, 19.3, 16.0, 11.5});
            System.out.println("Днів > 15°C: " + tracker.countDaysAbove(15.0));
            tracker.printWeeklyReport();
        }

        // 37
        {
            ArraySearcher searcher = new ArraySearcher();
            searcher.setData(new int[]{10, 25, 30, 45, 60});
            System.out.println("Містить 30: " + searcher.contains(30) + ", індекс: " + searcher.findIndex(30));
            System.out.println("Містить 99: " + searcher.contains(99) + ", індекс: " + searcher.findIndex(99));
        }

        // 38
        {
            Vector3D vec = new Vector3D();
            vec.setCoords(2, 3, 6);
            System.out.println("Довжина вектора: " + vec.getMagnitude());
            vec.multiplyByScalar(2);
            vec.printVector();
        }

        // 39
        {
            Matrix2D matrix = new Matrix2D();
            matrix.setGrid(new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
            });
            matrix.printMatrix();
            System.out.println("Загальна сума: " + matrix.getTotalSum());
            System.out.println("Сума 1-го рядка: " + matrix.getRowSum(1));
        }

        // 40
        {
            MatrixDiagonals diag = new MatrixDiagonals();
            diag.setMatrix(new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
            });
            System.out.println("Головна діагональ: " + diag.getMainDiagonalSum());
            System.out.println("Побічна діагональ: " + diag.getAntiDiagonalSum());
            System.out.println("Симетричні: " + diag.isDiagonalSymmetric());
        }
    }
}

// 1, 8
class Student {
    public String name;
    public int age;
    public double gpa;
}

// 2
class Car {
    public String brand;
    public String model;
    public int year;
    public int speed;
}

// 3
class Book {
    public String title;
    public String author;
    public int pages;
    public boolean isRead;
}

// 4
class Rectangle {
    public double width;
    public double height;
}

// 5
class Product {
    public String name;
    public double price;
    public int quantity;
}

// 6
class Smartphone {
    public String model;
    public int batteryLevel;
    public boolean isTurnedOn;
}

// 7
class Point2D {
    public double x;
    public double y;
}

// 9
class Greeter {
    public void sayHello() {
        System.out.println("Привіт усім!");
    }

    public void sayHelloTo(String name) {
        System.out.println("Привіт, " + name + "! Раді тебе бачити.");
    }
}

// 10
class Animal {
    public String species;
    public String name;

    public void makeSound() {
        System.out.println(name + " видає звук!");
    }

    public void printInfo() {
        System.out.println("Вид: " + species + ", Кличка: " + name);
    }
}

// 11
class Counter {
    public int count;

    public void increment() {
        count++;
    }

    public void decrement() {
        count--;
    }

    public void reset() {
        count = 0;
    }

    public void printCount() {
        System.out.println("Лічильник: " + count);
    }
}

// 12
class TrafficLight {
    public String currentColor;

    public void changeColor(String newColor) {
        currentColor = newColor;
    }

    public void showSignal() {
        if ("Червоний".equals(currentColor)) {
            System.out.println("Стій!");
        } else if ("Жовтий".equals(currentColor)) {
            System.out.println("Увага!");
        } else if ("Зелений".equals(currentColor)) {
            System.out.println("Їдь!");
        }
    }
}

// 13
class Player {
    public String nickname;
    public int health = 100;

    public void takeDamage(int damage) {
        health -= damage;
        if (health <= 0) {
            health = 0;
            System.out.println(nickname + " загинув!");
        }
    }

    public void heal(int amount) {
        health += amount;
        if (health > 100) {
            health = 100;
        }
    }
}

// 14
class Lamp {
    public boolean isOn;

    public void turnOn() {
        isOn = true;
    }

    public void turnOff() {
        isOn = false;
    }

    public void toggle() {
        isOn = !isOn;
    }

    public void status() {
        System.out.println(isOn ? "Лампа світить" : "Лампа вимкнена");
    }
}

// 15
class Stopwatch {
    public int seconds;

    public void tick() {
        seconds++;
    }

    public void addSeconds(int s) {
        seconds += s;
    }

    public void displayTime() {
        int mins = seconds / 60;
        int secs = seconds % 60;
        System.out.printf("%02d:%02d%n", mins, secs);
    }
}

// 16
class Printer {
    public String model;
    public int paperCount;

    public void printDocument(String title, int pages) {
        if (pages <= paperCount) {
            paperCount -= pages;
            System.out.println("Надруковано '" + title + "' (" + pages + " стор.). Залишок паперу: " + paperCount);
        } else {
            System.out.println("Помилка: Недостатньо паперу в принтері " + model + "!");
        }
    }
}

// 17
class SimpleCalculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            System.out.println("Помилка: ділення на нуль!");
            return 0.0;
        }
        return (double) a / b;
    }
}

// 18
class Circle {
    public double radius;

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getCircumference() {
        return 2 * Math.PI * radius;
    }
}

// 19
class TemperatureConverter {
    public double celsiusToFahrenheit(double c) {
        return c * 1.8 + 32;
    }

    public double fahrenheitToCelsius(double f) {
        return (f - 32) / 1.8;
    }
}

// 20
class NumberChecker {
    public boolean isEven(int n) {
        return n % 2 == 0;
    }

    public boolean isPositive(int n) {
        return n > 0;
    }

    public boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}

// 21
class CurrencyExchange {
    public double usdRate;

    public double toUSD(double uah) {
        return uah / usdRate;
    }

    public double toUAH(double usd) {
        return usd * usdRate;
    }
}

// 22
class Employee {
    public String name;
    public double baseSalary;
    public double bonusPercentage;

    public double calculateTotalSalary() {
        return baseSalary * (1 + bonusPercentage / 100.0);
    }

    public double calculateTax() {
        return calculateTotalSalary() * 0.195;
    }
}

// 23
class TextFormatter {
    public String formatTitle(String text) {
        return "*** " + text.toUpperCase() + " ***";
    }

    public int countVowels(String text) {
        int count = 0;
        String vowels = "аоуеиіяюєїaeyuio";
        String lower = text.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            if (vowels.indexOf(lower.charAt(i)) != -1) {
                count++;
            }
        }
        return count;
    }
}

// 24
class Triangle {
    public double a;
    public double b;
    public double c;

    public boolean isValid() {
        return (a + b > c) && (a + c > b) && (b + c > a);
    }

    public double getPerimeter() {
        return a + b + c;
    }

    public double getArea() {
        if (!isValid()) {
            return 0.0;
        }
        double p = getPerimeter() / 2.0;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}

// 25
class SecretVault {
    private String secretCode = "Pass123";

    public boolean verifyCode(String attempt) {
        return secretCode.equals(attempt);
    }
}

// 26
class UserAccount {
    private String username;
    private String password;

    public void setCredentials(String u, String p) {
        this.username = u;
        this.password = p;
    }

    public boolean login(String enteredUser, String enteredPass) {
        return username != null && username.equals(enteredUser) && password != null && password.equals(enteredPass);
    }

    public void changePassword(String oldPass, String newPass) {
        if (password != null && password.equals(oldPass)) {
            this.password = newPass;
        }
    }
}

// 27
class BankAccount {
    private String accountNumber;
    private double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public double getBalance() {
        return balance;
    }
}

// 28
class Thermometer {
    private double temperature;

    public void setTemperature(double t) {
        if (t < -273.15) {
            System.out.println("Помилка: температура нижча за абсолютний нуль!");
            return;
        }
        this.temperature = t;
    }

    public double getTemperature() {
        return temperature;
    }
}

// 29
class CarSpeedometer {
    private int speed = 0;

    public void accelerate(int delta) {
        if (delta > 0) {
            speed = Math.min(240, speed + delta);
        }
    }

    public void brake(int delta) {
        if (delta > 0) {
            speed = Math.max(0, speed - delta);
        }
    }

    public int getSpeed() {
        return speed;
    }
}

// 30
class Person {
    private String name;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age >= 0 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Некоректний вік: " + age);
        }
    }

    public void printSummary() {
        System.out.println("Ім'я: " + name + ", Вік: " + age);
    }
}

// 31
class DiscountCard {
    private String ownerName;
    private double totalSpent;
    private int discountPercent = 1;

    public void addPurchase(double cost) {
        if (cost > 0) {
            totalSpent += cost;
            if (totalSpent >= 10000) {
                discountPercent = 10;
            } else if (totalSpent >= 5000) {
                discountPercent = 5;
            } else {
                discountPercent = 1;
            }
        }
    }

    public void printCardInfo() {
        System.out.println("Власник: " + ownerName + ", Витрачено: " + totalSpent + ", Знижка: " + discountPercent + "%");
    }
}

// 32
class SmartDoorLock {
    private int pinCode = 1234;
    private boolean isLocked = true;
    private int failedAttempts = 0;

    public void enterPin(int enteredPin) {
        if (failedAttempts >= 3) {
            System.out.println("СИСТЕМА ЗАБЛОКОВАНА! Викличте охорону.");
            return;
        }
        if (enteredPin == pinCode) {
            isLocked = false;
            failedAttempts = 0;
            System.out.println("Замок відчинено.");
        } else {
            failedAttempts++;
            System.out.println("Невірний PIN. Спроб помилок: " + failedAttempts);
            if (failedAttempts >= 3) {
                System.out.println("СИСТЕМА ЗАБЛОКОВАНА! Викличте охорону.");
            }
        }
    }
}

// 33
class GradeBook {
    private String studentName;
    private int[] grades;

    public void setData(String name, int[] g) {
        this.studentName = name;
        this.grades = g;
    }

    public double getAverage() {
        if (grades == null || grades.length == 0) {
            return 0.0;
        }
        int sum = 0;
        for (int g : grades) {
            sum += g;
        }
        return (double) sum / grades.length;
    }

    public int getHighestGrade() {
        int max = grades[0];
        for (int g : grades) {
            if (g > max) {
                max = g;
            }
        }
        return max;
    }

    public int getLowestGrade() {
        int min = grades[0];
        for (int g : grades) {
            if (g < min) {
                min = g;
            }
        }
        return min;
    }
}

// 34
class ArrayStats {
    private int[] numbers;

    public void setNumbers(int[] nums) {
        this.numbers = nums;
    }

    public int countEvens() {
        int count = 0;
        for (int n : numbers) {
            if (n % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    public int countOdds() {
        int count = 0;
        for (int n : numbers) {
            if (n % 2 != 0) {
                count++;
            }
        }
        return count;
    }

    public int calculateSum() {
        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        return sum;
    }
}

// 35
class ShoppingCart {
    private double[] itemPrices = new double[10];
    private int count = 0;

    public void addItem(double price) {
        if (count < itemPrices.length) {
            itemPrices[count] = price;
            count++;
        }
    }

    public double getTotalCost() {
        double total = 0.0;
        for (int i = 0; i < count; i++) {
            total += itemPrices[i];
        }
        return total;
    }

    public void applyDiscount(double percent) {
        double factor = 1.0 - (percent / 100.0);
        for (int i = 0; i < count; i++) {
            itemPrices[i] *= factor;
        }
    }
}

// 36
class TemperatureTracker {
    private double[] dailyTemps = new double[7];

    public void setTemps(double[] temps) {
        if (temps != null && temps.length == 7) {
            this.dailyTemps = temps;
        }
    }

    public int countDaysAbove(double threshold) {
        int days = 0;
        for (double t : dailyTemps) {
            if (t > threshold) {
                days++;
            }
        }
        return days;
    }

    public void printWeeklyReport() {
        double maxTemp = dailyTemps[0];
        int warmestDay = 1;
        for (int i = 0; i < dailyTemps.length; i++) {
            System.out.println("День " + (i + 1) + ": " + dailyTemps[i] + "°C");
            if (dailyTemps[i] > maxTemp) {
                maxTemp = dailyTemps[i];
                warmestDay = i + 1;
            }
        }
        System.out.println("Найтепліший день: День " + warmestDay + " (" + maxTemp + "°C)");
    }
}

// 37
class ArraySearcher {
    private int[] data;

    public void setData(int[] data) {
        this.data = data;
    }

    public boolean contains(int target) {
        return findIndex(target) != -1;
    }

    public int findIndex(int target) {
        if (data == null) {
            return -1;
        }
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                return i;
            }
        }
        return -1;
    }
}

// 38
class Vector3D {
    private double[] coords = new double[3];

    public void setCoords(double x, double y, double z) {
        coords[0] = x;
        coords[1] = y;
        coords[2] = z;
    }

    public double getMagnitude() {
        return Math.sqrt(coords[0] * coords[0] + coords[1] * coords[1] + coords[2] * coords[2]);
    }

    public void multiplyByScalar(double scalar) {
        for (int i = 0; i < coords.length; i++) {
            coords[i] *= scalar;
        }
    }

    public void printVector() {
        System.out.println("(" + coords[0] + ", " + coords[1] + ", " + coords[2] + ")");
    }
}

// 39
class Matrix2D {
    private int[][] grid;

    public void setGrid(int[][] grid) {
        this.grid = grid;
    }

    public void printMatrix() {
        for (int[] row : grid) {
            for (int val : row) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }
    }

    public int getTotalSum() {
        int sum = 0;
        for (int[] row : grid) {
            for (int val : row) {
                sum += val;
            }
        }
        return sum;
    }

    public int getRowSum(int rowIndex) {
        int sum = 0;
        for (int val : grid[rowIndex]) {
            sum += val;
        }
        return sum;
    }
}

// 40
class MatrixDiagonals {
    private int[][] matrix;

    public void setMatrix(int[][] matrix) {
        this.matrix = matrix;
    }

    public int getMainDiagonalSum() {
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            sum += matrix[i][i];
        }
        return sum;
    }

    public int getAntiDiagonalSum() {
        int sum = 0;
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            sum += matrix[i][n - 1 - i];
        }
        return sum;
    }

    public boolean isDiagonalSymmetric() {
        return getMainDiagonalSum() == getAntiDiagonalSum();
    }
}
```[cite: 7]