package q03;

public class TWDoubleLinkedListApp2 {

    public static void main(String[] args){
        System.out.println("Name: Zair Ruiz Velazquez");
        System.out.println("Answers for Assignment 04: q03(g):\n");

        ReadData reader = new ReadData();

        TWDoubleLinkedList<CompanyUSA> aList = new TWDoubleLinkedList<>();
        reader.readFile("companyList1.txt", aList, 0);

        System.out.print("Initial double linked list iterating forward:\n");
        aList.iterateForward();
        System.out.print("\nInitial double linked list iterating backward:\n");
        aList.iterateBackward();

        System.out.println("\nNumber of nodes in the list: " + aList.getSize());
        System.out.println(aList.getIndexNodeData(0).toString());
        System.out.println(aList.getIndexNodeData(3).toString());
        System.out.println(aList.getIndexNodeData(8).toString());
        aList.getIndexNodeData(9);
        System.out.println("Node with index 9: null");

        System.out.println();
        aList.removeNodeAtIndex(0);
        aList.removeNodeAtIndex(3);
        aList.removeNodeAtIndex(5);
        aList.removeNodeAtIndex(6);

        System.out.print("\n(1) Updated double linked list iterating forward:\n");
        aList.iterateForward();

        System.out.print("\n(1) Updated double linked list iterating backward:\n");
        aList.iterateBackward();

        System.out.print("\n(1) Updated double linked list iterating backward:\n");
        aList.iterateBackward();

        System.out.print("\n(1) Updated double linked list iterating forward:\n");
        aList.iterateForward();

        System.out.println("\nUpdating node with index 1");

        aList.getIndexNodeData(0).updateName("New Company 1");
        aList.getIndexNodeData(0).updateAddress("New Address 1 USA");
        aList.getIndexNodeData(0).updateEmployeeNum(20000);
        aList.getIndexNodeData(0).updateProfit(2000.5);
        aList.getIndexNodeData(0).updateRevenue(aList.getIndexNodeData(0).getRevenue() + 50000.2);

        System.out.print("\n(2) Updated double linked list iterating forward:\n");
        aList.iterateForward();

        System.out.print("\n(2) Updated double linked list iterating backward:\n");
        aList.iterateBackward();


        System.out.println("\n---------------------------------------------------\n");
    }

}
