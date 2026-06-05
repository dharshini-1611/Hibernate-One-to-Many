package com.jspiders.OnetoMany;

import com.jspiders.OnetoMany.dao.Course_dao;
import com.jspiders.OnetoMany.dao.Institude_dao;

public class App {
    public static void main(String[] args)
    {
        System.out.println("Hello World!");
//        Institude_dao.insertInstitude("JSpiders", 367l, "Jspiders@gmail.com");
//        Institude_dao.insertInstitude("PySpiders", 12345l, "Pyspiders@gmail.com");
//        Course_dao.insertCourse(1, "java", "abc");
//        Course_dao.insertCourse(2, "python", "xyz");
        Institude_dao.findInstitude(1);
        
        
        
    }
}
