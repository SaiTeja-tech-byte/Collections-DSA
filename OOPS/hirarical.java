package OOPS;



public class hirarical {
    class Mother{
        void display(){
            System.out.println("silky hair");
        }
    }
    class son extends Mother{
        void display(){
            System.out.println("silky hair"+" , "+"Intelligent");
        }
    }
    class daughter extends Mother{
        void display(){
            System.out.println("silky hair"+" , "+"Buetyfull");
        }
    }
public static void main(String[] args) {
    hirarical obj = new hirarical();
    Mother m=obj.new Mother();
    m.display();
    son s=obj.new son();
    s.display();
    daughter d= obj.new daughter();
    d.display();
}
}