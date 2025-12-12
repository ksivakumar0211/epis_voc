package model.vessel.transaction.berthMeeting;

import java.io.Serializable;

public class BerthMeetingHdrPK implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String berth_meeting_no;
	private String berth_meeting_amd_no;
	
	public BerthMeetingHdrPK() {super();}

	public BerthMeetingHdrPK(String berth_meeting_no, String berth_meeting_amd_no) {
		super();
		this.berth_meeting_no = berth_meeting_no;
		this.berth_meeting_amd_no = berth_meeting_amd_no;
	}
	
	public int hashCode() {
        return (int) berth_meeting_no.hashCode() + berth_meeting_amd_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof BerthMeetingHdrPK)) return false;
        BerthMeetingHdrPK pk = (BerthMeetingHdrPK) obj;
        return pk.berth_meeting_no.equals(berth_meeting_no) && pk.berth_meeting_amd_no.equals(berth_meeting_amd_no);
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

}
