package Projects.dataStructuresProject;

import java.util.function.Consumer;

public class BinarySearchTree<T extends Comparable<? super T>> {
    class node{
        T data;
        node left;
        node right;
        public node(T data){
            this.data = data;
        }
    }
    node root;
    int length;

    public BinarySearchTree(){}

    public boolean isEmpty(){
        return this.length == 0;
    }

    public int getLength(){
        return this.length;
    }

    private node insert(node current, T data){
        //self recursive helper
        if(current == null) return new node(data);
        if(data.compareTo(current.data)<0) current.left = insert(current.left, data);
        else current.right = insert(current.right, data);
        //return the root of the subtree
        return current;
    }

    public void insert(T data) throws IllegalArgumentException{
        if(data == null) throw new IllegalArgumentException("Tried to insert null into a BinarySearchTree!");
        this.root = insert(this.root, data);
        this.length++;
    }

    private node delete(node current, T data){
        if(current == null) return null;
        int comparison = current.data.compareTo(data);

        if(comparison > 0) current.left = delete(current.left, data);
        else if(comparison < 0 || !data.equals(current.data)) current.right = delete(current.right, data);
        else{
            //this will only happen if we find the exact object

            //promote left child if right doesnt exist and vice versa
            if(current.left == null) {
                this.length--;
                return current.right;
            }
            if(current.right == null) {
                this.length--;
                return current.left;
            }

            //if both children exist
            node successor = current.right;
            while(successor.left != null){
                successor = successor.left;
            }
            current.data = successor.data;
            current.right = delete(current.right, successor.data);
        }
        return current;
    }

    public boolean delete(T data){
        if(data == null) return false;
        
        int prevLength = this.length;
        this.root = delete(this.root, data);
        //if prev length is greater, deletion success
        return this.length < prevLength;
    }

    private T get(node current, T data){
        if(current == null) return null;
        T fetched = null;
        int comparison = current.data.compareTo(data);
        if(comparison == 0) fetched = current.data;
        else if(comparison > 0) fetched = get(current.left, data);
        else fetched = get(current.right, data);
        //return fetched if found something, null if not
        return fetched;
    }

    public T get(T data) throws IllegalArgumentException{
        if(data == null) throw new IllegalArgumentException("Tried to find null in a BinarySearchTree!");
        return get(this.root, data);
    }

    public boolean exists(T data) throws IllegalArgumentException{
        return get(data) != null;
    }

    private void forEach(node current, Consumer<? super T> action){
        //intended to accept a Lambda and to operate on T's basis
        //PECS: producer extends, consumer super (again)
        if(current == null) return;

        forEach(current.left, action);
        action.accept(current.data);
        forEach(current.right, action);
    }

    public void forEach(Consumer <? super T> action){
        forEach(this.root, action);
    }

    @Override
    public String toString(){
        StringBuilder str = new StringBuilder();
        this.forEach(data -> str.append(data.toString()).append("\n"));
        return str.toString();
    }
}
