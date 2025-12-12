package model.vessel.transaction.vesselAssessment;

import java.io.Serializable;

public class VesselAssessmentDetailExemptionPK implements Serializable{
	
	private static final long serialVersionUID = 1L;

	private String exmp_sl_no;

    private String bill_asst_no;
    
    private String asst_sl_no;
    



	public VesselAssessmentDetailExemptionPK() {super();}

	public VesselAssessmentDetailExemptionPK(String exmp_sl_no, String bill_asst_no, String asst_sl_no ) {
		super();
		this.exmp_sl_no = exmp_sl_no;
		this.bill_asst_no = bill_asst_no;
		this.asst_sl_no = asst_sl_no;
	}


	public String getExmp_sl_no() {
		return exmp_sl_no;
	}

	public void setExmp_sl_no(String exmp_sl_no) {
		this.exmp_sl_no = exmp_sl_no;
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
        return (int) exmp_sl_no.hashCode() + bill_asst_no.hashCode()+ asst_sl_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof VesselAssessmentDetailExemptionPK)) return false;
        VesselAssessmentDetailExemptionPK pk = (VesselAssessmentDetailExemptionPK) obj;
        return pk.exmp_sl_no.equals(exmp_sl_no) && pk.bill_asst_no.equals(bill_asst_no) && pk.asst_sl_no.equals(asst_sl_no);
    }

}
