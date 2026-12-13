package Projects.dataStructuresProject;

public class Course implements Comparable<Course>{
    private String courseName;
    private String courseID;
    private sortedLinkedList<Student> courseRoster;

    public Course(String name, String id){
        this(name, id, new sortedLinkedList<Student>());
    }
    public Course(String name, String id, sortedLinkedList<Student> roster){
        this.courseName = name;
        this.courseID = id;
        this.courseRoster = roster;
    }

    //getters
    public String getCourseName(){
        return this.courseName;
    }

    public String getCourseID(){
        return this.courseID;
    }

    public sortedLinkedList<Student> getCourseRoster(){
        return this.courseRoster;
    }

    //setters
    public void setCourseName(String name){
        this.courseName = name;
    }

    public void setCourseID(String id){
        this.courseID = id;
    }

    public void setCourseRoster(sortedLinkedList<Student> roster){
        this.courseRoster = roster;
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(!(obj instanceof Course)) return false;
        Course c = (Course) obj;
        return this.courseID.equals(c.courseID);
    }

    @Override
    public int compareTo(Course c){
        return this.courseID.compareTo(c.courseID);
    }

    @Override
    public int hashCode(){
        return this.courseID.hashCode();
    }

    @Override
    public String toString(){
        return this.courseName + " " + this.courseID + " " + "\n" + this.courseRoster.toString();
    }
}
