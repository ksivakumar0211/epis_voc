package model.vessel.transaction.actualBerthing;

import java.io.Serializable;
import java.util.Date;

public class BerthProgForZoneBPK   implements Serializable {


	private static final long serialVersionUID = 1L;

	private Date meeting_date;
	private String meeting_amd_no;
	private String vessel_no;
	private String plan_sl_no;
	
	public BerthProgForZoneBPK() {super();}

	public BerthProgForZoneBPK(Date meeting_date, String meeting_amd_no,String vessel_no,String plan_sl_no) {
		super();
		this.meeting_date = meeting_date;
		this.meeting_amd_no = meeting_amd_no;
		this.vessel_no = vessel_no;
		this.plan_sl_no = plan_sl_no;
	}

	
	public int hashCode() {
        return (int) meeting_date.hashCode() + meeting_amd_no.hashCode() + vessel_no.hashCode() + plan_sl_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof BerthProgDtlPK)) return false;
       
        BerthProgForZoneBPK pk = (BerthProgForZoneBPK) obj;
        return pk.meeting_date.equals(meeting_date) && pk.meeting_amd_no.equals(meeting_amd_no) && pk.vessel_no.equals(vessel_no) && pk.plan_sl_no.equals(plan_sl_no);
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

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getPlan_sl_no() {
		return plan_sl_no;
	}

	public void setPlan_sl_no(String plan_sl_no) {
		this.plan_sl_no = plan_sl_no;
	}

}