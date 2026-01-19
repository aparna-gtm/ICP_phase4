public class Implement_stack_using_array {
    public static void main(String[] args) {
        Stack st=new Stack(10);
        st.push(10);
        st.push(20);
        st.push(30);

        int ele=st.pop();
        System.out.println(ele);

        System.out.println(st.peek());
        System.out.println(st.isEmpty());
    }
}
class Stack{
    int[] arr;
    int size;
    int top;
    Stack(int size){
        this.size=size;
        top=-1;
        this.arr=new int[size];
    }
    void push(int x){
        if(top==arr.length-1){
            System.out.println("Stack Overflow");
            return;
        }
        arr[++top]=x;
    }
    int pop(){
        if(top==-1){
            System.out.println("Stack Underflow");
            return -1;
        }
        int num=arr[top];
        top--;
        return num;
    }
    int peek(){
        if(top==-1){
            System.out.println("Stack Underflow");
            return -1;
        }
        int num=arr[top];
        return num;
    }
    boolean isEmpty(){
        if(top==-1){
            return true;
        }
        return false;
    }
}
