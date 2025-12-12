/*********************************************************************
*
* File Name:				ReasonMasterEBean.java
* Date of Creation:		    27-APR-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.portOperation.master.reasonMaster;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.transaction.cargologsheet.CargoLogSheetEquipmentDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetStoppageDetailEBean;
import model.util.IAuditEBean;


@Entity
@Table(name="PO_M_REASON") 

public class ReasonMasterEBean implements IAuditEBean, Serializable
{
private static final long serialVersionUID = 1L;
	
	@Id private String reason_cd; // PK
	
	private String reason_type_cd;
	private String reason_desc;
	private String del_flag;
	/* Added by Soumita as instructed */
	private String reason_no;
	private String authorised_by;
	/* Adding Ends */
	
	/* Added By Sumoy */
	private String ipa_reason_type_cd;
	/* Added By Sumoy */
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String reason_option;
	@Transient private String reason_option_desc;
	
	@Transient
	private String delFlagDesc;
	
	@Transient
	private String reasonTypeDesc;

	//Ayan Start
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "reason_cd")
		@Transient private CargoLogSheetStoppageDetailEBean stoppageBean;
		
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "reason_cd")
		@Transient private CargoLogSheetEquipmentDetailEBean logSheetEquipDetailBean;
		
	//Ayan End
	
	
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

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	
	public String getReasonTypeDesc() {
		if(this.reason_type_cd != null)
		{
			if(this.reason_type_cd.equals("P"))
				return "Port";
			else 
				if(this.reason_type_cd.equals("N"))
					return "Non-Port";
				else
					return "...";
		}
		return reasonTypeDesc;
	}

	public void setReasonTypeDesc(String reasonTypeDesc) {
		this.reasonTypeDesc = reasonTypeDesc;
	}

	public String getReason_cd() {
		return reason_cd;
	}

	public void setReason_cd(String reason_cd) {
		this.reason_cd = reason_cd;
	}

	public String getReason_type_cd() {
		return reason_type_cd;
	}

	public void setReason_type_cd(String reason_type_cd) {
		this.reason_type_cd = reason_type_cd;
	}

	public String getReason_desc() {
		return reason_desc;
	}

	public void setReason_desc(String reason_desc) {
		this.reason_desc = reason_desc;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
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

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public CargoLogSheetStoppageDetailEBean getStoppageBean() {
		return stoppageBean;
	}

	public void setStoppageBean(CargoLogSheetStoppageDetailEBean stoppageBean) {
		this.stoppageBean = stoppageBean;
	}

	public CargoLogSheetEquipmentDetailEBean getLogSheetEquipDetailBean() {
		return logSheetEquipDetailBean;
	}

	public void setLogSheetEquipDetailBean(
			CargoLogSheetEquipmentDetailEBean logSheetEquipDetailBean) {
		this.logSheetEquipDetailBean = logSheetEquipDetailBean;
	}
	/* Added By Soumita */
	
	public String getReason_no() {
		return reason_no;
	}

	public void setReason_no(String reason_no) {
		this.reason_no = reason_no;
	}

	public String getAuthorised_by() {
		return authorised_by;
	}

	public void setAuthorised_by(String authorised_by) {
		this.authorised_by = authorised_by;
	}

	public String getReason_option() {
		return reason_option;
	}

	public void setReason_option(String reason_option) {
		this.reason_option = reason_option;
	}

	public String getReason_option_desc() {
		if(this.reason_option != null)
		{
			if(this.reason_option.equals("P"))
				return "Port";
			if(this.reason_option.equals("A"))
				return "Agent";
		}
		return reason_option_desc;
	}

	public void setReason_option_desc(String reason_option_desc) {
		this.reason_option_desc = reason_option_desc;
	}
     
	/* Added By Sumoy */
	
	public String getIpa_reason_type_cd() {
		return ipa_reason_type_cd;
	}

	public void setIpa_reason_type_cd(String ipa_reason_type_cd) {
		this.ipa_reason_type_cd = ipa_reason_type_cd;
	}
	
	/* Added By Sumoy */
	
	
}
