package Projects.dataStructuresProject;

public class Course implements Comparable<Course>{
    private String courseName;
    private String courseID;
    private SortedLinkedList<Student> courseRoster;
    private Queue<Student> waitlist;

    public Course(String name, String id){
        this(name, id, new SortedLinkedList<Student>(), new Queue<Student>());
    }
    public Course(String name, String id, SortedLinkedList<Student> roster, Queue<Student> wl){
        this.courseName = name;
        this.courseID = id;
        this.courseRoster = roster;
        this.waitlist = wl;
    }

    //functional
    public void addStudent(Student s) throws IllegalArgumentException{
        if(this.courseRoster.getLength() < 10) this.courseRoster.insert(s);
        else if(!this.waitlist.isFull()) this.waitlist.enqueue(s);
        else System.out.println("Failed to add Student to course " + this.courseName + ", roster and WL full!");
    }

    //getters
    public String getCourseName(){
        return this.courseName;
    }

    public String getCourseID(){
        return this.courseID;
    }

    public SortedLinkedList<Student> getCourseRoster(){
        return this.courseRoster;
    }

    //setters
    public void setCourseName(String name){
        this.courseName = name;
    }

    public void setCourseID(String id){
        this.courseID = id;
    }

    public void setCourseRoster(SortedLinkedList<Student> roster){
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
