package model.portOperation.transaction.stowagePlanning;

import java.io.Serializable;

public class StowagePlanningDtlPK implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private String dtl_sl_number;
	private String stopln_document_number;
	private String stopln_amendment_number;
	
	public StowagePlanningDtlPK()	//No argument constructor 
	{
		super();					//invokes the constructor of the parent class.
	}
	
	public StowagePlanningDtlPK(String dtln, String stdn, String stan) //Two argument constructor
	{
		super();
		this.dtl_sl_number = dtln;
		this.stopln_document_number = stdn;
		this.stopln_amendment_number = stan;
	}
	
	public int hashCode()
	{
		return (int) dtl_sl_number.hashCode() + stopln_document_number.hashCode() +  stopln_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof StowagePlanningDtlPK)) return false;
		
		StowagePlanningDtlPK pk = (StowagePlanningDtlPK) obj;
        return pk.dtl_sl_number.equals(dtl_sl_number) && pk.stopln_document_number.equals(stopln_document_number) 
        		&& pk.stopln_amendment_number.equals(stopln_amendment_number);
	}

	public String getDtl_sl_number() {
		return dtl_sl_number;
	}

	public void setDtl_sl_number(String dtl_sl_number) {
		this.dtl_sl_number = dtl_sl_number;
	}

	public String getStopln_document_number() {
		return stopln_document_number;
	}

	public void setStopln_document_number(String stopln_document_number) {
		this.stopln_document_number = stopln_document_number;
	}

	public String getStopln_amendment_number() {
		return stopln_amendment_number;
	}

	public void setStopln_amendment_number(String stopln_amendment_number) {
		this.stopln_amendment_number = stopln_amendment_number;
	}	
}
