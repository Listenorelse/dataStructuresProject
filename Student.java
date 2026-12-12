package Projects.dataStructuresProject;
/*
Design a class Student implements Comparable
The data will consist of the student’s first name, last name and ID number (as a String).
Methods will include constructors, sets and gets, equals, compareTo, and toString. 
equals will test by ID number
compareTo will test by last name, then first name (only if last names are equal)
*/
public class Student implements Comparable<Student> {

    private String fName;
    private String lName;
    private String id;

    public Student(String fName, String lName, String id){
        this.fName = fName;
        this.lName = lName;
        this.id = id;
    }

    //getters
    public String getFirstName(){
        return this.fName;
    }
    public String getLastName(){
        return this.lName;
    }
    public String getID(){
        return this.id;
    }

    //setters
    public void setFirstName(String name){
        this.fName = name;
    }
    public void setLastName(String name){
        this.lName = name;
    }
    public void setID(String id){
        this.id = id;
    }

    //overRIDE equals(Object) so unexpected behavior does not occur
    //if overload, calling equals on a instance and a pointer to said instance can produce different results
    @Override
    public boolean equals(Object obj) {
        //return true if passed in object is the same instance
        if (this == obj)
            return true;
        //returns false if passed in obj is not a Student
        if (!(obj instanceof Student))
            return false;

        //typecast passed in obj so String.equals isn't confused
        Student a = (Student) obj;

        return this.id.equals(a.id);
    }

    //override hashCode so that students with the same id produce the same hashcode
    @Override
    public int hashCode(){
        return this.id.hashCode();
    }

    //implement compareTo
    @Override
    public int compareTo(Student a){
        int result = this.lName.compareTo(a.lName);
        if(result == 0) return this.fName.compareTo(a.fName);
        return result;
    }

    @Override
    public String toString(){
        return this.fName + " " + this.lName + " " + this.id;
    }
}