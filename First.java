import java.util.LinkedList;

public class First{
    public static void main(String[] args) {
        //LinkedList
        LinkedList<Integer> list1=new LinkedList<>();
        list1.add(1); //add  at END
        list1.add(0 , 0);
        list1.addFirst(-1);
        list1.add(2);
        for(int num:list1){
            System.out.print(num+"->");
        }
        System.out.println();
      System.out.println(list1.peek()); 
    }
}