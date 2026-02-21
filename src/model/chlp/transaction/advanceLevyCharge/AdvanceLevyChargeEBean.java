/*********************************************************************
*
* File Name:				AdvanceLevyChargeEBean.java
* Date of Creation:		    05-SEP-2012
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

package model.chlp.transaction.advanceLevyCharge;

import java.io.Serializable;


import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.chlp.master.cargooperation.CHLPCargoOperationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name = "CHLP_TH_ADV_LEVY_CHG")
public class AdvanceLevyChargeEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String tran_no; // PK.
	
	@Temporal(TemporalType.DATE)
	private Date tran_dt;	
	// Non - DB Field.	
	@Transient
	String tran_dt_s;
		
	private String stevedore_agent;
	private String vcn;
	private String cargo_cd;
	private String op_area_code;
	private String qty_of_cargo;
	private String amt;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String shipping_agent;
	
	private String type_of_operation;	
	private String sp_operation;
	
	private String neture_of_cargo;
	
	private String payment_mode;
	
	@Transient
	private String paymentModeDesc;
	
	@Transient
	private String ia_ea_no;
	
	private String cfs_no;// Added By Ayan
	
	private String agent_category; // Added By DRC
	
	
	// Non - DB Field.
	@Transient
	private String vesselNo,vesselName,stevedoreAgentName,shippingAgentName,cargoDesc,modeOfOperationDesc,typeOfOperationDesc,opAreaCodeDesc,netureOfCargo,qtyOfCargo;
	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="tran_no", referencedColumnName="tran_no", insertable=false,updatable=false)
	private AdvanceLevyChargeVCNForIndentViewEBean advanceLevyChargeVCNForIndentViewEBean;
		
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="neture_of_cargo", referencedColumnName="operation_cd", insertable=false,updatable=false)
	private CHLPCargoOperationEBean chlpCargoOperationEBean;
	
	// Detail Mapping
	@OneToMany(mappedBy="levyHeader",cascade=CascadeType.ALL)
    private List<CHLPAdvanceLevyChargeDetailEBean> levyDetail;
	
	
	@SuppressWarnings("unused")
	@Transient 
	private String reportGenration;
	
	public String getReportGenration() {
		return "Yes";
		//return reportGenration;
	}
	public void setReportGenration(String reportGenration) {
		this.reportGenration = reportGenration;
	}
	public String getTran_no() {
		return tran_no;
	}
	public void setTran_no(String tran_no) {
		this.tran_no = tran_no;
	}
	public Date getTran_dt() {
		return tran_dt;
	}
	public void setTran_dt(Date tran_dt) {		
		this.tran_dt = tran_dt;
	}
	public String getTran_dt_s() {
		return ModelUtil.dateYYYYToString(this.tran_dt);
//		return tran_dt_s;
	}
	public void setTran_dt_s(String tran_dt_s) {
		this.tran_dt = ModelUtil.stringToDateYYYY(tran_dt_s);
		this.tran_dt_s = tran_dt_s;
	}
	public String getStevedore_agent() {
		return stevedore_agent;
	}
	public void setStevedore_agent(String stevedore_agent) {
		this.stevedore_agent = stevedore_agent;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getOp_area_code() {
		return op_area_code;
	}
	public void setOp_area_code(String op_area_code) {
		this.op_area_code = op_area_code;
	}
	public String getQty_of_cargo() {
		return qty_of_cargo;
	}
	public void setQty_of_cargo(String qty_of_cargo) {
		this.qty_of_cargo = qty_of_cargo;
	}
	public String getAmt() {
		return amt;
	}
	public void setAmt(String amt) {
		this.amt = amt;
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
	public String getShipping_agent() {
		return shipping_agent;
	}
	public void setShipping_agent(String shipping_agent) {
		this.shipping_agent = shipping_agent;
	}
	public String getVesselNo() {
		if(this.advanceLevyChargeVCNForIndentViewEBean != null)
		{
			return this.advanceLevyChargeVCNForIndentViewEBean.getVessel_no();
		}
		return vesselNo;
	}
	public void setVesselNo(String vesselNo) {
		this.vesselNo = vesselNo;
	}
	public String getVesselName() {
		if(this.advanceLevyChargeVCNForIndentViewEBean != null)
		{
			return this.advanceLevyChargeVCNForIndentViewEBean.getVessel_name();
		}
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getStevedoreAgentName() {
		if(this.advanceLevyChargeVCNForIndentViewEBean != null)
		{
			return this.advanceLevyChargeVCNForIndentViewEBean.getStevedore_agent_nm();
		}
		return stevedoreAgentName;
	}
	public void setStevedoreAgentName(String stevedoreAgentName) {
		this.stevedoreAgentName = stevedoreAgentName;
	}
	public String getShippingAgentName() {
		if(this.advanceLevyChargeVCNForIndentViewEBean != null)
		{
			return this.advanceLevyChargeVCNForIndentViewEBean.getShipping_agent_nm();
		}
		return shippingAgentName;
	}
	public void setShippingAgentName(String shippingAgentName) {
		this.shippingAgentName = shippingAgentName;
	}
	public String getCargoDesc() {
		if(this.advanceLevyChargeVCNForIndentViewEBean != null)
		{
			return this.advanceLevyChargeVCNForIndentViewEBean.getCargo_cd_desc();
		}
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}
	
	public String getType_of_operation() {
		return type_of_operation;
	}
	public void setType_of_operation(String type_of_operation) {
		this.type_of_operation = type_of_operation;
	}
	public String getSp_operation() {
		return sp_operation;
	}
	public void setSp_operation(String sp_operation) {
		this.sp_operation = sp_operation;
	}
	public String getModeOfOperationDesc() {
		return modeOfOperationDesc;
	}
	public void setModeOfOperationDesc(String modeOfOperationDesc) {
		this.modeOfOperationDesc = modeOfOperationDesc;
	}	
	public String getTypeOfOperationDesc() {		
		return typeOfOperationDesc;
	}	
	public void setTypeOfOperationDesc(String typeOfOperationDesc) {
		this.typeOfOperationDesc = typeOfOperationDesc;
	}
	public String getOpAreaCodeDesc() {
		if(this.advanceLevyChargeVCNForIndentViewEBean != null)
		{
			return this.advanceLevyChargeVCNForIndentViewEBean.getActivity_zone_desc();
		}
		return opAreaCodeDesc;
	}
	public void setOpAreaCodeDesc(String opAreaCodeDesc) {
		this.opAreaCodeDesc = opAreaCodeDesc;
	}
	public AdvanceLevyChargeVCNForIndentViewEBean getAdvanceLevyChargeVCNForIndentViewEBean() {
		return advanceLevyChargeVCNForIndentViewEBean;
	}
	public void setAdvanceLevyChargeVCNForIndentViewEBean(
			AdvanceLevyChargeVCNForIndentViewEBean advanceLevyChargeVCNForIndentViewEBean) {
		this.advanceLevyChargeVCNForIndentViewEBean = advanceLevyChargeVCNForIndentViewEBean;
	}
	public String getNeture_of_cargo() {
		return neture_of_cargo;
	}
	public void setNeture_of_cargo(String neture_of_cargo) {
		this.neture_of_cargo = neture_of_cargo;
	}
	public String getNetureOfCargo() {
		if(this.chlpCargoOperationEBean != null)
		{
			return this.chlpCargoOperationEBean.getOperation_desc();
		}
		return netureOfCargo;
	}
	public void setNetureOfCargo(String netureOfCargo) {
		this.netureOfCargo = netureOfCargo;
	}
	public CHLPCargoOperationEBean getChlpCargoOperationEBean() {
		return chlpCargoOperationEBean;
	}
	public void setChlpCargoOperationEBean(
			CHLPCargoOperationEBean chlpCargoOperationEBean) {
		this.chlpCargoOperationEBean = chlpCargoOperationEBean;
	}
	public List<CHLPAdvanceLevyChargeDetailEBean> getLevyDetail() {
		return levyDetail;
	}
	public void setLevyDetail(List<CHLPAdvanceLevyChargeDetailEBean> levyDetail) {
		this.levyDetail = levyDetail;
	}
	public String getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public String getPaymentModeDesc() {
		return paymentModeDesc;
	}
	public void setPaymentModeDesc(String paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}
	public String getCfs_no() {
		return cfs_no;
	}
	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}
	public String getAgent_category() {
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}
	public String getQtyOfCargo() {
	    return qtyOfCargo;
	}

	public void setQtyOfCargo(String qtyOfCargo) {
	    this.qtyOfCargo = qtyOfCargo;
	}
	
	public String getIa_ea_no() {
	    return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
	    this.ia_ea_no = ia_ea_no;
	}

} // End of EBean.
