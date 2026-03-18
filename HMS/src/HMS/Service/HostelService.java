package HMS.Service;

import java.util.*;
import HMS.Model.*;
import HMS.Exceptions.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
public class HostelService {

    Map<String, Student> students = new HashMap<>();
    Map<String, List<Room>> floors = new LinkedHashMap<>();

    PriorityQueue<Complaint> complaintPQ =
            new PriorityQueue<>(Comparator.comparing(Complaint::isEmergency).reversed());
    Map<String, List<Complaint>> complaintHistory = new HashMap<>();

    Map<String, Visitor> visitors = new HashMap<>();

    Stack<Action> undoStack = new Stack<>();

    public HostelService() {
        initializeRooms();
        loadStudentsFromCSV();
    }
    public void loadStudentsFromCSV() {

        try {

            Scanner file = new Scanner(new java.io.File("hostel_full_report.csv"));

            if(file.hasNextLine())
                file.nextLine(); // skip header

            while(file.hasNextLine()) {

                String line = file.nextLine();
                String[] data = line.split(",");

                String id = data[0];
                String name = data[1];
                String dept = data[2];
                int year = Integer.parseInt(data[3]);

                Student s = new Student(id, name, 0, "", dept, year);

                students.put(id, s);
            }

            file.close();

            System.out.println("Students loaded from CSV");

        } catch(Exception e) {

            System.out.println("No previous student data found");

        }
    }

    
    // ================= INITIALIZE FLOORS =================
    private void initializeRooms() {

        char floor = 'A';

        for (int i = 0; i < 10; i++) { // 10 floors

            List<Room> roomList = new ArrayList<>();

            for (int r = 1; r <= 100; r++) { // 100 rooms

                roomList.add(new Room("" + floor, String.format("%03d", r)));

            }

            floors.put("" + floor, roomList);

            floor++;
        }
    }

    // ================= ADD STUDENT =================
    public void addStudent(Student s) throws DuplicateStudentException {

        if (students.containsKey(s.getStudentId())) {
            throw new DuplicateStudentException("Student already exists");
        }

        students.put(s.getStudentId(), s);
    }

    // ================= REMOVE STUDENT =================
    public void removeStudent(String id) throws InvalidStudentException {

        if (!students.containsKey(id))
            throw new InvalidStudentException("Student not found");

        students.remove(id);
    }

    // ================= LIST STUDENTS =================
    public void listStudents() {

        if (students.isEmpty()) {
            System.out.println("No students available");
            return;
        }

        for (Student s : students.values()) {
            System.out.println(s);
        }
    }

    // ================= SEARCH STUDENT =================
    public void searchStudent(String id) throws InvalidStudentException {

        Student s = students.get(id);

        if (s == null)
            throw new InvalidStudentException("Student not found");

        System.out.println(s);
    }

    // ================= SHOW FLOORS =================
    public void showFloors() {

        System.out.println("Available Floors: A B C D E F G H I J");
    }

    // ================= LIST ROOMS =================
    public void listRooms(String floor) {

        List<Room> list = floors.get(floor);

        if (list == null) {
            System.out.println("Invalid floor");
            return;
        }

        for (Room r : list) {
            System.out.println(r.display());
        }
    }

    // ================= VACANT ROOMS =================
    public void showVacantRooms() {

        for (String f : floors.keySet()) {

            System.out.println("\nFloor " + f);

            for (Room r : floors.get(f)) {

                if (r.isAvailable()) {
                    System.out.println(r.display());
                }
            }
        }
    }

    // ================= ROOM ALLOT =================
    public void manualAllot(String sid, String floor, String roomNo)
            throws InvalidStudentException, RoomNotAvailableException {

        if (!students.containsKey(sid))
            throw new InvalidStudentException("Student not found");

        String roomId = floor + String.format("%03d", Integer.parseInt(roomNo));

        for (Room r : floors.get(floor)) {

            if (r.getRoomId().equals(roomId)) {

                if (!r.isAvailable())
                    throw new RoomNotAvailableException("Room Full");

                r.allot();

                Student s = students.get(sid);

                s.setRoomId(roomId);

                undoStack.push(new Action("ROOM", sid, roomId, false));

                System.out.println("Room allotted: " + roomId);

                return;
            }
        }

        System.out.println("Room not found");
    }

    // ================= ROOM TRANSFER =================
    public void transferRoom(String sid, String floor, String roomNo)
            throws InvalidStudentException, RoomNotAvailableException {

        Student s = students.get(sid);

        if (s == null)
            throw new InvalidStudentException("Student not found");

        String oldRoom = s.getRoomId();

        // release old room
        if (!oldRoom.equals("NOT ALLOTTED")) {

            String oldFloor = oldRoom.substring(0,1);

            for (Room r : floors.get(oldFloor)) {

                if (r.getRoomId().equals(oldRoom)) {

                    r.release();
                    break;
                }
            }
        }

        // allot new room
        manualAllot(sid, floor, roomNo);

        System.out.println("Room transferred successfully");
    }

    // ================= REGISTER COMPLAINT =================
    public void registerComplaint(String sid, boolean emergency)
            throws InvalidStudentException {

        if (!students.containsKey(sid))
            throw new InvalidStudentException("Student not found");

        Complaint c = new Complaint(sid, emergency);

        complaintPQ.add(c); // Heap insertion

        complaintHistory.putIfAbsent(sid, new ArrayList<>());
        complaintHistory.get(sid).add(c);

        undoStack.push(new Action("COMPLAINT", sid, "", emergency));

        System.out.println("Complaint registered");
    }

    // ================= PROCESS COMPLAINT =================
    public void processComplaint() throws ComplaintQueueEmptyException {

        if (complaintPQ.isEmpty())
            throw new ComplaintQueueEmptyException("No complaints");

        Complaint c = complaintPQ.poll(); // Heap removal

        c.solved = true;

        System.out.println("Complaint resolved for " + c.studentId +
                (c.emergency ? " (Emergency)" : " (Normal)"));
    }
    // ================= VISITOR ENTRY =================
    public void visitorEntry(String vid, String sid)
            throws InvalidStudentException {

        if (!students.containsKey(sid))
            throw new InvalidStudentException("Student not found");

        visitors.put(vid, new Visitor(vid, sid));

        System.out.println("Visitor entered");
    }

    // ================= VISITOR EXIT =================
    public void visitorExit(String vid)
            throws VisitorNotFoundException {

        if (!visitors.containsKey(vid))
            throw new VisitorNotFoundException("Visitor not found");

        visitors.remove(vid);

        System.out.println("Visitor exited");
    }

    // ================= HOSTEL BILL =================
    public void hostelBill(String sid) throws InvalidStudentException {

        Student s = students.get(sid);

        if (s == null)
            throw new InvalidStudentException("Student not found");

        // Hostel fee should be added only once
        if (s.getDues() >= 150000) {

            System.out.println("Hostel fee already added for this student");
            return;
        }

        double bill = 150000;

        s.addDues(bill);

        System.out.println("Hostel fee added: ₹" + bill);
    }
    // ================= ELECTRICITY BILL =================
    public void electricityBill(String sid, int units)
            throws InvalidStudentException {

        Student s = students.get(sid);

        if (s == null)
            throw new InvalidStudentException("Student not found");

        double bill = units * 8;   // ₹8 per unit

        s.addDues(bill);

        System.out.println("Electricity bill added ₹" + bill);
    }
    // ================= ANALYTICS =================
    public void analytics() {

        System.out.println("Total Students       : " + students.size());
        int emergency = 0;
        int normal = 0;

        for(Complaint c : complaintPQ){
            if(c.emergency)
                emergency++;
            else
                normal++;
        }

        System.out.println("Emergency Complaints : " + emergency);
        System.out.println("Normal Complaints    : " + normal);
        System.out.println("Visitors Inside      : " + visitors.size());
    }

    // ================= UNDO =================
    public void undoLastAction() {

        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo");
            return;
        }

        Action a = undoStack.pop();

        if (a.type.equals("ROOM")) {

            Student s = students.get(a.studentId);

            if (s != null) {

                s.setRoomId("NOT ALLOTTED");
            }

            System.out.println("Room allotment undone");
        }

        else if (a.type.equals("COMPLAINT")) {

            if (!complaintPQ.isEmpty()) {
                complaintPQ.poll();   // remove highest priority complaint
            }

            System.out.println("Complaint removed");
        }
    }

    // ================= VIEW COMPLAINTS =================
    public void viewComplaintsByStudentId(String sid) {

        System.out.println("\nComplaints for student " + sid);

        for (Complaint c : complaintPQ) {

            if (c.studentId.equals(sid)) {

                if (c.emergency)
                    System.out.println("Emergency complaint registered");

                else
                    System.out.println("Normal complaint registered");
            }
        }
    }
     // ================= CSV FILE =================
    public void exportFullReportCSV() {

        try {

        	FileWriter writer = new FileWriter("src/hostel_full_report.csv", true);
        	File file = new File("src/hostel_full_report.csv");
        	boolean exists = file.exists();

        	if(file.length() == 0){
        	    writer.append("StudentID,Name,Department,Year,HostelFee,ElectricityBill,TotalDue,Visitors,Complaint,Emergency,Solved\n");
        	}
            for(Student s : students.values()) {

                String visitorsList = "";
                String complaintText = "";
                String emergencyStatus = "";
                String solvedStatus = "";

                // -------- Visitors for this student --------
                for(Visitor v : visitors.values()) {

                    if(v.studentId.equals(s.getStudentId())) {

                        visitorsList += v.visitorId + " ";
                    }
                }

                // -------- Complaints for this student --------
                if(complaintHistory.containsKey(s.getStudentId())){

                    List<Complaint> list = complaintHistory.get(s.getStudentId());

                    for(Complaint c : list){

                        complaintText = "Complaint Registered";

                        emergencyStatus = c.emergency ? "YES" : "NO";

                        solvedStatus = c.solved ? "YES" : "NO";
                    }
                }
                double total = s.getDues();

                double hostelFee = 150000;
                double electricity = total - hostelFee;

                if(electricity < 0)
                    electricity = 0;

                writer.append(s.getStudentId()).append(",");
                writer.append(s.getName()).append(",");
                writer.append(s.getDepartment()).append(",");
                writer.append(String.valueOf(s.getYear())).append(",");
                writer.append(String.valueOf(hostelFee)).append(",");
                writer.append(String.valueOf(electricity)).append(",");
                writer.append(String.valueOf(total)).append(",");
                writer.append(visitorsList).append(",");
                writer.append(complaintText).append(",");
                writer.append(emergencyStatus).append(",");
                writer.append(solvedStatus).append("\n");

            }

            writer.flush();
            writer.close();

            System.out.println("Full hostel report exported to hostel_full_report.csv");
        }

        catch(IOException e) {
            System.out.println("Error exporting report: " + e.getMessage());
        }
    }
}