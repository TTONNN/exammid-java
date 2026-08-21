package Lab6;

public class Graduate extends Student{
    protected String ThesisTitle;
    
    public Graduate (int id, String name, double gpa,String ThesisTitle){
        super(id, name, gpa);
        setThesisTitle(ThesisTitle);
    }
    public void setThesisTitle(String ThesisTitle){
        this.ThesisTitle = ThesisTitle;
    }
    public String getThesisTitle(){
        return ThesisTitle;
    }

    public String toString() {
        return "Graduated"+super.toString()+"\nThesis :"+getThesisTitle();
    }
}
