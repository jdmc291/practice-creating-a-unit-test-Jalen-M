package org.example;

public class SayHello {
    private String name;

    public SayHello(String name){
        this.name = name;
    }

    public String greet()
    {
        if(this.name.length() > 5 )
        {
            String nameTooLong = new String("Name is too long, please enter a different name");

            return nameTooLong;
        }
        String greetString = new String("Hello " + name + ". It is nice to meet you");
        return greetString;
    }
}
