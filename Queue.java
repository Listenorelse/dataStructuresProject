package Projects.dataStructuresProject;

import java.util.function.Consumer;

public class Queue<T> {
    private T[] data;
    private int front;
    private int rear;
    private int count;

    public Queue(){
        //default to size 10
        this(10);
    }

    @SuppressWarnings("unchecked")
    public Queue(int cap){
        if(cap <= 0)
            throw new IllegalArgumentException("Capacity must be positive!");
        data = (T[]) new Object[cap];
        this.front = 0;
        this.rear = 0;
        this.count = 0;
    }

    public void enqueue(T data) throws IllegalStateException, IllegalArgumentException{
        if(isFull()) throw new IllegalStateException("Failed to enqueue new data " + data + ", the queue is full!");
        if(data == null) throw new IllegalArgumentException("Cannot insert null into queue!");

        this.data[rear] = data;
        count++;
        rear++;
        rear %= this.data.length;
    }
    
    public T dequeue() throws IllegalStateException{
        if(isEmpty()) throw new IllegalStateException("Failed to dequeue, the queue is empty!");

        T returnValue = data[front];
        data[front] = null;
        count--;
        front++;
        front %= this.data.length;
        return returnValue;
    }

    public boolean remove(T data){
        if(data == null) return false;
        boolean removed = false;
        int countBackup = this.count;
        for(int i = 0; i < countBackup; i++){
            T dequeued = this.dequeue();
            if(!removed && data.equals(dequeued)){
                removed = true;
            }else{
                this.enqueue(dequeued);
            }
        }
        return removed;
    }

    public T peek(){
        return data[front];
    }

    public boolean isEmpty(){
        return count == 0;
    }
    
    public boolean isFull(){
        return count == data.length;
    }
    
    public int getCount(){
        return count;
    }

    public void forEach(Consumer<? super T> action){
        for(int i = 0; i < count; i++){
            action.accept(data[(front + i) % data.length]);
        }
    }

    @Override
    public String toString(){
        String returnString = "";
        for(int i = front; i < count+front; i++){
            returnString = returnString + data[i%data.length] + "\n";
        }
        return returnString;
    }
}
