public class Oops{
    public static void main (String args[])
    {
        Student s1 = new Student();
    }
    static class Student{
        String name;
        int rollno;
        
        Student(){
            System.out.println("constructor is called");
        }
    }
}