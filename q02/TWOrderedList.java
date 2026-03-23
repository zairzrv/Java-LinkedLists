package q02;

import java.util.LinkedList;
import java.util.Iterator;

public class TWOrderedList <E extends Comparable<E>>{ 
    
    LinkedList<E> theList;

    public TWOrderedList(){
        theList = new LinkedList<E>();
    }
    
    public void add(E obj){
        theList.add(obj);
    }

    public Iterator<E> iterator(){
        return theList.iterator();
    }

    public boolean remove(E obj){
        return theList.remove(obj);
    }

}
