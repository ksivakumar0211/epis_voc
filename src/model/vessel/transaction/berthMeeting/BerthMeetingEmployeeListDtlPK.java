package model.vessel.transaction.berthMeeting;

import java.io.Serializable;

public class BerthMeetingEmployeeListDtlPK  implements Serializable {


	private static final long serialVersionUID = 1L;

	
	private String berth_meeting_no;
	private String berth_meeting_amd_no;
	private String emp_id;
	
	
	public int hashCode() {
        return (int) berth_meeting_no.hashCode() + berth_meeting_amd_no.hashCode() + emp_id.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof BerthMeetingEmployeeListDtlPK)) return false;
        BerthMeetingEmployeeListDtlPK pk = (BerthMeetingEmployeeListDtlPK) obj;
        return pk.berth_meeting_no.equals(berth_meeting_no) && pk.berth_meeting_amd_no.equals(berth_meeting_amd_no) && pk.emp_id.equals(emp_id);
    }
    
	
	public BerthMeetingEmployeeListDtlPK() {super();}

	public BerthMeetingEmployeeListDtlPK(String berth_meeting_no, String berth_meeting_amd_no,String emp_id) {
		super();
		this.berth_meeting_no = berth_meeting_no;
		this.berth_meeting_amd_no = berth_meeting_amd_no;
		this.emp_id = emp_id;
	}
		
	public String getBerth_meeting_no() {
		return berth_meeting_no;
	}

	public void setBerth_meeting_no(String berth_meeting_no) {
		this.berth_meeting_no = berth_meeting_no;
	}

	public String getBerth_meeting_amd_no() {
		return berth_meeting_amd_no;
	}

	public void setBerth_meeting_amd_no(String berth_meeting_amd_no) {
		this.berth_meeting_amd_no = berth_meeting_amd_no;
	}

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}

}
