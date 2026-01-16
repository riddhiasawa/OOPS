//ENCAPSULATION:- GETTER AND SETTER
/**
class Student{
    private int marks;
    public void setMarks(int marks){
        if(marks>0 && marks<=100){
            this.marks=marks;
        }
    }
    public int getMarks(){
        return marks;
    }
}

public class Main{
    static void main(String[] args) {
        Student s1=new Student();
        s1.setMarks(79);
        System.out.println(s1.getMarks());}
}
 */

//INHERITANCE:- PARENT , CHILD ...WE USE EXTENDS KEYWORD IN INHERITANCE

/**

 class Employee{
    int salary=50000;

}

class Developer extends Employee{
    int bonus=10000;

}

public class Main{
    static void main(String[] args) {
        Developer dp=new Developer();
        //int total= dp.bonus + dp.salary;
        System.out.println(total);
        System.out.println(dp.bonus);
        System.out.println(dp.salary);
    }
}
*/

//POLYMORPHISM:-RUNTIME , FUNCTION/METHOD OVERIDING

class Bank {
    int accountNumber() {
        return 10;
    }
}
class CBI extends Bank{
    int accountNumber(){
        return 2;
    }
}

public class Main{
    static void main(String[] args) {
        CBI cb=new CBI();
        System.out.println(cb.accountNumber());
        System.out.println(cb.accountNumber());

    }
}