package HMS.Model;

public class Action {

	 public String type;
	    public String studentId;
	    public String roomId;
	    public boolean emergency;

	    public Action(String type,String studentId,String roomId,boolean emergency){
	        this.type=type;
	        this.studentId=studentId;
	        this.roomId=roomId;
	        this.emergency=emergency;
	    }
	}
