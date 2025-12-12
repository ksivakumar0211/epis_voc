package model.vessel.transaction.berthPlanning;

import java.io.Serializable;

import model.vessel.transaction.detentionDetails.DetentionDetailsDtlPK;

public class BerthPlanningDtlPK  implements Serializable {


	private static final long serialVersionUID = 1L;

	private String vessel_no;
	private String plan_sl_no;
	private String plan_sl_amd_no;
	
	public BerthPlanningDtlPK() {super();}

	public BerthPlanningDtlPK(String vessel_no, String plan_sl_no, String plan_sl_amd_no) {
		super();
		this.vessel_no = vessel_no;
		this.plan_sl_no = plan_sl_no;
		this.plan_sl_amd_no = plan_sl_amd_no;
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
	
	public String getPlan_sl_amd_no() {
		return plan_sl_amd_no;
	}

	public void setPlan_sl_amd_no(String plan_sl_amd_no) {
		this.plan_sl_amd_no = plan_sl_amd_no;
	}
	
	
	public int hashCode() {
        return (int) vessel_no.hashCode() + plan_sl_no.hashCode() + plan_sl_amd_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof DetentionDetailsDtlPK)) return false;
        BerthPlanningDtlPK pk = (BerthPlanningDtlPK) obj;
        return pk.vessel_no.equals(vessel_no) && pk.plan_sl_no.equals(plan_sl_no) && pk.plan_sl_amd_no.equals(plan_sl_amd_no);
    }


}
