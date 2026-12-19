package Projects.dataStructuresProject;

import java.util.Scanner;
import java.io.PrintWriter;
import java.io.IOException;

/*
Write a program that will prompt the user to enter names and IDs of students
and store the information in a sorted linked list (CollegeRoster). 
Your program should give the user the option to continue adding names, insert each name into the list in sorted order,
search for an employee, and display the current list. The user should also have an option to “quit”. 
*/



public class CollegeRoster {
    private static class IDNode {
        StudentRecord data;
        IDNode next;

        IDNode(StudentRecord data){
            this.data = data;
        }
    }

    private static IDNode[] IDList = new IDNode[100];  
    static BinarySearchTree<StudentRecord> collegeRoster = new BinarySearchTree<StudentRecord>();
    static BinarySearchTree<StudentRecord> roster = collegeRoster;
    static BinarySearchTree<StudentRecord> inactiveList = new BinarySearchTree<StudentRecord>();
    static Course[] courseList = {
        new Course("Data Structures", "CSCI212"),
        new Course("Computer Architecture", "CSCI343"),
        new Course("Linear Algebra", "MATH231"),
        new Course("Calculus I", "MATH141"),
        new Course("Discrete Mathematics", "CSCI220")
    };

    private static int hash(String id){
        return Integer.parseInt(id) % IDList.length;
    }

    public static StudentRecord getStudentByID(String id){
        if(!isValidID(id)) return null;
        int index = hash(id);
        IDNode current = IDList[index];
        while(current != null){
            if(current.data.getID().equals(id)) return current.data;
            current = current.next;
        }
        //returns null if id not found
        return null;
    }

    private static void insertID(StudentRecord student){
        int index = hash(student.getID());
        IDNode newNode = new IDNode(student);
        //newnode is a new node
        //set newnode.next to the original first node of the IDList index bucket
        newNode.next = IDList[index];
        //standard LL chain extension
        IDList[index] = newNode;
    }

    private static boolean deleteID(String id){
        if(!isValidID(id)) return false;
        int index = hash(id);
        IDNode bucket = IDList[index];

        if(bucket == null) return false;
        if(bucket.data.getID().equals(id)){
            IDList[index] = bucket.next;
            return true;
        }

        while(bucket.next != null && !bucket.next.data.getID().equals(id)){
            bucket = bucket.next;
        }
        if(bucket.next != null){
            bucket.next = bucket.next.next;
            return true;
        }
        return false;
    }

    private static boolean isValidID(String id){
        //false if id contains something not 0 to 9
        if(id == null || !id.matches("[0-9]+")) return false;
        try{
            Integer.parseInt(id);
            return true;
        }catch(NumberFormatException e){
            return false;
        }
    }
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    int numberInput;

    do{
        numberInput = 0;
        displayMenu();

        try{
            numberInput = Integer.parseInt(input.nextLine().trim());

            if(numberInput < 1 || numberInput > 11){
                numberInput = 0;
                throw new IllegalArgumentException();
            }
        }catch(IllegalArgumentException e){
            System.out.println("Bad input! Enter a number (1-11)!");
        }

        switch(numberInput){
            case 1 -> addStudent(input);
            case 2 -> searchStudentByID(input);
            case 3 -> displayStudentList();
            case 4 -> displayCourses();
            case 5 -> addCourse(input);
            case 6 -> dropCourse(input);
            case 7 -> deleteStudent(input);
            case 8 -> displayCourseRoster(input);
            case 9 -> displayInactiveList();
            case 10 -> saveRoster();
            case 11 -> System.out.println("Exiting College Roster...");
        }

    }while(numberInput != 11);

    input.close();
}

    public static void displayMenu(){
        System.out.println("\n========== College Roster ==========");
        System.out.println("1.  Register a student");
        System.out.println("2.  Search for a student");
        System.out.println("3.  Display active students");
        System.out.println("4.  Display available courses");
        System.out.println("5.  Add student to a course");
        System.out.println("6.  Drop student from a course");
        System.out.println("7.  Delete a student");
        System.out.println("8.  Display course roster and waitlist");
        System.out.println("9.  Display inactive students");
        System.out.println("10. Save current roster");
        System.out.println("11. Quit");
        System.out.println("====================================");
        System.out.print("Enter option number (1-11): ");
    }

    public static void addCourse(Scanner addCourseScanner){
        String id, again = "", courseID;
        System.out.print("Enter student ID to add course to: ");
        id = addCourseScanner.nextLine().trim();
        StudentRecord student = getStudentByID(id);
        if(student == null){
            System.out.println("No student with this ID exists!");
            return;
        }
        do{
            displayCourses();
            System.out.print("Enter course ID: ");
            courseID = addCourseScanner.nextLine().trim();
            Course target = getCourse(courseID);

            if(target == null)System.out.println("No course with this ID exists!");
            else{
                try{
                    EnrollmentStatus status = student.addCourse(target);
                    switch(status){
                        case ENROLLED -> System.out.println("Successfully enrolled student in class!");
                        case WAITLISTED -> System.out.println("Successfully waitlisted student in course!");
                        case REJECTED -> System.out.println("Failed to enroll student: course roster and waitlist are full!");
                    }
                    if(status != EnrollmentStatus.REJECTED && inactiveList.delete(student)){
                        roster.insert(student);
                        System.out.println("Student is no longer inactive!");
                    }
                }catch(IllegalArgumentException e){
                    System.out.println(e.getMessage());
                }
            }

            System.out.print("Add another course for this student? y/n: ");
            again = addCourseScanner.nextLine();
        }while(again.trim().equalsIgnoreCase("y"));
    }

    public static void dropCourse(Scanner dropCourseScanner){
        String id, again = "", courseID;
        System.out.print("Enter student ID to drop from a course: ");
        id = dropCourseScanner.nextLine().trim();
        StudentRecord student = getStudentByID(id);
        if(student == null || student.countCourses() == 0){
            System.out.println("No student with this id exists, or the student with this ID has no enrolled/waitlisted course!");
        }else{
            do{
                System.out.println(student);
                System.out.println("Enter course ID to drop: ");
                courseID = dropCourseScanner.nextLine().trim();
                Course target = getCourse(courseID);
                if(target == null) System.out.println("Course does not exist!");
                else if(student.removeCourse(target)){
                    System.out.println("Dropped student from course!");
                    if(student.countCourses() == 0){
                        roster.delete(student);
                        inactiveList.insert(student);
                        System.out.println("Student moved to inactive list!");
                        break;
                    }
                }
                else System.out.println("Failed to drop student from course, student was never enrolled in this course!");
                System.out.println("Drop another course for this student? y/n: ");
                again = dropCourseScanner.nextLine().trim();
            }while(again.equalsIgnoreCase("y"));
        }
    }

    public static void addStudent(Scanner addStudentScanner){
        //tbh, the addNameScanner name was intended for a new scanner inside this method
        //but i forgot if i closed that new scanner the scanner in main also closes
        //and quite frankly im too lazy to change the name

        String f, l, id, again;

        do{
        System.out.println("============================");
        System.out.print("Enter first name: ");
        f = addStudentScanner.nextLine();

        System.out.print("Enter last name: ");
        l = addStudentScanner.nextLine();

        System.out.print("Enter student ID: ");
        id = addStudentScanner.nextLine().trim();
        

        StudentRecord student = new StudentRecord(f, l, id);
        //check for valid ID
        if(!isValidID(id)) System.out.println("Invalid student ID!");
        //check for duplicate IDs
        else if((getStudentByID(id) != null)) System.out.println("Student with this ID already exists!");
        else{
            roster.insert(student);
            insertID(student);
        }

        System.out.print("Would you like to add another name? Enter y/n: ");
        again = addStudentScanner.nextLine().trim();
        }while(again.equalsIgnoreCase("y"));
    }

    public static void deleteStudent(Scanner deleteStudentScanner){
        System.out.println("Enter student's ID to delete corresponding student, SKIP if entered this option by mistake: ");
        String studentID = deleteStudentScanner.nextLine().trim();
        if(studentID.equalsIgnoreCase("SKIP")) return;
        StudentRecord student = getStudentByID(studentID);

        if(student == null){
            System.out.println("No student with this ID exists!");
            return;
        }

        BinarySearchTree<Course> courses = student.getCourses();
        StudentRecord target = student;
        courses.forEach(c -> c.removeStudent(target));

        if(!roster.delete(student)){
            //here, if roster delete didnt work, delete from inactivelist because for this to even happen
            //student needs to exist in SOME roster/inactive
            inactiveList.delete(student);
        }
        //make sure the student is GONE gone
        deleteID(studentID);
        System.out.println("Removed this student from roster and inactiveList, this student have been withdrawn from all of their classes!");
    }

    public static Course getCourse(String id){
        for (Course c : courseList) {
            if(c.getCourseID().equalsIgnoreCase(id)) return c;
        }
        return null;
    }
    
    public static void searchStudentByID(Scanner idSearchScanner){
        System.out.println("============================");
        System.out.print("Enter student ID: ");

        StudentRecord inRosterStudent = getStudentByID(idSearchScanner.nextLine().trim());
        if(inRosterStudent != null){
            System.out.println("Found student:");
            System.out.println(inRosterStudent.toString());
        }else{
            System.out.println("No student with this ID exists!");
        }
    }

    public static void searchStudentByName(Scanner nameSearchScanner){
        System.out.println("============================");
        System.out.print("Enter student last name: ");
        String ln = nameSearchScanner.nextLine().trim();
        System.out.print("Enter student first name: ");
        String fn = nameSearchScanner.nextLine().trim();
        StudentRecord temp = new StudentRecord(fn, ln, "");
        StudentRecord student = roster.get(temp);
        if(student != null){
            student = inactiveList.get(temp);
        }
        if(student != null){
            System.out.println("Found Student: ");
            System.out.println(student);
        }
        else System.out.println("Student with this name does not exist!");
    }

    public static void displayStudentList(){
        System.out.println("Active students: " + roster.getLength());

        if(roster.isEmpty())System.out.println("No active students!");
        else roster.forEach(s -> System.out.println(s));
        }

    public static void displayInactiveList(){
        System.out.println("Inactive students: " + inactiveList.getLength());

        if(inactiveList.isEmpty()) System.out.println("No inactive students!");
        else inactiveList.forEach(s -> System.out.println(s));
        System.out.println("============================");
    }

    public static void saveRoster(){
    try(PrintWriter writer = new PrintWriter("roster.txt")){

        writer.println("[ACTIVE]");
        roster.forEach(s -> writer.println(
            s.getID() + "|" + s.getFirstName() + "|" + s.getLastName()
        ));

        writer.println();
        writer.println("[INACTIVE]");
        inactiveList.forEach(s -> writer.println(
            s.getID() + "|" + s.getFirstName() + "|" + s.getLastName()
        ));

        writer.println();
        writer.println("[ENROLLMENTS]");
        for(Course c : courseList){
            c.getCourseRoster().forEach(s -> writer.println(
                c.getCourseID() + "|" + s.getID()
            ));
        }

        writer.println();
        writer.println("[WAITLISTS]");
        for(Course c : courseList){
            c.getWaitlist().forEach(s -> writer.println(
                c.getCourseID() + "|" + s.getID()
            ));
        }

        if(writer.checkError())
            throw new IOException("Error writing roster!");

        System.out.println("Roster saved successfully!");

    }catch(IOException e){
        System.out.println("Failed to save roster: " + e.getMessage());
    }
}

    public static void displayCourses(){
        System.out.println("Available courses:");
        for (Course c : courseList) {
            System.out.println(c.getCourseName() + " " + c.getCourseID() + ": " + c.getCourseRoster().getLength() + " students enrolled and " + c.getWaitlist().getCount() + " students waitlisted");
        }
    }

    public static void displayCourseRoster(Scanner displayCourseScanner){
        System.out.println("Enter a courseID to display that course's info: ");
        String courseID = displayCourseScanner.nextLine().trim();
        Course course = getCourse(courseID);
        if(course == null) System.out.println("Course does not exist!");
        else System.out.println((course));
    }



}