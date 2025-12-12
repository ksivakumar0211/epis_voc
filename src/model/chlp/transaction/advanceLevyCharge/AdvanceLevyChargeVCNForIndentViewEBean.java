/*********************************************************************
*
* File Name:				AdvanceLevyChargeVCNForIndentViewEBean.java
* Date of Creation:		    19-SEP-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent a view in a database..  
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

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.chlp.application.agentIndent.CHLPAgentIndentHeaderEBean;
import model.util.ModelUtil;

@Entity
@Table(name="CHLP_VCN_FOR_INDENT_VW")
public class AdvanceLevyChargeVCNForIndentViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	@Id private String tran_no; // PK.
	
	
	private String calinv_vcn;
	private String vessel_no;
	private String vessel_name;
	private String shipping_agent;
	private String shipping_agent_nm;
	private String cargo_cd;
	private String cargo_cd_desc;
	
	@Temporal(TemporalType.DATE)
	private Date tran_dt;
	// Non - DB Field.	
	@Transient
	String tran_dt_s;
	
	private String hook_point;
	private String stevedore_agent;
	private String stevedore_agent_nm;
	private String type_of_indent;
	@Transient private String type_of_indent_desc;
	
	private String sp_operation;
	private String activity_zone_desc;
	
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "tran_no")
	@Transient private AdvanceLevyChargeEBean advanceLevyChargeEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "tran_no")
	@Transient private CHLPAgentIndentHeaderEBean indentHeader;
	
	public String getTran_no() {
		return tran_no;
	}
	public void setTran_no(String tran_no) {
		this.tran_no = tran_no;
	}
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getShipping_agent() {
		return shipping_agent;
	}
	public void setShipping_agent(String shipping_agent) {
		this.shipping_agent = shipping_agent;
	}
	public String getShipping_agent_nm() {
		return shipping_agent_nm;
	}
	public void setShipping_agent_nm(String shipping_agent_nm) {
		this.shipping_agent_nm = shipping_agent_nm;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargo_cd_desc() {
		return cargo_cd_desc;
	}
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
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
	public String getHook_point() {
		return hook_point;
	}
	public void setHook_point(String hook_point) {
		this.hook_point = hook_point;
	}
	public String getStevedore_agent() {
		return stevedore_agent;
	}
	public void setStevedore_agent(String stevedore_agent) {
		this.stevedore_agent = stevedore_agent;
	}
	public String getStevedore_agent_nm() {
		return stevedore_agent_nm;
	}
	public void setStevedore_agent_nm(String stevedore_agent_nm) {
		this.stevedore_agent_nm = stevedore_agent_nm;
	}
	public String getType_of_indent() {
		return type_of_indent;
	}
	public void setType_of_indent(String type_of_indent) {
		this.type_of_indent = type_of_indent;
	}
	public String getSp_operation() {
		return sp_operation;
	}
	public void setSp_operation(String sp_operation) {
		this.sp_operation = sp_operation;
	}
	public String getActivity_zone_desc() {
		return activity_zone_desc;
	}
	public void setActivity_zone_desc(String activity_zone_desc) {
		this.activity_zone_desc = activity_zone_desc;
	}
	public AdvanceLevyChargeEBean getAdvanceLevyChargeEBean() {
		return advanceLevyChargeEBean;
	}
	public void setAdvanceLevyChargeEBean(
			AdvanceLevyChargeEBean advanceLevyChargeEBean) {
		this.advanceLevyChargeEBean = advanceLevyChargeEBean;
	}
	public String getType_of_indent_desc() {
		if(this.type_of_indent.equals("S"))
			return "Shore";
		if(this.type_of_indent.equals("N"))
			return "Stevedore";
		if(this.type_of_indent.equals("L"))
			return "Casual Labour";
		return type_of_indent_desc;
	}
	public void setType_of_indent_desc(String type_of_indent_desc) {
		this.type_of_indent_desc = type_of_indent_desc;
	}
	public CHLPAgentIndentHeaderEBean getIndentHeader() {
		return indentHeader;
	}
	public void setIndentHeader(CHLPAgentIndentHeaderEBean indentHeader) {
		this.indentHeader = indentHeader;
	}
}
