package Projects.dataStructuresProject;

import java.util.function.Consumer;

public class SortedLinkedList<T extends Comparable<? super T>>{
    //PECS: producer extends, consumer super
    class node{
        node next;
        T data;
        public node(T data){
            this.data = data;
            this.next = null;
        }
    }
    
    private node head;
    private int length;
    public SortedLinkedList(){
        this.head = new node(null);
        this.length = 0;
    }

    public int getLength(){
        return this.length;
    }
    public boolean isEmpty(){
        //design: every piece of data entered into a dummy head LL must be intentional, thus
        //returning the boolean eval of this.head.next == null will do the trick
        return this.head.next == null;
    }

    public void insert(T data) throws IllegalArgumentException{
        //account for null value insert
        if(data == null) throw new IllegalArgumentException("Tried to insert Null value into a SortedLinkedList!");

        node newNode = new node(data);
        node current = this.head;

        //traversal
        while(current.next != null && current.next.data.compareTo(data)< 1){
            current = current.next;
        }
        //reconnecting nodes
        newNode.next = current.next;
        current.next = newNode;
        this.length++;
    }

    public boolean delete(T data){
        node current = this.head;

        while(current.next != null && !current.next.data.equals(data)){
            current = current.next;
        }
        //current.next has a possibility of being null
        if(current.next != null){
            current.next = current.next.next;
            this.length--;
            return true;
        }
        return false;
    }
    
    public boolean exists(T data){
        if(data == null) return false;

        //skip head node as it is guaranteed to be empty
        node current = this.head.next;

        while(current != null){
            //if data at current is same as searched data return true
            if(data.equals(current.data)) return true;

            //go next
            current = current.next;
        }
        //default
        return false;
    }

    public T get(T data){
        if(data == null) return null;
        node current = this.head.next;
        while(current != null){
            if(data.equals(current.data)){
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
    
    public void forEach(Consumer<? super T> action){
        //intended to accept a Lambda and to operate on T's basis
        //PECS: producer extends, consumer super (again)
        node current = this.head.next;
        while(current != null){
            action.accept(current.data);
            current = current.next;
        }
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
