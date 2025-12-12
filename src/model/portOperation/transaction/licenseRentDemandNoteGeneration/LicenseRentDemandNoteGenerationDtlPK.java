package model.portOperation.transaction.licenseRentDemandNoteGeneration;

import java.io.Serializable;

public class LicenseRentDemandNoteGenerationDtlPK implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String process_id;
	private String party_code;
	private String schedule_id;
	private String allotment_order_no;
	
	public LicenseRentDemandNoteGenerationDtlPK()		//No argument constructor 
	{
		super();						//invokes the constructor of the parent class.
	}
	
	public LicenseRentDemandNoteGenerationDtlPK(String process_id, String party_code, String schedule_id, String allotment_order_no) //Three argument constructor
	{
		super();
		this.process_id = process_id;
		this.party_code = party_code;
		this.schedule_id = schedule_id;
		this.allotment_order_no = allotment_order_no;
	}
	
	public int hashCode()
	{
		return (int) process_id.hashCode() +  party_code.hashCode() + schedule_id.hashCode() + allotment_order_no.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof LicenseRentDemandNoteGenerationDtlPK)) return false;
		
		LicenseRentDemandNoteGenerationDtlPK pk = (LicenseRentDemandNoteGenerationDtlPK) obj;
        return pk.process_id.equals(process_id) && pk.party_code.equals(party_code) && pk.schedule_id.equals(schedule_id) && pk.allotment_order_no.equals(allotment_order_no);
	}

	/*Getters And Setters*/
	
	public String getProcess_id() {
		return process_id;
	}

	public void setProcess_id(String process_id) {
		this.process_id = process_id;
	}

	public String getParty_code() {
		return party_code;
	}

	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}

	public String getSchedule_id() {
		return schedule_id;
	}

	public void setSchedule_id(String schedule_id) {
		this.schedule_id = schedule_id;
	}

	public String getAllotment_order_no() {
		return allotment_order_no;
	}

	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}

	
}
