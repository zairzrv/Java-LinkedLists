package q03;

public class TWDoubleLinkedListApp1 {

	public static void main(String[] args) {
		System.out.println("Name: Zair Ruiz Velazquez");
		System.out.println("Answers for Assignment 04: q03(d):\n");

		ReadData reader = new ReadData();

		TWDoubleLinkedList<CompanyUSA> aList = new TWDoubleLinkedList<>();
		reader.readFile("companyList1.txt", aList, 0);

		System.out.print("Initial double linked list iterating forward:\n");
		aList.iterateForward();
		System.out.print("\nInitial double linked list iterating backward:\n");
		aList.iterateBackward();

		reader.readFile("companyList2.txt", aList, 1);
		System.out.print("\n(1) Updated double linked list iterating forward:\n");
		aList.iterateForward();
		System.out.print("\n(1) Updated double linked list iterating backward:\n");
		aList.iterateBackward();

		aList.removeFirst();
		aList.removeLast();
		aList.removeFirst();
		aList.removeLast();
		System.out.print("\n(2) Updated double linked list iterating forward:\n");
		aList.iterateForward();
		System.out.print("\n(2) Updated double linked list iterating backward:\n");
		aList.iterateBackward();


		System.out.println("\n---------------------------------------------------\n");
	}
}