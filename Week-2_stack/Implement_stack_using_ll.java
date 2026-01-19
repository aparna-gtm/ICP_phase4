public class Implement_stack_using_ll {
    public static void main(String[] args) {
        Stackll st=new Stackll();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);

        System.out.println(st.isEmpty());
        System.out.println(st.pop());
        System.out.println(st.peek());
    }
}
class Stackll{
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    Node top;
    Stackll(){
        top=null;
    }
    
    void push(int x){
        Node newnode=new Node(x);
        newnode.next=top;
        top=newnode;
    }
    int pop(){
        if(top==null){
            System.out.println("Stack underflow");
            return -1;
        }
        int x= top.data;
        top=top.next;
        return x;

    }
    boolean isEmpty(){
        if(top==null){
            return true;
        }
        return false;
    }
    int peek(){
        if(top==null){
            System.out.println("Stack underflow");
            return -1;
        }
        int x= top.data;
        return x;
    }
}
