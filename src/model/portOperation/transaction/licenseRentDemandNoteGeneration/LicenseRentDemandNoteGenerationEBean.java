/*********************************************************************
*
* File Name:				LicenseRentDemandNoteGenerationEBean.java
* Date of Creation:		    04-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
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

package model.portOperation.transaction.licenseRentDemandNoteGeneration;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.cargoOperation.transaction.transDemandNtGen.PartDemVwEBean;
import model.portOperation.transaction.cargoMovement.CargoMoveLocVwEBean;
import model.util.ModelUtil;
import model.view.PortAssessmentApplicationNoViewEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@IdClass(LicenseRentDemandNoteGenerationPK.class)
@Table(name="PO_DEMAND_NOTE_DATA")
public class LicenseRentDemandNoteGenerationEBean implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id	private String process_id;
	@Id	private String party_code;
	@Id private String allotment_order_no;
	
	@Transient private String ia_ea_no;
	
	
	@Temporal(TemporalType.DATE) private Date assess_date;//Date
	@Transient private String assess_date_s;
		
	private String gl_code; 
	private String rent_amount;
	
	@Temporal(TemporalType.TIMESTAMP) 
	private Date created_on;//Date
	@Transient private String created_on_s;
	
	private String created_by;
	
	private String demand_note_type;
	@Transient private String demandNoteTypeDesc;
	
	private String status_flag;
	@Transient private String statusFlagDesc;
	
	private String penality_amt;
	private String demand_note_id;			//New field added on 26.01.2013 by Prosenjit.
	@Transient private String total_service_tax;
	@Transient private String gross_total;
	
	private String service_tax;
	private String edu_cess;
	private String higher_edu_cess;
	private String less_tds;
	private String grand_total_amt;
	
	/* Added by Soumita on 02.07.2013 as per CARGO_PRE_UAT_observations */
	@Transient private String cargo_desc;
	@Transient private String filed_quantity;
	@Transient private String quantity_uom;
	@Transient private String free_period;

	@NotFound(action=NotFoundAction.IGNORE)
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "allotment_order_no", referencedColumnName = "ia_ea_no", insertable = false, updatable = false)
	private PartDemVwEBean partDemVwEBean;
	
	/* Adding Ends : Soumita */
	
	 /* **************************************************
	 * Mapping for LicenseRentDemandNoteGenerationDtlEBean 
	 * Starts 
	 * Here
	 * ***************************************************/

	@OneToMany(mappedBy="hdrBean",cascade=CascadeType.ALL)
	 private List<LicenseRentDemandNoteGenerationDetailEBean> dtlBean;	

	 public List<LicenseRentDemandNoteGenerationDetailEBean> getDtlBean() {
		return dtlBean;
	 }

	 public void setDtlBean(List<LicenseRentDemandNoteGenerationDetailEBean> dtlBean) {
		this.dtlBean = dtlBean;
	 }
	 
	/* ***************************************************
	 * Mapping for LicenseRentDemandNoteGenerationDtlEBean 
	 * Ends 
	 * Here
	 * ***************************************************/
	
	/* Party LOV Start */
	@Transient private String party_cd;
	@Transient private String agent_nm;
	@Transient private String allotment_order_date;
	@Transient private String location;
	@Transient private String plotNo;
	
	/*private PartyLovVWEBean partyEBean;
	
	public PartyLovVWEBean getPartyEBean() {
		return partyEBean;
	}
	
	public void setPartyEBean(PartyLovVWEBean partyEBean) {
		this.partyEBean = partyEBean;
	}*/
	public String getParty_cd() {
		return party_cd;
	}

	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getAgent_nm() {
		return agent_nm;
	}

	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}
	/* Party LOV End */
	
	/*Getter Setters Start*/
		
	

	public String getProcess_id() {
		return process_id;
	}

	public void setProcess_id(String process_id) {
		this.process_id = process_id;
	}

	public Date getAssess_date() {
		return assess_date;
	}

	public void setAssess_date(Date assess_date) {
		this.assess_date = assess_date;
	}

	public String getAssess_date_s() {
		return ModelUtil.dateYYYYToString(this.assess_date);
	}

	public void setAssess_date_s(String assess_date_s) {
		this.assess_date_s = assess_date_s;
		this.assess_date=ModelUtil.stringToDateYYYY(assess_date_s);
	}

	public String getAllotment_order_no() {
		return allotment_order_no;
	}

	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}

	public String getParty_code() {
		return party_code;
	}

	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}

	public String getRent_amount() {
		return rent_amount;
	}

	public void setRent_amount(String rent_amount) {
		this.rent_amount = rent_amount;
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
	
	public String getDemand_note_type() {
		return demand_note_type;
	}

	public void setDemand_note_type(String demand_note_type) {
		this.demand_note_type = demand_note_type;
	}

	public String getDemandNoteTypeDesc() {
		if(this.demand_note_type != null) {
			
			if(this.demand_note_type.equals("R"))
			return "Rental Plot";
		
			if(this.demand_note_type.equals("D"))
			return "Port Transit Area";
		}
		return demandNoteTypeDesc;
	}

	public void setDemandNoteTypeDesc(String demandNoteTypeDesc) {
		this.demandNoteTypeDesc = demandNoteTypeDesc;
	}
	
	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}

	public String getStatusFlagDesc() {
		if(this.status_flag != null) {
		
			if(this.status_flag.equals("D"))
			return "Draft";
		
			if(this.status_flag.equals("S"))
			return "Submit";
		}
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public String getGl_code() {
		return gl_code;
	}

	public void setGl_code(String gl_code) {
		this.gl_code = gl_code;
	}

	public String getPenality_amt() {
		return penality_amt;
	}

	public void setPenality_amt(String penality_amt) {
		this.penality_amt = penality_amt;
	}

	public String getDemand_note_id() {
		return demand_note_id;
	}

	public void setDemand_note_id(String demand_note_id) {
		this.demand_note_id = demand_note_id;
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getAllotment_order_date() {
		return allotment_order_date;
	}

	public void setAllotment_order_date(String allotment_order_date) {
		this.allotment_order_date = allotment_order_date;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getPlotNo() {
		return plotNo;
	}

	public void setPlotNo(String plotNo) {
		this.plotNo = plotNo;
	}

	public String getTotal_service_tax() {
		return total_service_tax;
	}

	public void setTotal_service_tax(String total_service_tax) {
		this.total_service_tax = total_service_tax;
	}

	public String getGross_total() {
		return gross_total;
	}

	public void setGross_total(String gross_total) {
		this.gross_total = gross_total;
	}

	public String getService_tax() {
		return service_tax;
	}

	public void setService_tax(String service_tax) {
		this.service_tax = service_tax;
	}

	public String getEdu_cess() {
		return edu_cess;
	}

	public void setEdu_cess(String edu_cess) {
		this.edu_cess = edu_cess;
	}

	public String getHigher_edu_cess() {
		return higher_edu_cess;
	}

	public void setHigher_edu_cess(String higher_edu_cess) {
		this.higher_edu_cess = higher_edu_cess;
	}

	public String getLess_tds() {
		return less_tds;
	}

	public void setLess_tds(String less_tds) {
		this.less_tds = less_tds;
	}

	public String getGrand_total_amt() {
		return grand_total_amt;
	}

	public void setGrand_total_amt(String grand_total_amt) {
		this.grand_total_amt = grand_total_amt;
	}

	public String getCargo_desc() {
		if(this.partDemVwEBean != null)
			return this.partDemVwEBean.getCargo_desc();
		return cargo_desc;
	}

	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}

	public String getFiled_quantity() {
		if(this.partDemVwEBean != null)
			return this.partDemVwEBean.getFiled_quantity();
		return filed_quantity;
	}

	public void setFiled_quantity(String filed_quantity) {
		this.filed_quantity = filed_quantity;
	}

	public String getQuantity_uom() {
		if(this.partDemVwEBean != null)
			return this.partDemVwEBean.getQuantity_uom();
		return quantity_uom;
	}

	public void setQuantity_uom(String quantity_uom) {
		this.quantity_uom = quantity_uom;
	}

	public String getFree_period() {
		if(this.partDemVwEBean != null)
			return this.partDemVwEBean.getFree_period();
		return free_period;
	}

	public void setFree_period(String free_period) {
		this.free_period = free_period;
	}

	public PartDemVwEBean getPartDemVwEBean() {
		return partDemVwEBean;
	}

	public void setPartDemVwEBean(PartDemVwEBean partDemVwEBean) {
		this.partDemVwEBean = partDemVwEBean;
	}

	public String getCreated_on_s() {
		return ModelUtil.dateYYYYToString(this.created_on);
	}

	public void setCreated_on_s(String created_on_s) {
		this.created_on_s = created_on_s;
		this.created_on=ModelUtil.stringToDateYYYY(created_on_s);
	}
	/*Getter Setters End*/

}
