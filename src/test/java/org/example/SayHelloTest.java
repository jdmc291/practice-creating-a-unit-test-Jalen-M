package org.example;

import org.junit.Test;
import static org.junit.Assert.*;
;

public class SayHelloTest {

    @Test
    public void sayHello(){
        SayHello myHello = new SayHello("Henry");

        String returnedGreeting = new String();
        returnedGreeting = myHello.greet();
        assertEquals( "Hello Henry. It is nice to meet you", returnedGreeting);
    }

    @Test
    public void sayHelloEdgeCase(){
        SayHello myHello = new SayHello("Elisabella ");

        String returnedGreeting = new String("");
        returnedGreeting = myHello.greet();
        assertEquals( "Name is too long, please enter a different name", returnedGreeting);
    }
}
