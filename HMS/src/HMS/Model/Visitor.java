package HMS.Model;

import java.time.LocalDateTime;

public class Visitor {

    public String visitorId;
    public String studentId;
    public LocalDateTime entryTime;

    public Visitor(String visitorId,String studentId){
        this.visitorId=visitorId;
        this.studentId=studentId;
        this.entryTime=LocalDateTime.now();
    }
}