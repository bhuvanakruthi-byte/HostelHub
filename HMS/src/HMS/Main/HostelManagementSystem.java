package HMS.Main;

import java.util.Scanner;

import HMS.Model.Student;
import HMS.Service.HostelService;

public class HostelManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HostelService service = new HostelService();

        while (true) {

            try {

                System.out.println("\n===== HOSTEL MENU =====");
                System.out.println("1  Add Student");
                System.out.println("2  Remove Student");
                System.out.println("3  List Students");
                System.out.println("4  Register Complaint");
                System.out.println("5  Process Complaint");
                System.out.println("6  Hostel Bill");
                System.out.println("7  Electricity Bill");
                System.out.println("8  Visitor Entry");
                System.out.println("9  Visitor Exit");
                System.out.println("10 Analytics");
                System.out.println("11 Show Floors");
                System.out.println("12 List Rooms");
                System.out.println("13 Manual Room Allot");
                System.out.println("14 Vacant Rooms");
                System.out.println("15 Search Student");
                System.out.println("16 Room Transfer");
                System.out.println("17 Undo Last Operation");
                System.out.println("18 Check Student Complaints");
                System.out.println("0  Exit");

                System.out.print("Choice: ");
                int ch = Integer.parseInt(sc.nextLine());

                switch (ch) {

                case 1:

                    System.out.print("Student ID: ");
                    String id = sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Year: ");
                    int year = Integer.parseInt(sc.nextLine());

                    service.addStudent(new Student(id, name, age, gender, dept, year));
                    System.out.println("Student Added Successfully");

                    break;

                case 2:

                    System.out.print("Student ID to remove: ");
                    String removeId = sc.nextLine();

                    service.removeStudent(removeId);
                    System.out.println("Student Removed Successfully");

                    break;

                case 3:

                    service.listStudents();
                    break;

                case 4:

                    System.out.print("Student ID: ");
                    String sid = sc.nextLine();

                    System.out.print("Is this emergency? (y/n): ");
                    boolean emergency = sc.nextLine().equalsIgnoreCase("y");

                    service.registerComplaint(sid, emergency);

                    break;

                case 5:

                    service.processComplaint();
                    break;

                case 6:

                    System.out.print("Student ID: ");
                    String billId = sc.nextLine();

                    service.hostelBill(billId);
                    break;

                case 7:

                    System.out.print("Student ID: ");
                    String elecId = sc.nextLine();

                    System.out.print("Units Consumed: ");
                    int units = Integer.parseInt(sc.nextLine());

                    service.electricityBill(elecId, units);
                    break;

                case 8:

                    System.out.print("Visitor ID: ");
                    String vid = sc.nextLine();

                    System.out.print("Student ID to visit: ");
                    String vsid = sc.nextLine();

                    service.visitorEntry(vid, vsid);
                    System.out.println("Visitor Entered");

                    break;

                case 9:

                    System.out.print("Visitor ID to exit: ");
                    String exitVid = sc.nextLine();

                    service.visitorExit(exitVid);
                    System.out.println("Visitor Exited");

                    break;

                case 10:

                    service.analytics();
                    break;

                case 11:

                    service.showFloors();
                    break;

                case 12:

                    System.out.print("Enter Floor (A-J): ");
                    String floor = sc.nextLine().toUpperCase();

                    service.listRooms(floor);
                    break;

                case 13:

                    System.out.print("Student ID: ");
                    String allotId = sc.nextLine();

                    System.out.print("Floor: ");
                    String afloor = sc.nextLine().toUpperCase();

                    System.out.print("Room Number: ");
                    String roomNo = sc.nextLine();

                    service.manualAllot(allotId, afloor, roomNo);

                    break;

                case 14:

                    service.showVacantRooms();
                    break;

                case 15:

                    System.out.print("Student ID to search: ");
                    String searchId = sc.nextLine();

                    service.searchStudent(searchId);
                    break;

                case 16:

                    System.out.print("Student ID: ");
                    String tid = sc.nextLine();

                    System.out.print("New Floor: ");
                    String tfloor = sc.nextLine().toUpperCase();

                    System.out.print("New Room Number: ");
                    String troom = sc.nextLine();

                    service.transferRoom(tid, tfloor, troom);

                    break;

                case 17:

                    service.undoLastAction();
                    break;

                case 18:

                    System.out.print("Enter Student ID: ");
                    String cid = sc.nextLine();

                    service.viewComplaintsByStudentId(cid);
                    break;

                case 0:

                    service.exportFullReportCSV();
                    System.out.println("Full hostel report exported to Excel");
                    return;

                default:

                    System.out.println("Invalid Choice");
                }

            } catch (Exception e) {

                System.out.println("ERROR: " + e.getMessage());
            }

        }

    }
}