package ARRAYS;

public class StringBuilderDemo {
    public static void main(String[] args) {
        // Create StringBuilder with initial text
        StringBuilder sb = new StringBuilder("Hello");
 
        // 1. append()
        sb.append(" World");  
        System.out.println("append: " + sb);

        // 2. insert()
        sb.insert(6, "Java ");
        System.out.println("insert: " + sb);

        // 3. delete(start, end)
        sb.delete(6, 11); // removes "Java "
        System.out.println("delete: " + sb);

        // 4. deleteCharAt()
        sb.deleteCharAt(5); // removes space
        System.out.println("deleteCharAt: " + sb);

        // 5. replace(start, end, str)
        sb.replace(0, 5, "Hi");
        System.out.println("replace: " + sb);

        // 6. reverse()
        sb.reverse();
        System.out.println("reverse: " + sb);

        // 7. setCharAt()
        sb.setCharAt(0, 'Y');
        System.out.println("setCharAt: " + sb);

        // 8. capacity() and length()
        System.out.println("capacity: " + sb.capacity());
        System.out.println("length: " + sb.length());

        // 9. toString()
        String str = sb.toString();
        System.out.println("Converted back to String: " + str);
    }
}


//OUTPUT : 
// append: Hello World
// insert: Hello Java World
// delete: Hello World
// deleteCharAt: HelloWorld
// replace: HiWorld
// reverse: dlroWiH
// setCharAt: YlroWiH
// capacity: 21
// length: 7
// Converted back to String: YlroWiH
