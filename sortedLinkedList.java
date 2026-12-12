package Projects.dataStructuresProject;

/*
Design a sortedLinkedList class using a “dummy node” for the head and a Comparable data type. DO NOT USE THE JAVA LINKED LIST ADT!
Your sortedLinkedList will include methods:
isEmpty, insert (in order), delete(Comparable x), search(Comparable x), toString
Design a class Course that will include: courseName, courseID, courseRoster (linked list of students)
*/

public class sortedLinkedList<T extends Comparable<? super T>>{
    class node{
        node next;
        T data;
        public node(T data){
            this.data = data;
            this.next = null;
        }
    }
    
    private node head;
    public sortedLinkedList(){
        this.head = new node(null);
    }

    public boolean isEmpty(){
        //design: every piece of data entered into a dummy head LL must be intentional, thus
        //returning the boolean eval of this.head.next == null will do the trick
        return this.head.next == null;
    }

    public void insert(T data) throws IllegalArgumentException{
        //account for null value insert
        if(data == null) throw new IllegalArgumentException("Tried to insert Null value into a sortedLinkedList!");

        node newNode = new node(data);
        node current = this.head;

        //traversal
        while(current.next != null && current.next.data.compareTo(data)< 1){
            current = current.next;
        }
        //reconnecting nodes
        newNode.next = current.next;
        current.next = newNode;
    }

    public void delete(T data){

        node current = this.head;

        while(current.next != null && !current.next.data.equals(data)){
            current = current.next;
        }
        //current.next has a possibility of being null
        if(current.next != null) current.next = current.next.next;
    }
    
    public boolean search(T data){

        if(data == null) return false;

        //skip head node as it is guaranteed to be empty
        node current = this.head.next;

        while(current.next != null){
            //if data at current is same as searched data return true
            if(data.equals(current.data)) return true;

            //go next
            current = current.next;
        }
        //default
        return false;
    }

    @Override
    public String toString(){

        if(this.isEmpty()) return "";
        
        String returnString = "";

        //head is always empty
        node current = this.head.next;

        while(current.next != null){
            returnString = returnString + current.data.toString() + "\n";
            current = current.next;
        }
        returnString = returnString + current.data.toString();
        return returnString;
    }
}
