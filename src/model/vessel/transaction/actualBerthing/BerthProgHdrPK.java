package model.vessel.transaction.actualBerthing;

import java.io.Serializable;
import java.util.Date;

public class BerthProgHdrPK  implements Serializable {


	private static final long serialVersionUID = 1L;

	private Date meeting_date;
	private String meeting_amd_no;
	
	
	public BerthProgHdrPK() {super();}

	public BerthProgHdrPK(Date meeting_date, String meeting_amd_no) {
		super();
		this.meeting_date = meeting_date;
		this.meeting_amd_no = meeting_amd_no;
	}

	
	public int hashCode() {
        return (int) meeting_date.hashCode() + meeting_amd_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof BerthProgHdrPK)) return false;
       
        BerthProgHdrPK pk = (BerthProgHdrPK) obj;
        return pk.meeting_date.equals(meeting_date) && pk.meeting_amd_no.equals(meeting_amd_no);
    }

	public Date getMeeting_date() {
		return meeting_date;
	}

	public void setMeeting_date(Date meeting_date) {
		this.meeting_date = meeting_date;
	}

	public String getMeeting_amd_no() {
		return meeting_amd_no;
	}

	public void setMeeting_amd_no(String meeting_amd_no) {
		this.meeting_amd_no = meeting_amd_no;
	}

}
