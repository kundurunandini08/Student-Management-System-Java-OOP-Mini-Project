import java.util.*;
class Student{
    private int id;
    private String name;
    private int marks;
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getMarks() {
        return marks;
    }
    public void setId(int id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setMarks(int marks){
        this.marks = marks;
    }
}
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();
        int ch;
        do{
        System.out.println("1.Add student\n 2.Display student details\n 3.Update student marks\n 4.Calculate grade\n 5.Exit");
        System.out.println("Enter your choice: ");
        ch = sc.nextInt();
        switch(ch){
            case 1 : {System.out.println("Add student");
                     Student s = new Student();
                     System.out.println("Enter Student ID: ");
                     int id = sc.nextInt();
                     s.setId(id);
                     System.out.println("Enter Student Name: ");
                     String name = sc.next();
                     s.setName(name);
                     System.out.println("Enter Student Marks: ");
                     int marks = sc.nextInt();
                     s.setMarks(marks);
                     list.add(s);
                     System.out.println("Student added Successfully");
                        break;
                     }
            case 2 : {System.out.println("display student");
                    for(Student stu : list){
                     System.out.println("Student ID: " + stu.getId());
                     System.out.println("Student Name: " + stu.getName());
                     System.out.println("Student Marks: " + stu.getMarks());
                    }
                     System.out.println("Student retrived Successfully");
                        break;
                     }
            case 3 : {System.out.println("Enter Student ID:");
                     int searchId = sc.nextInt();
                     boolean found = false;
                     for(Student stu : list) {
                         if(stu.getId() == searchId) {
                             System.out.println("Enter new marks:");
                             int newMarks = sc.nextInt();
                             stu.setMarks(newMarks);
                             found = true;
                             System.out.println("Student updated successfully");
                             break;
                        }
                    }
                    if(!found) {
                        System.out.println("Student not found");
                    }
                        break;
                     }
            case 4:{
                    System.out.println("Enter Student ID:");
                    int id = sc.nextInt();
                    boolean found = false;
                    for(Student stu : list) {
                        if(stu.getId() == id) {
                            int marks = stu.getMarks();
                            if(marks >= 90)
                                System.out.println("S Grade");
                            else if(marks >= 80)
                                System.out.println("A Grade");
                            else if(marks >= 70)
                                System.out.println("B Grade");
                            else if(marks >= 60)
                                System.out.println("C Grade");
                            else if(marks >= 50)
                                System.out.println("D Grade");
                            else if(marks >= 40)
                                System.out.println("E Grade");
                            else
                                System.out.println("Fail");
                            found = true;
                            break;
                            }
                        }
                        if(!found)
                            System.out.println("Student not found");

                        break;
                    }
                case 5:{
                        System.out.println("Exiting Student Management System");
                        break;
                }
                default : {
                System.out.println("Enter valid choice");
                }
            }
        }while(ch!=5);
    }
}
