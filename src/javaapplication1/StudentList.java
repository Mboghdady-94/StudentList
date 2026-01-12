/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author mahmoudelboghdadi
 */
public class StudentList {
    
    public static void main(String[] args){
    
        Student[] list = new Student[3];
        Student s1 = new Student(); 
        s1.setName("peter");
        s1.setSid(1);
        
        Student s2 = new Student();
        s2.setName("John");
        s2.setSid(2);
        
        Student s3 = new Student();
        s3.setName("Khan");
        s3.setSid(3);
        
        list[0]=s1;
        list[1]=s2;
        list[2]=s3;
        
        for(int i=0; i<list.length; i++){
            System.out.println(list[i].getName() + "" +list[i].getSid());
        }
}
    
}
