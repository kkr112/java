1. Array search (position and occurrence count)

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");

        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        System.out.print("Enter element to search: ");

        int key = sc.nextInt();

        int count = 0;

        for (int i = 0; i < n; i++) {

            if (a[i] == key) {

                System.out.println("Found at position: " + (i + 1));

                count++;

            }

        }

        if (count == 0) System.out.println("Not found");

        else System.out.println("Occurrences: " + count);

    }

}





2. 3x3 Matrix display, row sum and column sum

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] a = new int[3][3];

        System.out.println("Enter 3x3 matrix:");

        for (int i = 0; i < 3; i++)

            for (int j = 0; j < 3; j++) a[i][j] = sc.nextInt();



        System.out.println("Matrix:");

        for (int i = 0; i < 3; i++) {

            int rsum = 0;

            for (int j = 0; j < 3; j++) {

                System.out.print(a[i][j] + " ");

                rsum += a[i][j];

            }

            System.out.println(" | Row Sum = " + rsum);

        }

        for (int j = 0; j < 3; j++) {

            int csum = 0;

            for (int i = 0; i < 3; i++) csum += a[i][j];

            System.out.println("Col " + (j + 1) + " Sum = " + csum);

        }

    }

}





3. Perfect numbers in range (Command Line Arguments)

class Demo {

    public static void main(String[] args) {

        int start = Integer.parseInt(args[0]);

        int end = Integer.parseInt(args[1]);

        System.out.println("Perfect numbers:");

        for (int n = start; n <= end; n++) {

            int sum = 0;

            for (int i = 1; i < n; i++) {

                if (n % i == 0) sum += i;

            }

            if (sum == n && n != 0) System.out.print(n + " ");

        }

    }

}





4. Thread printing 1 to 10 with 500ms sleep

class Demo extends Thread {

    public void run() {

        for (int i = 1; i <= 10; i++) {

            System.out.println(getName() + " : " + i);

            try {

                Thread.sleep(500);

            } catch (Exception e) {}

        }

    }

    public static void main(String[] args) {

        Demo t = new Demo();

        t.start();

    }

}





5. Marks of 5 subjects, percentage and grade using if-else ladder

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int total = 0;

        System.out.println("Enter 5 subject marks:");

        for (int i = 0; i < 5; i++) total += sc.nextInt();

        double per = total / 5.0;

        System.out.println("Total: " + total + " Percentage: " + per);

        if (per >= 75) System.out.println("Grade: A");

        else if (per >= 60) System.out.println("Grade: B");

        else if (per >= 40) System.out.println("Grade: C");

        else System.out.println("Fail");

    }

}





6. Maximum and minimum of 5 array elements

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        System.out.println("Enter 5 elements:");

        for (int i = 0; i < 5; i++) a[i] = sc.nextInt();

        int max = a[0], min = a[0];

        for (int i = 1; i < 5; i++) {

            if (a[i] > max) max = a[i];

            if (a[i] < min) min = a[i];

        }

        System.out.println("Max: " + max + " Min: " + min);

    }

}





7. Factorial using for loop and sum of digits using while loop

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");

        int n = sc.nextInt();

        int fact = 1;

        for (int i = 1; i <= n; i++) fact *= i;

        int sum = 0, temp = n;

        while (temp > 0) {

            sum += temp % 10;

            temp /= 10;

        }

        System.out.println("Factorial: " + fact);

        System.out.println("Sum of digits: " + sum);

    }

}





8. Array sum, average, even count and odd count

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");

        int n = sc.nextInt();

        int[] a = new int[n];

        int sum = 0, even = 0, odd = 0;

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {

            a[i] = sc.nextInt();

            sum += a[i];

            if (a[i] % 2 == 0) even++;

            else odd++;

        }

        System.out.println("Sum: " + sum);

        System.out.println("Average: " + (double) sum / n);

        System.out.println("Even: " + even + " Odd: " + odd);

    }

}





9. AWT Label, TextField and Button ("Hello, aatif")

import java.awt.*;

import java.awt.event.*;



class Demo extends Frame implements ActionListener {

    TextField tf;

    Label out;

    Demo() {

        setLayout(new FlowLayout());

        add(new Label("aatif:"));

        tf = new TextField("aatif", 15);

        Button b = new Button("Greet");

        out = new Label("                    ");

        add(tf); add(b); add(out);

        b.addActionListener(this);

        setSize(300, 200);

        setVisible(true);

    }

    public void actionPerformed(ActionEvent e) {

        out.setText("Hello, " + tf.getText());

    }

    public static void main(String[] args) {

        new Demo();

    }

}





10. String palindrome (ignore case) and character occurrences

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");

        String s = sc.nextLine();

        String rev = new StringBuilder(s).reverse().toString();

        if (s.equalsIgnoreCase(rev)) System.out.println("Palindrome");

        else System.out.println("Not Palindrome");



        System.out.print("Enter character: ");

        char ch = sc.next().charAt(0);

        int count = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == ch) count++;

        }

        System.out.println("Occurrences: " + count);

    }

}





11. Box constructors (default, parameterized, copy) and volume (Single class Demo)

class Demo {

    double l, w, h;

    Demo() { l = w = h = 1; }

    Demo(double a, double b, double c) { l = a; w = b; h = c; }

    Demo(Demo box) { l = box.l; w = box.w; h = box.h; }

    double volume() { return l * w * h; }



    public static void main(String[] args) {

        Demo b1 = new Demo();

        Demo b2 = new Demo(2, 3, 4);

        Demo b3 = new Demo(b2);

        System.out.println("Volume 1: " + b1.volume());

        System.out.println("Volume 2: " + b2.volume());

        System.out.println("Volume 3: " + b3.volume());

    }

}





12. Multiple catch blocks (ArrayIndexOutOfBoundsException, NumberFormatException)

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = {10, 20, 30, 40, 50};

        try {

            System.out.print("Enter index: ");

            int idx = sc.nextInt();

            System.out.println("Element: " + a[idx]);

            System.out.print("Enter number string: ");

            String s = sc.next();

            int num = Integer.parseInt(s);

            System.out.println("Parsed: " + num);

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Invalid array index!");

        } catch (NumberFormatException e) {

            System.out.println("Invalid number format!");

        }

    }

}





13. AWT BorderLayout with 5 buttons updating Frame title

import java.awt.*;

import java.awt.event.*;



class Demo extends Frame implements ActionListener {

    Demo() {

        setLayout(new BorderLayout());

        String[] dirs = {"North", "South", "East", "West", "Center"};

        for (String d : dirs) {

            Button b = new Button(d);

            b.addActionListener(this);

            add(b, d);

        }

        setSize(300, 200);

        setVisible(true);

    }

    public void actionPerformed(ActionEvent e) {

        setTitle(e.getActionCommand());

    }

    public static void main(String[] args) {

        new Demo();

    }

}





14. String immutability vs StringBuffer mutability

class Demo {

    public static void main(String[] args) {

        String s = "Hello";

        s.concat(" World");

        System.out.println("String after concat: " + s);



        StringBuffer sb = new StringBuffer("Hello");

        sb.append(" World");

        System.out.println("Append: " + sb);

        sb.insert(5, " Java");

        System.out.println("Insert: " + sb);

        sb.reverse();

        System.out.println("Reverse: " + sb);

        sb.delete(0, 5);

        System.out.println("Delete: " + sb);

    }

}





15. Menu-driven switch-case (Even/Odd, Largest of 3, Leap Year, Exit)

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int ch;

        do {

            System.out.println("\n1.Even/Odd 2.Largest of 3 3.Leap Year 4.Exit");

            ch = sc.nextInt();

            switch (ch) {

                case 1:

                    int n = sc.nextInt();

                    System.out.println(n % 2 == 0 ? "Even" : "Odd");

                    break;

                case 2:

                    int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();

                    int max = (a > b && a > c) ? a : (b > c ? b : c);

                    System.out.println("Largest: " + max);

                    break;

                case 3:

                    int y = sc.nextInt();

                    boolean leap = (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);

                    System.out.println(leap ? "Leap Year" : "Not Leap Year");

                    break;

            }

        } while (ch != 4);

    }

}





16. Armstrong number check

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");

        int n = sc.nextInt(), temp = n, sum = 0;

        while (temp > 0) {

            int d = temp % 10;

            sum += d * d * d;

            temp /= 10;

        }

        System.out.println(sum == n ? "Armstrong" : "Not Armstrong");

    }

}





17. Method overloading area() for Circle, Rectangle, Triangle

class Demo {

    static double area(double r) { return 3.14 * r * r; }

    static double area(double l, double b) { return l * b; }

    static double area(int b, int h) { return 0.5 * b * h; }



    public static void main(String[] args) {

        System.out.println("Circle: " + area(5.0));

        System.out.println("Rectangle: " + area(4.0, 6.0));

        System.out.println("Triangle: " + area(4, 5));

    }

}





18. Division with ArithmeticException try-catch-finally

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            int a = sc.nextInt(), b = sc.nextInt();

            System.out.println("Division: " + (a / b));

        } catch (ArithmeticException e) {

            System.out.println("Cannot divide by zero!");

        } finally {

            System.out.println("Finally block executed.");

        }

    }

}





19. Reverse number and check palindrome

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(), temp = n, rev = 0;

        while (temp > 0) {

            rev = rev * 10 + temp % 10;

            temp /= 10;

        }

        System.out.println("Reverse: " + rev);

        System.out.println(rev == n ? "Palindrome" : "Not Palindrome");

    }

}





20. Sentence word count and longest word using split()

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter sentence:");

        String[] words = sc.nextLine().split(" ");

        String longest = "";

        for (String w : words) {

            if (w.length() > longest.length()) longest = w;

        }

        System.out.println("Word count: " + words.length);

        System.out.println("Longest word: " + longest);

    }

}





21. Book getters and setters using this (Single class Demo)

class Demo {

    private int id;

    private String title;

    private double price;



    void setDetails(int id, String title, double price) {

        this.id = id;

        this.title = title;

        this.price = price;

    }

    int getId() { return id; }

    String getTitle() { return title; }

    double getPrice() { return price; }



    public static void main(String[] args) {

        Demo b = new Demo();

        b.setDetails(17, "Java Basics", 450.0);

        System.out.println(b.getId() + " " + b.getTitle() + " " + b.getPrice());

    }

}





22. Reverse array and copy into another array

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] a = new int[n], b = new int[n];

        for (int i = 0; i < n; i++) a[i] = sc.nextInt();



        System.out.print("Reverse: ");

        for (int i = n - 1; i >= 0; i--) System.out.print(a[i] + " ");



        for (int i = 0; i < n; i++) b[i] = a[i];

        System.out.print("\nCopied: ");

        for (int i = 0; i < n; i++) System.out.print(b[i] + " ");

    }

}





23. First n Fibonacci numbers (Command Line Arguments)

class Demo {

    public static void main(String[] args) {

        int n = Integer.parseInt(args[0]);

        int a = 0, b = 1;

        for (int i = 1; i <= n; i++) {

            System.out.print(a + " ");

            int c = a + b;

            a = b;

            b = c;

        }

    }

}





24. AWT Even or Odd checker

import java.awt.*;

import java.awt.event.*;



class Demo extends Frame implements ActionListener {

    TextField tf;

    Label out;

    Demo() {

        setLayout(new FlowLayout());

        tf = new TextField(10);

        Button b = new Button("Check");

        out = new Label("              ");

        add(tf); add(b); add(out);

        b.addActionListener(this);

        setSize(300, 150);

        setVisible(true);

    }

    public void actionPerformed(ActionEvent e) {

        int n = Integer.parseInt(tf.getText());

        out.setText(n % 2 == 0 ? "Even" : "Odd");

    }

    public static void main(String[] args) {

        new Demo();

    }

}





25. String methods demonstration

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();

        String s2 = sc.nextLine();

        System.out.println("equals: " + s1.equals(s2));

        System.out.println("equalsIgnoreCase: " + s1.equalsIgnoreCase(s2));

        System.out.println("compareTo: " + s1.compareTo(s2));

        System.out.println("startsWith: " + s1.startsWith("A"));

        System.out.println("endsWith: " + s1.endsWith("z"));

        System.out.println("indexOf: " + s1.indexOf('a'));

        System.out.println("charAt(0): " + s1.charAt(0));

        System.out.println("substring(1): " + s1.substring(1));

        System.out.println("replace: " + s1.replace('a', 'x'));

    }

}





26. Account deposit, withdraw and show balance (Single class Demo)

import java.util.*;



class Demo {

    int accNo;

    String type, aatif;

    double bal;



    void deposit(double amt) { bal += amt; }

    void withdraw(double amt) { if (amt <= bal) bal -= amt; }

    void show() { System.out.println(accNo + " " + aatif + " " + type + " Balance: " + bal); }



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Demo a = new Demo();

        a.accNo = sc.nextInt();

        a.type = sc.next();

        a.aatif = sc.next();

        a.bal = sc.nextDouble();

        a.deposit(500);

        a.withdraw(200);

        a.show();

    }

}





27. AWT Red and Blue background buttons with WindowListener

import java.awt.*;

import java.awt.event.*;



class Demo extends Frame implements ActionListener {

    Demo() {

        setLayout(new FlowLayout());

        Button r = new Button("Red");

        Button b = new Button("Blue");

        add(r); add(b);

        r.addActionListener(this);

        b.addActionListener(this);

        addWindowListener(new WindowAdapter() {

            public void windowClosing(WindowEvent e) { dispose(); }

        });

        setSize(300, 200);

        setVisible(true);

    }

    public void actionPerformed(ActionEvent e) {

        if (e.getActionCommand().equals("Red")) setBackground(Color.RED);

        else setBackground(Color.BLUE);

    }

    public static void main(String[] args) {

        new Demo();

    }

}





28. Rectangle constructors using this and this() (Single class Demo)

class Demo {

    int l, w;

    Demo() { this(5, 10); }

    Demo(int l, int w) { this.l = l; this.w = w; }

    int area() { return l * w; }



    public static void main(String[] args) {

        Demo r1 = new Demo();

        Demo r2 = new Demo(4, 6);

        System.out.println("Area 1: " + r1.area());

        System.out.println("Area 2: " + r2.area());

    }

}





29. Prime number check

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(), flag = 0;

        if (n <= 1) flag = 1;

        for (int i = 2; i <= n / 2; i++) {

            if (n % i == 0) { flag = 1; break; }

        }

        System.out.println(flag == 0 ? "Prime" : "Not Prime");

    }

}





30. String reverse, vowels, consonants, uppercase and lowercase

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        String rev = new StringBuilder(s).reverse().toString();

        int v = 0, c = 0;

        String low = s.toLowerCase();

        for (int i = 0; i < low.length(); i++) {

            char ch = low.charAt(i);

            if (ch >= 'a' && ch <= 'z') {

                if ("aeiou".indexOf(ch) != -1) v++;

                else c++;

            }

        }

        System.out.println("Reverse: " + rev);

        System.out.println("Vowels: " + v + " Consonants: " + c);

        System.out.println("Upper: " + s.toUpperCase());

        System.out.println("Lower: " + low);

    }

}





==================================================

SECTION 2 (20 MARKS) - PROGRAMS 1 TO 30

==================================================



1. User-defined exception InvalidAgeException

import java.util.*;



class Demo extends Exception {

    Demo(String s) { super(s); }



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");

        int age = sc.nextInt();

        try {

            if (age < 18) throw new Demo("Not eligible to vote");

            System.out.println("Eligible to vote");

        } catch (Demo e) {

            System.out.println("Exception: " + e.getMessage());

        }

    }

}





2. Three threads with sleep(), priorities and join()

class Demo extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(getName() + " - Message " + i);

            try { Thread.sleep(200); } catch (Exception e) {}

        }

    }



    public static void main(String[] args) throws Exception {

        Demo t1 = new Demo();

        Demo t2 = new Demo();

        Demo t3 = new Demo();

        t1.setPriority(Thread.MIN_PRIORITY);

        t2.setPriority(Thread.NORM_PRIORITY);

        t3.setPriority(Thread.MAX_PRIORITY);

        t1.start(); t2.start(); t3.start();

        t1.join(); t2.join(); t3.join();

        System.out.println("Main thread finished");

    }

}





3. AWT List (multiple selection), Show button and TextArea

import java.awt.*;

import java.awt.event.*;



class Demo extends Frame implements ActionListener {

    java.awt.List list;

    TextArea ta;



    Demo() {

        setLayout(new FlowLayout());

        list = new java.awt.List(4, true);

        list.add("Java"); list.add("Python"); list.add("DSA"); list.add("DBMS");

        Button b = new Button("Show");

        ta = new TextArea(5, 20);

        add(list); add(b); add(ta);

        b.addActionListener(this);

        setSize(300, 250);

        setVisible(true);

    }



    public void actionPerformed(ActionEvent e) {

        ta.setText("");

        for (String s : list.getSelectedItems()) ta.append(s + "\n");

    }



    public static void main(String[] args) { new Demo(); }

}





4. Count uppercase, lowercase, digits, spaces and replace vowels with '*'

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int u = 0, l = 0, d = 0, sp = 0;

        for (char c : s.toCharArray()) {

            if (Character.isUpperCase(c)) u++;

            else if (Character.isLowerCase(c)) l++;

            else if (Character.isDigit(c)) d++;

            else if (c == ' ') sp++;

        }

        String rep = s.replaceAll("[AEIOUaeiou]", "*");

        System.out.println("Upper: " + u + " Lower: " + l + " Digits: " + d + " Spaces: " + sp);

        System.out.println("Replaced: " + rep);

    }

}





5. Multilevel inheritance (Person -> Employee -> Manager using super)

class Person {

    String aatif; int age;

    Person(String aatif, int age) { this.aatif = aatif; this.age = age; }

}



class Employee extends Person {

    int id; double sal;

    Employee(String aatif, int age, int id, double sal) {

        super(aatif, age);

        this.id = id; this.sal = sal;

    }

}



class Demo extends Employee {

    String dept; double inc;

    Demo(String aatif, int age, int id, double sal, String dept, double inc) {

        super(aatif, age, id, sal);

        this.dept = dept; this.inc = inc;

    }



    void display() {

        System.out.println(aatif + " " + age + " " + id + " " + sal + " " + dept + " " + inc);

    }



    public static void main(String[] args) {

        Demo m = new Demo("aatif", 30, 17, 50000, "IT", 5000);

        m.display();

    }

}





6. Hierarchical inheritance (Person -> Student and Faculty overriding display)

class Person {

    int id; String aatif;

    Person(int id, String aatif) { this.id = id; this.aatif = aatif; }

    void display() { System.out.println(id + " " + aatif); }

}



class Student extends Person {

    String course; double fees;

    Student(int id, String aatif, String course, double fees) {

        super(id, aatif);

        this.course = course; this.fees = fees;

    }

    void display() { System.out.println(id + " " + aatif + " " + course + " " + fees); }

}



class Demo extends Person {

    String sub; int exp;

    Demo(int id, String aatif, String sub, int exp) {

        super(id, aatif);

        this.sub = sub; this.exp = exp;

    }

    void display() { System.out.println(id + " " + aatif + " " + sub + " " + exp); }



    public static void main(String[] args) {

        Student s = new Student(17, "aatif", "MCA", 45000);

        Demo f = new Demo(17, "aatif", "Java", 10);

        s.display();

        f.display();

    }

}





7. AWT MouseListener and KeyListener

import java.awt.*;

import java.awt.event.*;



class Demo extends Frame implements MouseListener, KeyListener {

    Label mLbl = new Label("Mouse: None        ");

    Label kLbl = new Label("Key: None          ");



    Demo() {

        setLayout(new FlowLayout());

        add(mLbl); add(kLbl);

        addMouseListener(this);

        addKeyListener(this);

        setSize(300, 200);

        setVisible(true);

    }



    public void mouseClicked(MouseEvent e) { mLbl.setText("Mouse: Clicked"); }

    public void mouseEntered(MouseEvent e) { mLbl.setText("Mouse: Entered"); }

    public void mouseExited(MouseEvent e) { mLbl.setText("Mouse: Exited"); }

    public void mousePressed(MouseEvent e) {}

    public void mouseReleased(MouseEvent e) {}



    public void keyTyped(KeyEvent e) { kLbl.setText("Key: " + e.getKeyChar()); }

    public void keyPressed(KeyEvent e) {}

    public void keyReleased(KeyEvent e) {}



    public static void main(String[] args) { new Demo(); }

}





8. Runtime method overriding (Animal -> Dog, Cat, Cow)

class Animal {

    void sound() { System.out.println("Animal sound"); }

}

class Dog extends Animal {

    void sound() { System.out.println("Dog barks"); }

}

class Cat extends Animal {

    void sound() { System.out.println("Cat meows"); }

}

class Demo extends Animal {

    void sound() { System.out.println("Cow moos"); }



    public static void main(String[] args) {

        Animal a;

        a = new Dog(); a.sound();

        a = new Cat(); a.sound();

        a = new Demo(); a.sound();

    }

}





9. Separate try-catch blocks for 4 exceptions + common finally

class Demo {

    public static void main(String[] args) {

        try {

            try { int x = 10 / 0; } catch (ArithmeticException e) { System.out.println("ArithmeticException"); }

            try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("NullPointerException"); }

            try { "abc".charAt(5); } catch (StringIndexOutOfBoundsException e) { System.out.println("StringIndexOutOfBoundsException"); }

            try { int[] a = new int[2]; a[5] = 1; } catch (ArrayIndexOutOfBoundsException e) { System.out.println("ArrayIndexOutOfBoundsException"); }

        } finally {

            System.out.println("Common finally block executed.");

        }

    }

}





10. AWT Counter (Increment, Decrement, Reset)

import java.awt.*;

import java.awt.event.*;



class Demo extends Frame implements ActionListener {

    int count = 0;

    Label lbl = new Label("0    ");



    Demo() {

        setLayout(new FlowLayout());

        Button b1 = new Button("Increment");

        Button b2 = new Button("Decrement");

        Button b3 = new Button("Reset");

        add(lbl); add(b1); add(b2); add(b3);

        b1.addActionListener(this);

        b2.addActionListener(this);

        b3.addActionListener(this);

        setSize(300, 150);

        setVisible(true);

    }



    public void actionPerformed(ActionEvent e) {

        String cmd = e.getActionCommand();

        if (cmd.equals("Increment")) count++;

        else if (cmd.equals("Decrement")) count--;

        else count = 0;

        lbl.setText(String.valueOf(count));

    }



    public static void main(String[] args) { new Demo(); }

}





11. Threading using Thread class and Runnable interface

class Demo extends Thread implements Runnable {

    public void run() {

        System.out.println("Running: " + Thread.currentThread().getName());

    }



    public static void main(String[] args) {

        Demo t1 = new Demo();

        t1.start();



        Demo obj = new Demo();

        Thread t2 = new Thread(obj);

        t2.start();

    }

}





12. Method overloading max() and display()

class Demo {

    static int max(int a, int b) { return a > b ? a : b; }

    static int max(int a, int b, int c) { return max(max(a, b), c); }

    static double max(double a, double b) { return a > b ? a : b; }



    static void display(int a) { System.out.println("Int: " + a); }

    static void display(String s) { System.out.println("String: " + s); }

    static void display(int[] a) {

        for (int x : a) System.out.print(x + " ");

        System.out.println();

    }



    public static void main(String[] args) {

        System.out.println(max(10, 20));

        System.out.println(max(10, 30, 20));

        System.out.println(max(5.5, 2.3));

        display(100);

        display("Hello");

        display(new int[]{1, 2, 3});

    }

}





13. Addition of two 3x3 matrices

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] a = new int[3][3], b = new int[3][3], c = new int[3][3];

        System.out.println("Enter Matrix 1:");

        for (int i = 0; i < 3; i++)

            for (int j = 0; j < 3; j++) a[i][j] = sc.nextInt();



        System.out.println("Enter Matrix 2:");

        for (int i = 0; i < 3; i++)

            for (int j = 0; j < 3; j++) b[i][j] = sc.nextInt();



        System.out.println("Sum Matrix:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                c[i][j] = a[i][j] + b[i][j];

                System.out.print(c[i][j] + " ");

            }

            System.out.println();

        }

    }

}





14. AWT Calculator (+, -, *, /)

import java.awt.*;

import java.awt.event.*;



class Demo extends Frame implements ActionListener {

    TextField t1 = new TextField(8), t2 = new TextField(8), res = new TextField(10);



    Demo() {

        setLayout(new FlowLayout());

        add(t1); add(t2);

        String[] ops = {"+", "-", "*", "/"};

        for (String op : ops) {

            Button b = new Button(op);

            b.addActionListener(this);

            add(b);

        }

        add(res);

        setSize(300, 200);

        setVisible(true);

    }



    public void actionPerformed(ActionEvent e) {

        double a = Double.parseDouble(t1.getText());

        double b = Double.parseDouble(t2.getText());

        String op = e.getActionCommand();

        if (op.equals("+")) res.setText("" + (a + b));

        else if (op.equals("-")) res.setText("" + (a - b));

        else if (op.equals("*")) res.setText("" + (a * b));

        else res.setText("" + (a / b));

    }



    public static void main(String[] args) { new Demo(); }

}





15. Package shapes (Circle and Rectangle)

package shapes;

public class Circle {

    public double area(double r) { return 3.14 * r * r; }

    public double circum(double r) { return 2 * 3.14 * r; }

}



package shapes;

public class Rectangle {

    public double area(double l, double b) { return l * b; }

    public double perim(double l, double b) { return 2 * (l + b); }

}



import shapes.*;

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Circle c = new Circle();

        Rectangle r = new Rectangle();

        double rad = sc.nextDouble();

        double len = sc.nextDouble(), wid = sc.nextDouble();

        System.out.println("Circle Area: " + c.area(rad) + " Circum: " + c.circum(rad));

        System.out.println("Rect Area: " + r.area(len, wid) + " Perim: " + r.perim(len, wid));

    }

}





16. AWT MenuBar (File: New, Open, Exit | Edit: Cut, Copy, Paste)

import java.awt.*;

import java.awt.event.*;



class Demo extends Frame implements ActionListener {

    Label lbl = new Label("Selected: None      ");



    Demo() {

        setLayout(new FlowLayout());

        MenuBar mb = new MenuBar();

        Menu file = new Menu("File");

        Menu edit = new Menu("Edit");

        String[] items = {"New", "Open", "Exit", "Cut", "Copy", "Paste"};

        for (int i = 0; i < items.length; i++) {

            MenuItem mi = new MenuItem(items[i]);

            mi.addActionListener(this);

            if (i < 3) file.add(mi);

            else edit.add(mi);

        }

        mb.add(file); mb.add(edit);

        setMenuBar(mb);

        add(lbl);

        setSize(300, 200);

        setVisible(true);

    }



    public void actionPerformed(ActionEvent e) {

        if (e.getActionCommand().equals("Exit")) dispose();

        else lbl.setText("Selected: " + e.getActionCommand());

    }



    public static void main(String[] args) { new Demo(); }

}





17. Arrays utility methods

import java.util.*;



class Demo {

    public static void main(String[] args) {

        int[] a = {40, 10, 30, 20};

        System.out.println("toString: " + Arrays.toString(a));

        Arrays.sort(a);

        System.out.println("sort: " + Arrays.toString(a));

        System.out.println("binarySearch(30): " + Arrays.binarySearch(a, 30));

        int[] b = Arrays.copyOf(a, 4);

        System.out.println("equals: " + Arrays.equals(a, b));

        int[] c = Arrays.copyOfRange(a, 1, 3);

        System.out.println("copyOfRange: " + Arrays.toString(c));

        Arrays.fill(c, 99);

        System.out.println("fill: " + Arrays.toString(c));

    }

}





18. Bank getRateOfInterest() overriding with superclass reference & super

class Bank {

    double getRateOfInterest() { return 5.0; }

}

class SBI extends Bank {

    double getRateOfInterest() { return super.getRateOfInterest() + 1.5; }

}

class ICICI extends Bank {

    double getRateOfInterest() { return 7.0; }

}

class Demo extends Bank {

    double getRateOfInterest() { return 7.5; }



    public static void main(String[] args) {

        Bank b;

        b = new SBI(); System.out.println("SBI: " + b.getRateOfInterest());

        b = new ICICI(); System.out.println("ICICI: " + b.getRateOfInterest());

        b = new Demo(); System.out.println("HDFC: " + b.getRateOfInterest());

    }

}





19. Mobile search by name and search by number (Method Overloading)

class Demo {

    String aatif, num;

    double cost;

    Demo(String aatif, String num, double cost) {

        this.aatif = aatif; this.num = num; this.cost = cost;

    }



    static void search(Demo[] m, String cname) {

        for (Demo x : m)

            if (x.aatif.equalsIgnoreCase(cname)) System.out.println("Number: " + x.num);

    }



    static void search(String phone, Demo[] m) {

        for (Demo x : m)

            if (x.num.equals(phone)) System.out.println("aatif: " + x.aatif);

    }



    public static void main(String[] args) {

        Demo[] m = {

            new Demo("Samsung", "9876543210", 20000),

            new Demo("Apple", "9123456789", 70000)

        };

        search(m, "Samsung");

        search("9123456789", m);

    }

}





20. throws negative exception & nested try-catch-finally execution order

class Demo extends Exception {

    Demo(String s) { super(s); }



    static void check(int n) throws Demo {

        if (n < 0) throw new Demo("Negative number not allowed");

    }



    public static void main(String[] args) {

        try {

            System.out.println("Outer try");

            try {

                System.out.println("Inner try");

                int a = 10 / 0;

            } catch (ArithmeticException e) {

                System.out.println("Inner catch: Divide by zero");

            } finally {

                System.out.println("Inner finally");

            }

            check(-5);

        } catch (Demo e) {

            System.out.println("Outer catch: " + e.getMessage());

        } finally {

            System.out.println("Outer finally");

        }

    }

}





21. String array: Uppercase, longest, search, count starting letter

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        String[] aatifs = new String[n];

        for (int i = 0; i < n; i++) aatifs[i] = sc.next();



        String longest = "";

        System.out.println("Uppercase:");

        for (String s : aatifs) {

            System.out.println(s.toUpperCase());

            if (s.length() > longest.length()) longest = s;

        }

        System.out.println("Longest: " + longest);



        String key = sc.next();

        boolean found = false;

        for (String s : aatifs) if (s.equals(key)) found = true;

        System.out.println(found ? "Found" : "Not Found");



        char ch = sc.next().charAt(0);

        int count = 0;

        for (String s : aatifs) if (s.charAt(0) == ch) count++;

        System.out.println("Count starting with " + ch + ": " + count);

    }

}





22. Array of Student objects (highest marks and average marks)

import java.util.*;



class Demo {

    int rollno17; String aatif; double marks;

    Demo(int r, String n, double m) { rollno17 = r; aatif = n; marks = m; }



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Demo[] s = new Demo[n];

        double total = 0;

        for (int i = 0; i < n; i++) {

            s[i] = new Demo(sc.nextInt(), sc.next(), sc.nextDouble());

            total += s[i].marks;

        }

        Demo top = s[0];

        for (Demo x : s) {

            System.out.println(x.rollno17 + " " + x.aatif + " " + x.marks);

            if (x.marks > top.marks) top = x;

        }

        System.out.println("Highest: " + top.aatif + " (" + top.marks + ")");

        System.out.println("Average: " + (total / n));

    }

}





23. CheckingAccount withdraw() throwing InsufficientFundsException

class Demo extends Exception {

    double bal = 1000;

    Demo(String s) { super(s); }



    void withdraw(double amt) throws Demo {

        if (amt > bal) throw new Demo("Insufficient Funds!");

        bal -= amt;

        System.out.println("Remaining Balance: " + bal);

    }



    public static void main(String[] args) {

        Demo acc = new Demo("");

        try {

            acc.withdraw(1500);

        } catch (Demo e) {

            System.out.println(e.getMessage());

        }

    }

}





24. Array of Employee objects with Gross Salary (40% DA + 20% HRA)

import java.util.*;



class Demo {

    private int id;

    private String aatif;

    private double basic;



    Demo(int id, String aatif, double basic) {

        this.id = id; this.aatif = aatif; this.basic = basic;

    }



    double gross() { return basic + (0.40 * basic) + (0.20 * basic); }



    void display() { System.out.println(id + " " + aatif + " Gross: " + gross()); }



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Demo[] emp = new Demo[n];

        for (int i = 0; i < n; i++)

            emp[i] = new Demo(sc.nextInt(), sc.next(), sc.nextDouble());

        for (Demo e : emp) e.display();

    }

}





25. Two threads printing Even and Odd (1 to 20) with sleep() and join()

class Demo extends Thread {

    boolean isEven;

    Demo(boolean isEven) { this.isEven = isEven; }



    public void run() {

        System.out.println(getName() + " Priority: " + getPriority());

        for (int i = 1; i <= 20; i++) {

            if (isEven && i % 2 == 0) System.out.println("Even: " + i);

            if (!isEven && i % 2 != 0) System.out.println("Odd: " + i);

            try { Thread.sleep(100); } catch (Exception e) {}

        }

    }



    public static void main(String[] args) throws Exception {

        Demo t1 = new Demo(true);

        Demo t2 = new Demo(false);

        t1.start(); t2.start();

        t1.join(); t2.join();

    }

}





26. 2D Array: 4 students x 3 subjects (Total, Average, Subject Highest)

import java.util.*;



class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] m = new int[4][3];

        for (int i = 0; i < 4; i++)

            for (int j = 0; j < 3; j++) m[i][j] = sc.nextInt();



        for (int i = 0; i < 4; i++) {

            int sum = 0;

            for (int j = 0; j < 3; j++) sum += m[i][j];

            System.out.println("Student " + (i + 1) + " Total: " + sum + " Avg: " + (sum / 3.0));

        }



        for (int j = 0; j < 3; j++) {

            int max = m[0][j];

            for (int i = 1; i < 4; i++) if (m[i][j] > max) max = m[i][j];

            System.out.println("Subject " + (j + 1) + " Highest: " + max);

        }

    }

}





27. Two packages (emp.Employee and mgr.Manager) imported in Demo

package emp;

public class Employee {

    public int empNo;

    public String aatif;

    public double salary;

    public Employee(int empNo, String aatif, double salary) {

        this.empNo = empNo; this.aatif = aatif; this.salary = salary;

    }

}



package mgr;

import emp.Employee;

public class Manager extends Employee {

    public String dept;

    public double incentive;

    public Manager(int empNo, String aatif, double salary, String dept, double incentive) {

        super(empNo, aatif, salary);

        this.dept = dept; this.incentive = incentive;

    }

}



import emp.*;

import mgr.*;



class Demo {

    public static void main(String[] args) {

        Manager m = new Manager(17, "aatif", 60000, "Sales", 10000);

        System.out.println(m.empNo + " " + m.aatif + " " + m.dept + " Gross: " + (m.salary + m.incentive));

    }

}





28. AWT Registration Form (TextField, CheckboxGroup, Checkboxes, Choice, TextArea)

import java.awt.*;

import java.awt.event.*;



class Demo extends Frame implements ActionListener {

    TextField aatif = new TextField("aatif", 15);

    CheckboxGroup cg = new CheckboxGroup();

    Checkbox male = new Checkbox("Male", cg, true);

    Checkbox female = new Checkbox("Female", cg, false);

    Checkbox h1 = new Checkbox("Reading");

    Checkbox h2 = new Checkbox("Coding");

    Choice course = new Choice();

    TextArea out = new TextArea(6, 25);



    Demo() {

        setLayout(new FlowLayout());

        course.add("MCA"); course.add("MBA"); course.add("MSc");

        Button sub = new Button("Submit");

        add(new Label("aatif:")); add(aatif);

        add(male); add(female);

        add(h1); add(h2);

        add(course); add(sub); add(out);

        sub.addActionListener(this);

        setSize(320, 320);

        setVisible(true);

    }



    public void actionPerformed(ActionEvent e) {

        String hobbies = (h1.getState() ? "Reading " : "") + (h2.getState() ? "Coding" : "");

        out.setText("aatif: " + aatif.getText() + "\nGender: " + cg.getSelectedCheckbox().getLabel()

            + "\nHobbies: " + hobbies + "\nCourse: " + course.getSelectedItem());

    }



    public static void main(String[] args) { new Demo(); }

}





29. Package for Book details imported in Demo

package bookpkg;

public class Book {

    public String aatif, author;

    public double price;

    public Book(String aatif, double price, String author) {

        this.aatif = aatif; this.price = price; this.author = author;

    }

    public void show() { System.out.println(aatif + " by " + author + " - Rs." + price); }

}



import bookpkg.Book;



class Demo {

    public static void main(String[] args) {

        Book b = new Book("Complete Reference Java", 850, "Herbert Schildt");

        b.show();

    }

}





30. Vehicle -> Car overriding display() with super and super()

class Vehicle {

    String company; int speed;

    Vehicle(String company, int speed) { this.company = company; this.speed = speed; }

    void display() { System.out.print("Company: " + company + " Speed: " + speed); }

}



class Demo extends Vehicle {

    int doors;

    Demo(String company, int speed, int doors) {

        super(company, speed);

        this.doors = doors;

    }

    void display() {

        super.display();

        System.out.println(" Doors: " + doors);

    }



    public static void main(String[] args) {

        Demo c1 = new Demo("Tata", 160, 4);

        Demo c2 = new Demo("Mahindra", 180, 5);

        c1.display();

        c2.display();

    }

}
