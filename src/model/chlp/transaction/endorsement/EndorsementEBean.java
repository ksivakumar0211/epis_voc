package model.chlp.transaction.endorsement;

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

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.CHLPActualLevyShowViewEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
@Entity
@Table(name = "CHLP_TH_ACTUAL_LEVY")
public class EndorsementEBean implements IAuditEBean, Serializable{

	private static final long serialVersionUID = 1L;

	@Id private String tran_no; // PK.
	
	@Temporal(TemporalType.DATE)
	private Date tran_dt;	
	// Non - DB Field.	
	@Transient private String tran_dt_s;
	
	private String levy_cd;
	private String act_qty;
	private String amt;
	
	private String payment_mode;
	
	@Transient private String vessel_no;	
	@Transient private String vessel_name;
	@Transient private String calinv_vcn;
	
	@Transient private String stevedore_agent;	
	@Transient private String stevedore_agent_name;	
	
	@Transient private String cargo_cd;
	@Transient private String cargo_cd_desc;
	
	@Transient private String op_area_code;
	@Transient private String opAreaCodeDesc;
	
	@Transient private String type_of_indent;
	@Transient private String typeOfIndentDesc;
	@Transient private String typeOfIndent;
	
	@Transient private String total_assessed_amount;
	
	@Transient private String sp_operation;
	@Transient private String spOperationDesc;
	@Transient private String spOperation;
	
	@Transient private String assessedLevyAmt;
	@Transient private String assessedPfLevyAmt;
	@Transient private String assessedTrLevyAmt;
	@Transient private String totalAssessedAmt;
	
	@Transient private String neture_of_cargo;
	
	@Transient private String op_type;
	@Transient private String ind_type;
	
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@OneToMany(mappedBy="endorsementHeader",cascade=CascadeType.ALL)
	private List<EndorsementDetailEBean> endorsementDetail;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "levy_cd", insertable = false, updatable = false)
	private CHLPActualLevyShowViewEBean adLevyBean;
	
	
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
		tran_dt_s=ModelUtil.dateYYYYToString(this.tran_dt);
		return tran_dt_s;
	}
	public void setTran_dt_s(String tran_dt_s) {
		this.tran_dt_s = tran_dt_s;
		this.tran_dt=ModelUtil.stringToDateYYYY(tran_dt_s);
	}
	public String getLevy_cd() {
		return levy_cd;
	}
	public void setLevy_cd(String levy_cd) {
		this.levy_cd = levy_cd;
	}
	public String getVessel_no() {
		if(this.adLevyBean != null)
			return this.adLevyBean.getVessel_no();
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVessel_name() {
		if(this.adLevyBean != null)
			return this.adLevyBean.getVessel_name();
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getStevedore_agent() {
		if(this.adLevyBean != null)
			return this.adLevyBean.getStevedore_agent_nm();
		return stevedore_agent;
	}
	public void setStevedore_agent(String stevedore_agent) {
		this.stevedore_agent = stevedore_agent;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getOp_area_code() {
		if(this.adLevyBean != null)
			return this.adLevyBean.getOp_area_code();
		return op_area_code;
	}
	public void setOp_area_code(String op_area_code) {
		this.op_area_code = op_area_code;
	}
	public String getType_of_indent() {
		if(this.adLevyBean != null)
			return this.adLevyBean.getType_of_indent();
		return type_of_indent;
	}
	public void setType_of_indent(String type_of_indent) {
		this.type_of_indent = type_of_indent;
	}
	public String getTotal_assessed_amount() {
		return total_assessed_amount;
	}
	public void setTotal_assessed_amount(String total_assessed_amount) {
		this.total_assessed_amount = total_assessed_amount;
	}
	public String getAct_qty() {
		return act_qty;
	}
	public void setAct_qty(String act_qty) {
		this.act_qty = act_qty;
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
	public String getAmt() {
		return amt;
	}
	public void setAmt(String amt) {
		this.amt = amt;
	}
	public String getOpAreaCodeDesc() {
		if(this.adLevyBean != null)
			return this.adLevyBean.getActivity_zone_desc();
		return opAreaCodeDesc;
	}
	public void setOpAreaCodeDesc(String opAreaCodeDesc) {
		this.opAreaCodeDesc = opAreaCodeDesc;
	}
	public String getTypeOfIndentDesc() {
		if(this.adLevyBean != null)
		{
			if(this.adLevyBean.getType_of_indent().equals("N"))
				return "Stevedore";
			if(this.adLevyBean.getType_of_indent().equals("S"))
				return "Shore";
			if(this.adLevyBean.getType_of_indent().equals("L"))
				return "Casual Labour";
		}
		return typeOfIndentDesc;
	}
	public void setTypeOfIndentDesc(String typeOfIndentDesc) {
		this.typeOfIndentDesc = typeOfIndentDesc;
	}
	public String getSp_operation() {
		if(this.adLevyBean != null)
			return this.adLevyBean.getSp_operation();
		return sp_operation;
	}
	public void setSp_operation(String sp_operation) {
		this.sp_operation = sp_operation;
	}
	public String getSpOperationDesc() {
		if(this.adLevyBean != null)
		{
			if(this.adLevyBean.getSp_operation().equals("N"))
				return "Normal Operation";
			if(this.adLevyBean.getSp_operation().equals("Y"))
				return "Special Operation";
		}
		return spOperationDesc;
	}
	public void setSpOperationDesc(String spOperationDesc) {
		this.spOperationDesc = spOperationDesc;
	}
	public String getAssessedLevyAmt() {
		return assessedLevyAmt;
	}
	public void setAssessedLevyAmt(String assessedLevyAmt) {
		this.assessedLevyAmt = assessedLevyAmt;
	}
	public String getAssessedPfLevyAmt() {
		return assessedPfLevyAmt;
	}
	public void setAssessedPfLevyAmt(String assessedPfLevyAmt) {
		this.assessedPfLevyAmt = assessedPfLevyAmt;
	}
	public String getAssessedTrLevyAmt() {
		return assessedTrLevyAmt;
	}
	public void setAssessedTrLevyAmt(String assessedTrLevyAmt) {
		this.assessedTrLevyAmt = assessedTrLevyAmt;
	}
	public String getTotalAssessedAmt() {
		return totalAssessedAmt;
	}
	public void setTotalAssessedAmt(String totalAssessedAmt) {
		this.totalAssessedAmt = totalAssessedAmt;
	}
	public List<EndorsementDetailEBean> getEndorsementDetail() {
		return endorsementDetail;
	}
	public void setEndorsementDetail(List<EndorsementDetailEBean> endorsementDetail) {
		this.endorsementDetail = endorsementDetail;
	}
	public String getCargo_cd_desc() {
		if(this.adLevyBean != null)
			return this.adLevyBean.getCargo_cd_desc();
		return cargo_cd_desc;
	}
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}
	public String getStevedore_agent_name() {
		if(this.adLevyBean != null)
			return this.adLevyBean.getShipping_agent_nm();
		return stevedore_agent_name;
	}
	public void setStevedore_agent_name(String stevedore_agent_name) {
		this.stevedore_agent_name = stevedore_agent_name;
	}
	public String getNeture_of_cargo() {
		return neture_of_cargo;
	}
	public void setNeture_of_cargo(String neture_of_cargo) {
		this.neture_of_cargo = neture_of_cargo;
	}
	public String getOp_type() {
		return op_type;
	}
	public void setOp_type(String op_type) {
		this.op_type = op_type;
	}
	public String getInd_type() {
		return ind_type;
	}
	public void setInd_type(String ind_type) {
		this.ind_type = ind_type;
	}
	public CHLPActualLevyShowViewEBean getAdLevyBean() {
		return adLevyBean;
	}
	public void setAdLevyBean(CHLPActualLevyShowViewEBean adLevyBean) {
		this.adLevyBean = adLevyBean;
	}
	public String getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public String getTypeOfIndent() {
		return typeOfIndent;
	}
	public void setTypeOfIndent(String typeOfIndent) {
		this.typeOfIndent = typeOfIndent;
	}
	public String getSpOperation() {
		return spOperation;
	}
	public void setSpOperation(String spOperation) {
		this.spOperation = spOperation;
	}
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	
	
}
