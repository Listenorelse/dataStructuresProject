package Projects.dataStructuresProject;
//Design a class StudentRecord that extends Student to include an array of course the student is enrolled in.

public class StudentRecord extends Student{
    
    private String[] courses;
    public StudentRecord(String fName, String lName, String id, String[] courses){
        super(fName, lName, id);
        this.courses = courses;
    }

    public void setCourses(String[] courses){
        this.courses = courses;
    }
    
    public String[] getCourses() {
        return courses;
    }

    public String toString(){
        String courseList = "";
        for(String c : this.courses){
            courseList = courseList + " " + c;
        }
        return super.toString() + courseList;
    }
}
