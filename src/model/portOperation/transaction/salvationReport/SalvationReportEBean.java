/*********************************************************************
*
* File Name:				SalvationReportEBean.java
* Date of Creation:		    04-JUN-2012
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

package model.portOperation.transaction.salvationReport;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;

@Entity
@IdClass(SalvationReportPK.class)
@Table(name = "PO_T_SALVATION_REPORT_TR")
public class SalvationReportEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String salvation_document_no, salvation_amend_no; /* Composite PK */
	
	private String vcn_no;
	
	@Temporal(TemporalType.DATE)
	private Date salvation_date;
//	FOR NON - DB Field
	@Transient
	String salvation_date_s;
	
	private String salvage_qty;
	private String salvage_uom;
	private String ia_ea_flag;
	private String salvation_closer;
	private String salvation_activity;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String zone_id;				
	
	//Added new fields for Rework ON 21.08.2012. -PROSENJIT [As instructed by Shubhabrata da].
	private String ia_ea_no;
	private String item_no;
	@Temporal(TemporalType.DATE)
	private Date notifying_date;
//	FOR NON - DB Field
	@Transient
	String notifying_date_s;
	//End of Addition of new fields for Rework.
	
	
	@Transient
	private String iaEaFlagDesc,vesselName,salvageUOMDesc,salvationActivityDesc,cargoDesc;
	
	@Transient
	private String appType,agentName;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "salvage_uom", insertable = false, updatable = false)
	private UOMEBean uomEBean;
	
	/*  LOV METHOD HAS BEEN ADDED DUE TO REWORK ON 21.08.2012. -PROSENJIT [As instructed by Shubhabrata da] */
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumns({
		@JoinColumn(name="vcn_no", referencedColumnName="vcn", insertable=false, updatable=false),
		@JoinColumn(name="ia_ea_no", referencedColumnName="ia_ea_no", insertable=false, updatable=false)
			})
	private SalvationReportIaEaViewEBean iaEaViewEBean;
	/* End */
	
	public String getSalvation_document_no() {
		return salvation_document_no;
	}

	public void setSalvation_document_no(String salvation_document_no) {
		this.salvation_document_no = salvation_document_no;
	}

	public String getSalvation_amend_no() {
		return salvation_amend_no;
	}

	public void setSalvation_amend_no(String salvation_amend_no) {
		this.salvation_amend_no = salvation_amend_no;
	}

	public String getVcn_no() {
		return vcn_no;
	}

	public void setVcn_no(String vcn_no) {
		this.vcn_no = vcn_no;
	}

	public Date getSalvation_date() {
		return salvation_date;
	}

	public void setSalvation_date(Date salvation_date) {
		this.salvation_date = salvation_date;
	}

	public String getSalvation_date_s() {
		return ModelUtil.dateYYYYToString(this.salvation_date);
//		return salvation_date_s;
	}

	public void setSalvation_date_s(String salvation_date_s) {
		this.salvation_date = ModelUtil.stringToDateYYYY(salvation_date_s);
		this.salvation_date_s = salvation_date_s;
	}

	public String getSalvage_qty() {
		return salvage_qty;
	}

	public void setSalvage_qty(String salvage_qty) {
		this.salvage_qty = salvage_qty;
	}

	public String getSalvage_uom() {
		return salvage_uom;
	}

	public void setSalvage_uom(String salvage_uom) {
		this.salvage_uom = salvage_uom;
	}

	public String getIa_ea_flag() {
		return ia_ea_flag;
	}

	public void setIa_ea_flag(String ia_ea_flag) {
		this.ia_ea_flag = ia_ea_flag;
	}

	public String getSalvation_closer() {
		return salvation_closer;
	}

	public void setSalvation_closer(String salvation_closer) {
		this.salvation_closer = salvation_closer;
	}

	public String getSalvation_activity() {
		return salvation_activity;
	}

	public void setSalvation_activity(String salvation_activity) {
		this.salvation_activity = salvation_activity;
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

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getIaEaFlagDesc() {
		if(this.getIa_ea_flag() != null)
		{
			if(this.ia_ea_flag.equals("I"))
			{
				return "Import";
			}
			else if(this.ia_ea_flag.equals("E"))
			{
				return "Export";
			}
			else if(this.ia_ea_flag.equals("T"))
			{
				return "Transhipment";
			}
			else
			{
				return "...";
			}
		}
		return iaEaFlagDesc;
	}

	public void setIaEaFlagDesc(String iaEaFlagDesc) {
		this.iaEaFlagDesc = iaEaFlagDesc;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getSalvageUOMDesc() {
		if(this.uomEBean != null)
		{
			return this.uomEBean.getUom_desc();
		}
		return salvageUOMDesc;
	}

	public void setSalvageUOMDesc(String salvageUOMDesc) {
		this.salvageUOMDesc = salvageUOMDesc;
	}

	public UOMEBean getUomEBean() {
		return uomEBean;
	}

	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}

	public String getSalvationActivityDesc() {
		if(this.getSalvation_activity() != null)
		{
			if(this.getSalvation_activity().equals("N"))
				return "No";
			else if(this.getSalvation_activity().equals("Y"))
				return "Yes";
			else
				return "...";
		}
		return salvationActivityDesc;
	}

	public void setSalvationActivityDesc(String salvationActivityDesc) {
		this.salvationActivityDesc = salvationActivityDesc;
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getItem_no() {
		return item_no;
	}

	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}

	public Date getNotifying_date() {
		return notifying_date;
	}

	public void setNotifying_date(Date notifying_date) {
		this.notifying_date = notifying_date;
	}
	public String getNotifying_date_s(){
		this.notifying_date_s = ModelUtil.dateYYYYToString(this.notifying_date);
		return notifying_date_s;
	}

	public void setNotifying_date_s(String notifying_date_s) {
		this.notifying_date = ModelUtil.stringToDateYYYY(notifying_date_s);
		this.notifying_date_s = notifying_date_s;
	}

	public SalvationReportIaEaViewEBean getIaEaViewEBean() {
		return iaEaViewEBean;
	}

	public void setIaEaViewEBean(SalvationReportIaEaViewEBean iaEaViewEBean) {
		this.iaEaViewEBean = iaEaViewEBean;
	}
	//-------------------
	public String getCargoDesc() {
		if (this.iaEaViewEBean != null)
		{
			return this.iaEaViewEBean.getDescription_of_goods();
		}
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}
	//-------------------
		public String getAppType() {
			if (this.iaEaViewEBean != null)
			{
				return this.iaEaViewEBean.getApplication_type();
			}
			return appType;
		}
		public void setAppType(String appType) {
			this.appType = appType;
		}
		//-------------------
		public String getAgentName() {
			if (this.iaEaViewEBean != null)
			{
				return this.iaEaViewEBean.getAgent_name();
			}
			return agentName;
		}
		public void setAgentName(String agentName) {
			this.agentName = agentName;
		}
}// End of Class.
