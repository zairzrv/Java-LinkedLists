package q02;

import java.util.Iterator;

public class TWOrderedListApp {

    public static void main(String[] args) {
        Integer[] inputArray = {2, 8, 6, 4, 7, 6, 32, 6, 8, 10, 11};
        Integer[] removeArray = {4, 6, 15, 12, 90};

        TWOrderedList<Integer> list = new TWOrderedList<>();

        for(Integer i: inputArray){
            list.add(i);
        }
        System.out.println("The initial ordered list: ");
        Iterator<Integer> iter1 = list.iterator();
        while (iter1.hasNext()){
            System.out.println(iter1.next());
        }

        System.out.println("\nRemoving operations:");
       
        for(Integer i: removeArray){
            Iterator<Integer> iter2 = list.iterator();
            int removeCount = 0;
           while(iter2.hasNext()){
            Integer cur = iter2.next();
                if(cur.equals(i)){
                    iter2.remove();
                    removeCount++;
                }
            }
            if(removeCount > 0){
                System.out.println("Remove element " + i + " is successful.");
                }
                else
                System.out.println("Remove element " + i + " is failed.");
        }   

        System.out.println("\nThe updated ordered list is: ");
        Iterator<Integer> iter = list.iterator();
        while(iter.hasNext()){
            System.out.println(iter.next());
        }


    }

}
