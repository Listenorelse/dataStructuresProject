package Projects.dataStructuresProject;

public class StudentRecord extends Student{
    
    private SortedLinkedList<Course> courses;

    //let a student with no courses be registered
    public StudentRecord(String fName, String lName, String id){
        this(fName, lName, id, new SortedLinkedList<Course>());
    }
    public StudentRecord(String fName, String lName, String id, SortedLinkedList<Course> courses){
        super(fName, lName, id);
        this.courses = courses;
    }
    
    public EnrollmentStatus addCourse(Course c)throws IllegalArgumentException{
        if(this.courses.exists(c))throw new IllegalArgumentException("Student already enrolled/waitlisted in this course!");

        EnrollmentStatus status = c.addStudent(this);
        if(status != EnrollmentStatus.REJECTED) this.courses.insert(c);
        return status;
    }

    public boolean removeCourse(Course c){
        if(c == null || !this.courses.exists(c))return false;
        if(c.removeStudent(this)){
            this.courses.delete(c);
            return true;
        }
        return false;
    }

    public int countCourses(){
        return this.courses.getLength();
    }

    public SortedLinkedList<Course> getCourses() {
        return courses;
    }

    public void setCourses(SortedLinkedList<Course> courses){
        this.courses = courses;
    }

    @Override
    public String toString(){
        //use stringbuilder instead of String
        //original toString design causes StackOverflowErrors (just like the websiiiiite~)
        StringBuilder result = new StringBuilder(super.toString());
        courses.forEach(c -> result.append(" ").append(c.getCourseID()));
        return result.toString();
    }
}
