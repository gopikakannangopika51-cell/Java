class Student{
    String name;
    int rollno;
    void sleep(){
        System.out.println("sleeping");
    }



}
 class Cls{
    public static void main(String[] args) {
        Student student1=new Student();
        Student student2=new Student();
        student1.name="gopluu";
        System.out.println(student1.name);
        System.out.println(student1.rollno);

    }
}

    

