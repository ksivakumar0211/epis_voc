package model.vessel.transaction.berthMeeting;

import java.io.Serializable;

public class BerthMeetingVoyageListDtlPK implements Serializable {
	
private static final long serialVersionUID = 1L;

	
	private String berth_meeting_no;
	private String berth_meeting_amd_no;
	private String vessel_no;
	private String plan_sl_no;
		
	public int hashCode() {
        return (int) berth_meeting_no.hashCode() + berth_meeting_amd_no.hashCode() + vessel_no.hashCode() + plan_sl_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof BerthMeetingVoyageListDtlPK)) return false;
        BerthMeetingVoyageListDtlPK pk = (BerthMeetingVoyageListDtlPK) obj;
        return pk.berth_meeting_no.equals(berth_meeting_no) && pk.berth_meeting_amd_no.equals(berth_meeting_amd_no) && pk.vessel_no.equals(vessel_no) && plan_sl_no.equals(plan_sl_no);
    }
	
    public BerthMeetingVoyageListDtlPK() {super();}

	public BerthMeetingVoyageListDtlPK(String berth_meeting_no, String berth_meeting_amd_no,String vessel_no,String plan_sl_no) {
		super();
		this.berth_meeting_no = berth_meeting_no;
		this.berth_meeting_amd_no = berth_meeting_amd_no;
		this.vessel_no = vessel_no;
		this.plan_sl_no = plan_sl_no;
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
