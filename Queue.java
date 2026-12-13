package Projects.dataStructuresProject;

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

    public T peek(){
        return data[front];
    }

    public boolean isEmpty(){
        return count == 0;
    }
    
    public boolean isFull(){
        return count == data.length;
    }
    
    public int size(){
        return count;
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
