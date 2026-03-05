package org.example.interface2;

public class MedicalStudent extends Student implements Treating{
    public void study(){
        System.out.println("Future doctors");

    }
    public void treat(){
        System.out.println("These students can treat");
    }
}
