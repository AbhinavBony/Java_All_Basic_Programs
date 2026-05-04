package org.DataStructure;

import java.util.Stack;

public class Stack_Example {
    public static void main(String[] args) {
        Stack st = new Stack();
        st.push("Abhinav");
        st.push(23);
        st.push('c');
        st.push(56.7881);
        System.out.println(st);
        System.out.println(st.search(23));
        System.out.println(st.pop());
        System.out.println(st.peek());
        System.out.println(st);
        System.out.println(st.empty());
    }
}
