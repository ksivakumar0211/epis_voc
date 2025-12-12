package model.portOperation.transaction.salvationReport;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;

@Entity
@IdClass(SalvationReportViewPK.class)
@Table(name = "PO_T_SALVATION_REPORT_VW")
public class SalvationReportViewEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String salvation_document_no, salvation_amend_no; /* Treating as a Composite PK */
	
	private String vcn_no;
	private String ia_ea_no;
	private String item_no;
	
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

	@Transient
	private String iaEaFlagDesc,salvageUOMDesc,salvationActivityDesc;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "salvage_uom", insertable = false, updatable = false)
	private UOMEBean uomEBean;
	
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

	public UOMEBean getUomEBean() {
		return uomEBean;
	}

	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}
	
//	@Transient
//	private String iaEaFlagDesc,salvageUOMDesc,salvationActivityDesc;
}
