package model.containerOperations.master.handlingCharges;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;

@Entity

@Table(name="CT_M_SOR42_HANDLING_CHARGES")
public class HandlingChargesEBean implements IAuditEBean, Serializable {
	@Id
	private String handling_id;
	
	private String ct_length_in_foot ;

	private String rate;
	private String currency ;
	private String loading_status;
	private String origin ;
	private String hazardous;
	private String operations;
	
	private String gl_value;
	
	public String getGl_value() {
		return gl_value;
	}

	public void setGl_value(String gl_value) {
		this.gl_value = gl_value;
	}
	
	public String getHandling_id() {
		return handling_id;
	}

	public void setHandling_id(String handling_id) {
		this.handling_id = handling_id;
	}

	public String getCt_length_in_foot() {
		return ct_length_in_foot;
	}

	public void setCt_length_in_foot(String ct_length_in_foot) {
		this.ct_length_in_foot = ct_length_in_foot;
	}

	public String getRate() {
		return rate;
	}

	public void setRate(String rate) {
		this.rate = rate;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getLoading_status() {
		return loading_status;
	}

	public void setLoading_status(String loading_status) {
		this.loading_status = loading_status;
	}

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public String getHazardous() {
		return hazardous;
	}

	public void setHazardous(String hazardous) {
		this.hazardous = hazardous;
	}

	public String getOperations() {
		return operations;
	}

	public void setOperations(String operations) {
		this.operations = operations;
	}


	
	
	

	private String del_flag;
	
	@Transient
	private String delFlagDesc;

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("N"))
				return "Yes";
			else 
				if(this.del_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}

	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private static final long serialVersionUID = 1L;

	public HandlingChargesEBean() {
		super();
	}


	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public Date getCreated_on() {
		return created_on;
	}
		 
	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	
	public Date getModified_on() {
		return modified_on;
	}

	@Override
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}


	@Override
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	
	// Non-DB fields
	@Transient private String handlingOpeartionTypeList;
	@Transient private String loadingStatusList;
	@Transient private String vesselTypeList;
//	@Transient private String yesNoList;
	
	public String getHandlingOpeartionTypeList() {
		if(this.operations.equals("LDG"))
			return "Loading";
		if(this.operations.equals("ULD"))
			return "Unloading";
		if(this.operations.equals("TtB"))
			return "Trailer to Berth";
		if(this.operations.equals("BtT"))
			return "Berth to Trailer";
		else
			return handlingOpeartionTypeList;
	}

	public void setHandlingOpeartionTypeList(String handlingOpeartionTypeList) {
		this.handlingOpeartionTypeList = handlingOpeartionTypeList;
	}

	public String getLoadingStatusList() {
		if(this.loading_status != null)
		{
			if(this.loading_status.equals("E"))
				return "Empty";
			else 
				if(this.loading_status.equals("F"))
					return "Full";
				else
					return "...";
		}	
		return loadingStatusList;
	}

	public void setLoadingStatusList(String loadingStatusList) {
		this.loadingStatusList = loadingStatusList;
	}

	public String getVesselTypeList() {
		if(this.origin != null)
		{
			if(this.origin.equals("C"))
				return "Coastal";
			else 
				if(this.origin.equals("F"))
					return "Foreign";
				else
					return "...";
		}	
		return vesselTypeList;
	}

	public void setVesselTypeList(String vesselTypeList) {
		this.vesselTypeList = vesselTypeList;
	}
//
//	public String getYesNoList() {
//		if(this.hazardous != null)
//		{
//			if(this.hazardous.equals("Y"))
//				return "Yes";
//			else 
//				if(this.hazardous.equals("N"))
//					return "No";
//				else
//					return "...";
//		}	
//		return yesNoList;
//	}
//
//	public void setYesNoList(String yesNoList) {
//		this.yesNoList = yesNoList;
//	}
	
	
}
