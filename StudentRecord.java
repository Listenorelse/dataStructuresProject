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
    
    public void addCourse(Course c)throws IllegalArgumentException{
        if(!this.courses.search(c)){
        this.courses.insert(c);
        }else throw new IllegalArgumentException("Student is already enrolled in this course!");
    }

    public void removeCourse(Course c){
        this.courses.delete(c);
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
        //use stringbuilder as String cannot be used in lambda unless final
        //original toString design causes StackOverflowErrors (just like the websiiiiite~)
        StringBuilder result = new StringBuilder(super.toString());
        courses.forEach(c -> result.append(" ").append(c.getCourseID()));
        return result.toString();
    }
}
