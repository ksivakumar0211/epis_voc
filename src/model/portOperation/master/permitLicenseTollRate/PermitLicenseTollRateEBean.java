
/*********************************************************************
*
* File Name:				permitLicenseTollRateEBean.java
* Date of Creation:		    30-JUL-2012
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

package model.portOperation.master.permitLicenseTollRate;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.chlp.master.mdop.CHLPModeOfOperationEBean;
import model.portOperation.master.permitArea.PermitAreaEBean;
import model.portOperation.master.permitType.PermitTypeEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_M_PERMIT_LICENCE_TOLL_SOR") 
public class PermitLicenseTollRateEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id 
	private String sor_slab_id;		//PK
	private String pass_type;
	@Transient
	private String passTypeDesc;
	
	private String document_category;
	private String table_type;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumns({
		@JoinColumn(name="document_category", referencedColumnName="field_code", insertable=false, updatable=false),
		@JoinColumn(name="table_type", referencedColumnName="tabtype", insertable=false, updatable=false)
			})
	private TabdetRateViewEBean tabDetEBean;
	@Transient private String descript;		
	
	private String operation_type;
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "operation_type", insertable = false, updatable = false)
	private CHLPModeOfOperationEBean chlpModeOpEBean;
	@Transient private String operationType;	
	@Transient private String actDactFlag;	
	
	private String frequency_type;
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "frequency_type", insertable = false, updatable = false)
	private PermitTypeEBean permitTypEBean;
	@Transient private String frequencyType;	
	@Transient private String activeFlagFr;	
	
	private String area;
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "area", insertable = false, updatable = false)
	private PermitAreaEBean permitAreaEBean;
	@Transient private String permitArea;	
	@Transient private String activeFlagPermit;
	
	private String rate;
	private String denomination;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date effective_from;
	@Transient String effective_from_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date effective_to;
	@Transient String effective_to_s;
			
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String modified_by;
	
	
	/* Date-String field typecast start */
	public String getEffective_from_s() {
		return ModelUtil.dateYYYYToString(this.effective_from);		
	}

	public void setEffective_from_s(String effective_from_s) {
		this.effective_from=ModelUtil.stringToDateYYYY(effective_from_s);		
	}
	public String getEffective_to_s() {
		return ModelUtil.dateYYYYToString(this.effective_to);		
	}

	public void setEffective_to_s(String effective_to_s) {
		this.effective_to=ModelUtil.stringToDateYYYY(effective_to_s);		
	}
	/* Date-String field typecast end*/
	
	

	/************	One-to-one mapping	****************/
	
	public String getDescript() {
		if (this.tabDetEBean != null)
		{
			return this.tabDetEBean.getDescript();
		}
		return descript;
	}
	public void setDescript(String descript) {
		this.descript = descript;
	}
	
	public TabdetRateViewEBean getTabDetEBean() {
		return tabDetEBean;
	}
	public void setTabDetEBean(TabdetRateViewEBean tabDetEBean) {
		this.tabDetEBean = tabDetEBean;
	}
	//-------------------------------
	public String getOperationType() {
		if (this.chlpModeOpEBean != null)
		{
			return this.chlpModeOpEBean.getMode_of_operation();
		}
		return operationType;
	}
	public void setOperationType(String operationType) {
		this.operationType = operationType;
	}
	public String getActDactFlag() {
		if (this.chlpModeOpEBean != null)
		{
			return this.chlpModeOpEBean.getAct_deact_flag();
		}
		return actDactFlag;
	}
	public void setActDactFlag(String actDactFlag) {
		this.actDactFlag = actDactFlag;
	}
	public CHLPModeOfOperationEBean getChlpModeOpEBean() {
		return chlpModeOpEBean;
	}
	public void setChlpModeOpEBean(CHLPModeOfOperationEBean chlpModeOpEBean) {
		this.chlpModeOpEBean = chlpModeOpEBean;
	}
	//-------------------------------
	public String getFrequencyType() {
		if (this.permitTypEBean != null)
		{
			return this.permitTypEBean.getPermit_type_desc();
		}
		return frequencyType;
	}
	public void setFrequencyType(String frequencyType) {
		this.frequencyType = frequencyType;
	}
	public String getActiveFlagFr() {
		if (this.permitTypEBean != null)
		{
			return this.permitTypEBean.getActive_flag();
		}
		return activeFlagFr;
	}
	public void setActiveFlagFr(String activeFlagFr) {
		this.activeFlagFr = activeFlagFr;
	}
	public PermitTypeEBean getPermitTypEBean() {
		return permitTypEBean;
	}
	public void setPermitTypEBean(PermitTypeEBean permitTypEBean) {
		this.permitTypEBean = permitTypEBean;
	}
	//-------------------------------
	public String getPermitArea() {
		if (this.permitAreaEBean != null)
		{
			return this.permitAreaEBean.getPermit_area();
		}
		return permitArea;
	}
	public void setPermitArea(String permitArea) {
		this.permitArea = permitArea;
	}
	public String getActiveFlagPermit() {
		if (this.permitAreaEBean != null)
		{
			return this.permitAreaEBean.getActive_flag();
		}
		return activeFlagPermit;
	}
	public void setActiveFlagPermit(String activeFlagPermit) {
		this.activeFlagPermit = activeFlagPermit;
	}
	public PermitAreaEBean getPermitAreaEBean() {
		return permitAreaEBean;
	}
	public void setPermitAreaEBean(PermitAreaEBean permitAreaEBean) {
		this.permitAreaEBean = permitAreaEBean;
	}		
	/****************	END	***********************/
	
	/* ******** Drop down list initialization ******* */
		public String getPassTypeDesc() {
			if(this.pass_type != null)
			{
				if(this.pass_type.equals("P"))
					return "Permit";
				 else 
					 if(this.pass_type.equals("L"))
							return "License";
					else
						if(this.pass_type.equals("T"))
							return "Toll";
					else
						return "...";
			}
			return passTypeDesc;
		}
	
		public void setPassTypeDesc(String passTypeDesc) {
			this.passTypeDesc = passTypeDesc;
		}
	/* ***************** END ***************** */
	
	public String getSor_slab_id() {
		return sor_slab_id;
	}

	public void setSor_slab_id(String sor_slab_id) {
		this.sor_slab_id = sor_slab_id;
	}

	public String getPass_type() {
		return pass_type;
	}

	public void setPass_type(String pass_type) {
		this.pass_type = pass_type;
	}

	public String getDocument_category() {
		return document_category;
	}

	public void setDocument_category(String document_category) {
		this.document_category = document_category;
	}

	public String getOperation_type() {
		return operation_type;
	}

	public void setOperation_type(String operation_type) {
		this.operation_type = operation_type;
	}

	public String getFrequency_type() {
		return frequency_type;
	}

	public void setFrequency_type(String frequency_type) {
		this.frequency_type = frequency_type;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getRate() {
		return rate;
	}

	public void setRate(String rate) {
		this.rate = rate;
	}

	public String getDenomination() {
		return denomination;
	}

	public void setDenomination(String denomination) {
		this.denomination = denomination;
	}

	public Date getEffective_from() {
		return effective_from;
	}

	public void setEffective_from(Date effective_from) {
		this.effective_from = effective_from;
	}

	public Date getEffective_to() {
		return effective_to;
	}

	public void setEffective_to(Date effective_to) {
		this.effective_to = effective_to;
	}

	public String getTable_type() {
		return table_type;
	}

	public void setTable_type(String table_type) {
		this.table_type = table_type;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public Date getModified_on() {
		return modified_on;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	
}// End of EBean Class.
