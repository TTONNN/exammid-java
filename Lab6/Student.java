package Lab6;

public class Student {
    protected String name = "";
    protected int id;
    protected Double gpa;
    
    public Student(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }
    public Student(int id, double gpa){
        this.id = id;
        this.gpa = gpa;
    }

    public String getName(){
        return name;
    }
    public double getGPA(){
        return gpa;
    }
    public int getId(){
        return id;
    }
    public void setName(String name){
        this.name = name;
    }
    public String toString(){
        return "Student: \nID: "+getId()+"\nName: "+getName()+"\nGPA: "+getGPA();
    }
}
