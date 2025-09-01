package demo;
import java.lang.reflect.*;
private String name;
private int age;
public static void main(String[] args) {


Class<?>obj = Main.class;
//System.out.println(obj.getName());
// for(Method method : obj.getDeclaredMethods()){
//  System.out.println(method.getName());
// }


for(Field field : obj.getDeclaredFields()){
System.out.println(field.getName());   
}
}


