package Projects.dataStructuresProject;

import java.util.Scanner;

/*
Write a program that will prompt the user to enter names and IDs of students
and store the information in a sorted linked list (CollegeRoster). 
Your program should give the user the option to continue adding names, insert each name into the list in sorted order,
search for an employee, and display the current list. The user should also have an option to “quit”. 
*/



public class CollegeRoster {
        
    static sortedLinkedList<Student> collegeRoster = new sortedLinkedList<Student>();
    static sortedLinkedList<Student> roster = collegeRoster;

    public static void main(String[] args){
        //use scanner to take user input
        Scanner input = new Scanner(System.in);

        int numberInput;

        do{
            numberInput = 0;
            displayMenu();

            //attempt to take input
            try{
                numberInput = Integer.parseInt(input.nextLine().trim());
                if(numberInput > 4 || numberInput < 1){
                    numberInput = 0;
                    throw new IllegalArgumentException();
                }
            }catch(NumberFormatException e){
                System.out.println("Bad input! Enter a number (1-4)!");
            }catch(IllegalArgumentException e){
                System.out.println("Bad input! Enter a number (1-4)!");
            }

            switch(numberInput){
                case 1 -> addName(input);
                case 2 -> search(input);
                case 3 -> displayList();
            }
        }while(numberInput != 4);
        
        input.close();

    }

    public static void displayMenu(){
        System.out.println("====== College Roster ======");
        System.out.println("1. Add a student");
        System.out.println("2. Search for a student");
        System.out.println("3. Display all added students");
        System.out.println("4. Quit");
        System.out.println("");
        System.out.print("Enter option number (1-4): ");
    }

    public static void addName(Scanner addNameScanner){
        //tbh, the addNameScanner name was intended for a new scanner inside this method
        //but i forgot if i closed that new scanner the scanner in main also closes
        //and quite frankly im too lazy to change the name
        //this is stupidity, not any form of intelligence, artificial or natural
        String f, l, id, again;

        do{
        System.out.println("============================");
        System.out.print("Enter first name: ");
        f = addNameScanner.nextLine();

        System.out.print("Enter last name: ");
        l = addNameScanner.nextLine();

        System.out.print("Enter student ID: ");
        id = addNameScanner.nextLine();

        roster.insert(new Student(f, l, id));

        System.out.print("Would you like to add another name? Enter y/n: ");
        again = addNameScanner.nextLine().trim();
        }while(again.equalsIgnoreCase("y"));
    }
    
    public static void search(Scanner searchScanner){
        Student temp;

        System.out.println("============================");
        System.out.print("Enter student ID: ");
        temp = new Student("", "", searchScanner.nextLine());

        if(roster.search(temp)) System.out.println("Student found!");
        else System.out.println("Student not found!");
    }

    public static void displayList(){
        System.out.println(roster.toString());
        System.out.println("============================");
    }
}