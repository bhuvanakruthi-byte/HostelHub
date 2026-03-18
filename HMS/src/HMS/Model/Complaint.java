package HMS.Model;

public class Complaint implements Comparable<Complaint>{

    public String studentId;
    public boolean emergency;
    public boolean solved = false;
    public long time;

    public Complaint(String studentId, boolean emergency) {
        this.studentId = studentId;
        this.emergency = emergency;
        this.time = System.currentTimeMillis();
    }

    public boolean isEmergency() {
        return emergency;
    }

    @Override
    public int compareTo(Complaint o) {

        // Emergency complaints first
        if(this.emergency && !o.emergency)
            return -1;

        if(!this.emergency && o.emergency)
            return 1;

        // If same priority → earlier complaint first
        return Long.compare(this.time, o.time);
    }
}