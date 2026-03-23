package q03;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadData {
    // This method will accept the file name to read as a parameter for an unknown
    // number of Notebook
    // data from a file called notebooks.txt (you can find this data file in the
    // folder check_code)
    // into the array listOfNotebooks in the same class and handle any exceptions.
    // Each item in the file has the following format, one immediately after the
    // other.
    // <serialNo>
    // <brandName>
    // <screenSize> <price> <quantity>

    // In this method, you must save the read items (serialNo, brandName,
    // screenSize, price, and quantity)
    // to the corresponding listOfNotebooks' elements.
    public void readFile(String filename, TWDoubleLinkedList<CompanyUSA> aList, int channel) {
        int rank, employeeNum;
        double revenue, profit;
        String name, sector, address;

        try {
            File file = new File(filename);
            Scanner scan = new Scanner(file);

            while (scan.hasNext()) {
                rank = scan.nextInt();
                scan.nextLine();
                name = scan.nextLine();
                sector = scan.nextLine();
                address = scan.nextLine();
                revenue = scan.nextDouble();
                profit = scan.nextDouble();
                employeeNum = scan.nextInt();
                if (channel == 0) {
                    aList.addLast(new CompanyUSA(rank, name, sector, address, revenue, profit, employeeNum));
                } else {
                    aList.addFirst(new CompanyUSA(rank, name, sector, address, revenue, profit, employeeNum));
                }
            }
            scan.close();
        } catch (FileNotFoundException e) {
            System.out.println(e);
        }
    }
}
