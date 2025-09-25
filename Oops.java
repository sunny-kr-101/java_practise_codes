
public class Oops {

    public static void main(String[] args) {

        Test t= new Test();
t.set_mark(960);
System.out.println(t.marks);


        // Pen p1 = new Pen();// created a pen object called p1
        // p1.setColor("blue");
        // System.out.println(p1.getColor());
        // p1.setTip(10);
        // System.out.println(p1.getTip());
        // p1.setColor("yellow");
        // p1.setColor("yellow");
        // System.out.println(p1.getColor())

        // Student s1 = new Student();
        // s1.name="sunny";
        // s1.rollno=12;

        // System.out.println(s1.name);
        // System.out.println(s1.rollno);
        // Student s2 = new Student();
        // System.out.println(s2.name);//null

        // Junior j1= new Junior();
        // System.out.println(j1.name);
        // j1.sum();
        // Child c1 = new Child();
        // System.out.println(c1.name);
        // System.out.println(c1.subject);

        // Student s2 = new Student(s1);
        // s1.name="kumar";
        // System.out.println(s2.name);

        // System.out.println(s2.rollno);

        // BackAccount myAccount= new BackAccount();
        // myAccount.userName="sunny";
        // System.out.println(myAccount.userName);
        // myAccount.setpass("sunny2");

        // Calc c1= new Calc();
        // System.out.println(c1.sum(1,2));
        // System.out.println(c1.sum(1.2f,2.5f));
        // System.out.println(c1.sum(1,2,3));
        // Queen q1 = new Queen();
        // q1.moves();

        // king k1 = new king();
        // k1.moves();

        // Dog d1 = new Dog();
        // d1.eat();
        // // d1.walk();

        // d1.name();

        // Person p1 = new Person();
 Student s1 = new Student();
    }

}

abstract class Animal {
      void eat() {
        System.out.println("animal eats");
    }

     abstract void walk();

}




// class Pen{
// //properites
// //function
// private String color;
// private int tip;
// String getColor (){
// return this.color;

// }
// int getTip(){
// return this.tip;
// }
// void setColor(String newColor){
// color=newColor;
// }
// void setTip(int newTip){
// tip= newTip;
// }

// }

// class BackAccount{
// public String userName;
// private String password ;
// public void setpass( String pwd){
// password=pwd;
// System.out.println(password);
// }

// }
// class Student {
// String name= "sunny";
// int rollno;
// float percentage;
// void sum(){
// System.out.println("hey iam sum");
// }

// Student(){
// System.out.println("hi");
// }

// Student(Student s1) {
// this.name = s1.name;
// this.rollno = s1.rollno;

// };

// void calpercentage(int phy, int chem, int bio) {
// percentage = (phy + chem + bio) / 3;

// }

// }

// multi level inheritance
// class Junior extends Student{
// String subject="math";
// }
// class Child extends Junior{
// int mob;

// }

// hierarical inhertance

class Junior extends Student {
    // inherit properties fro student class
}

class senior extends Student {
    // inherit properties fro student classs

}

class Calc {
    int sum(int a, int b) {
        return a + b;

    }

    float sum(float a, float b) {
        return a + b;

    }

    int sum(int a, int b, int c) {
        return a + b + c;
    }
}

interface Chessplayers {
    void moves();
}

class Queen implements Chessplayers {
    public void moves() {
        System.out.println("moves in all direction");
    }

}

class king implements Chessplayers {
    public void moves() {
        System.out.println("moves in all direction and dignaol by one step");
    }

}

interface herbivores {
    void eat();

}

interface carnivores {

    void walk();

}

class Dog implements herbivores, carnivores {
    public void walk() {
        System.out.println("i am walking");
    }

    public void eat() {
        System.out.println("i am nen veg");
    }

    void name() {
        System.out.println("i am shubham");
    }
}

// constrctor chaining -> this()= for calling constrictor of same class ,
// super()= calling contrictor from parent class
class Person {
    String name;
    int age;

    Person() {
        this("sunny");
        System.out.println("i am 1st constructor");
    }

    Person(String name) {
        System.out.println("i am second constrctor");
    }

    Person(String name, int age) {
        System.out.println("i ma 3rd condtrctor");
    }

}

class Student extends Person {
    Student(){
        super();
        System.out.println("i am student constrctor");
    }
}


class Test{
    static int marks;
    void set_mark(int marks){
        this.marks= marks;

    }
}