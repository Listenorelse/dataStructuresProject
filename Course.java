package Projects.dataStructuresProject;

import java.util.Locale;

public class Course implements Comparable<Course>{
    private String courseName;
    private String courseID;
    private BinarySearchTree<Student> courseRoster;
    private Queue<Student> waitlist;

    public Course(String name, String id){
        this(name, id, new BinarySearchTree<Student>(), new Queue<Student>());
    }
    public Course(String name, String id, BinarySearchTree<Student> roster, Queue<Student> wl){
        this.courseName = name;
        this.courseID = id;
        this.courseRoster = roster;
        this.waitlist = wl;
    }

    //functional
    public EnrollmentStatus addStudent(Student s) throws IllegalArgumentException{
        if(this.courseRoster.getLength() < 10){
            this.courseRoster.insert(s);
            return EnrollmentStatus.ENROLLED;
        }
        else if(!this.waitlist.isFull()){
            this.waitlist.enqueue(s);
            return EnrollmentStatus.WAITLISTED;
        }
        else{
            System.out.println("Failed to add Student to course " + this.courseName + ", roster and WL full!");
            return EnrollmentStatus.REJECTED;
        }
    }

    public boolean removeStudent(Student s){
        if(courseRoster.delete(s)){
            if(!this.waitlist.isEmpty()){
                //if the waitlist isnt empty, add the first student from wl to the course's main roster
                this.addStudent(this.waitlist.dequeue());
            }
            return true;
        }
        return this.waitlist.remove(s);
    }

    //getters
    public String getCourseName(){
        return this.courseName;
    }

    public String getCourseID(){
        return this.courseID;
    }

    public BinarySearchTree<Student> getCourseRoster(){
        return this.courseRoster;
    }

    public Queue<Student> getWaitlist(){
        return this.waitlist;
    }

    //setters
    public void setCourseName(String name){
        this.courseName = name;
    }

    public void setCourseID(String id){
        this.courseID = id;
    }

    public void setCourseRoster(BinarySearchTree<Student> roster){
        this.courseRoster = roster;
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(!(obj instanceof Course)) return false;
        Course c = (Course) obj;
        return this.courseID.equalsIgnoreCase(c.courseID);
    }

    @Override
    public int compareTo(Course c){
        return this.courseID.compareToIgnoreCase(c.courseID);
    }

    @Override
    public int hashCode(){
        return this.courseID.toUpperCase(Locale.ROOT).hashCode();
    }

    @Override
    public String toString(){
        StringBuilder str = new StringBuilder();
        str.append(this.courseName).append("(" + this.courseID + ")\n");
        str.append("=======================================\n");
        str.append("Enrolled students: " + this.courseRoster.getLength() + "/10\n");
        str.append(this.courseRoster.toString()).append("\n");
        str.append("Waitlisted Students: " + this.waitlist.getCount() + "/10\n");
        str.append(this.waitlist.toString()).append("\n");
        return str.toString();
    }
}
