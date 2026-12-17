class DynamicArray {

    //define the fields

    private int[] array; 
    private int size; 
    private int capacity; 

    public DynamicArray(int capacity) {
        //declare the empty array 
        this.capacity = capacity; 
        //size is zero because no elements are added 
        this.size = 0;
        this.array = new int[capacity]; 

    }

    public int get(int i) {
        return array[i];
    }

    public void set(int i, int n) {
        array[i] = n; 
        


    }

    public void pushback(int n) {
        //check if there is room to add to the end of the array 
        if (size == capacity){ resize();}


        
        array[size] = n;
        size = size + 1;
        

    }

    public int popback() {
        int item = array [size -1];
        size = size -1; 


        return item;

    }

    private int[] copy(int []new_array) {
        for (int i = 0; i < size; i++){
            new_array[i] = array[i];

        }
        return new_array; 

    }

    private void resize() {
        capacity = capacity*2; 
        int [] new_array =  new int[capacity]; 
        new_array = copy(new_array);
        array = new_array;



    }

    public int getSize() {
        return size;

    }

    public int getCapacity() {
        return capacity; 

    }
}
