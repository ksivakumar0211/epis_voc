package model.vessel.transaction.vesselAssessment;

import java.io.Serializable;



public class VesselAssessmentDetailLevyPK  implements Serializable{
	
	private static final long serialVersionUID = 1L;

	private String levy_sl_no;

    private String bill_asst_no;
    
    private String asst_sl_no;
    



	public VesselAssessmentDetailLevyPK() {super();}

	public VesselAssessmentDetailLevyPK(String levy_sl_no, String bill_asst_no, String asst_sl_no ) {
		super();
		this.levy_sl_no = levy_sl_no;
		this.bill_asst_no = bill_asst_no;
		this.asst_sl_no = asst_sl_no;
	}


	public String getLevy_sl_no() {
		return levy_sl_no;
	}

	public void setLevy_sl_no(String levy_sl_no) {
		this.levy_sl_no = levy_sl_no;
	}

	public String getBill_asst_no() {
		return bill_asst_no;
	}

	public void setBill_asst_no(String bill_asst_no) {
		this.bill_asst_no = bill_asst_no;
	}

	public String getAsst_sl_no() {
		return asst_sl_no;
	}

	public void setAsst_sl_no(String asst_sl_no) {
		this.asst_sl_no = asst_sl_no;
	}

	public int hashCode() {
        return (int) levy_sl_no.hashCode() + bill_asst_no.hashCode()+ asst_sl_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof VesselAssessmentDetailLevyPK)) return false;
        VesselAssessmentDetailLevyPK pk = (VesselAssessmentDetailLevyPK) obj;
        return pk.levy_sl_no.equals(levy_sl_no) && pk.bill_asst_no.equals(bill_asst_no) && pk.asst_sl_no.equals(asst_sl_no);
    }

}
