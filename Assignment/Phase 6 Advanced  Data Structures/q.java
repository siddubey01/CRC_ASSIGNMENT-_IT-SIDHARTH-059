////75. Doubly Linked List



class Main {

    static class Node {
        int data;
        Node prev, next;
        Node(int d){ data = d; }
    }

    public static void main(String[] args){
        Node head = new Node(1);
        Node second = new Node(2);

        head.next = second;
        second.prev = head;

        System.out.println(head.data + " <-> " + second.data);
    }
}
////76. Stack using Array



class Main {

    static int stack[] = new int[5];
    static int top = -1;

    static void push(int val){
        if(top == stack.length-1) return;
        stack[++top] = val;
    }

    static void pop(){
        if(top == -1) return;
        top--;
    }

    static void display(){
        for(int i=top;i>=0;i--)
            System.out.print(stack[i] + " ");
    }

    public static void main(String[] args){
        push(10); push(20); push(30);
        pop();
        display();
    }
}
////77. Queue using Array



class Main {

    static int q[] = new int[5];
    static int front = 0, rear = -1;

    static void enqueue(int val){
        if(rear == q.length-1) return;
        q[++rear] = val;
    }

    static void dequeue(){
        if(front > rear) return;
        front++;
    }

    static void display(){
        for(int i=front;i<=rear;i++)
            System.out.print(q[i] + " ");
    }

    public static void main(String[] args){
        enqueue(1); enqueue(2); enqueue(3);
        dequeue();
        display();
    }
}
////78. Stack using Linked List


class Main {

    static class Node {
        int data;
        Node next;
        Node(int d){ data = d; }
    }

    static Node top = null;

    static void push(int val){
        Node n = new Node(val);
        n.next = top;
        top = n;
    }

    static void pop(){
        if(top != null)
            top = top.next;
    }

    static void display(){
        Node temp = top;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args){
        push(5); push(10); push(15);
        pop();
        display();
    }
}



////79. Balanced Parentheses (Stack)
import java.util.*;

class Main {
    public static void main(String[] args){
        String str = "{[()]}";
        Stack<Character> st = new Stack<>();
        boolean ok = true;

        for(char ch : str.toCharArray()){
            if(ch=='('||ch=='{'||ch=='[')
                st.push(ch);
            else {
                if(st.isEmpty()) ok=false;
                else {
                    char top = st.pop();
                    if((ch==')' && top!='(') ||
                       (ch=='}' && top!='{') ||
                       (ch==']' && top!='['))
                        ok=false;
                }
            }
        }

        if(!st.isEmpty()) ok=false;

        System.out.println(ok ? "Balanced" : "Not Balanced");
    }
}