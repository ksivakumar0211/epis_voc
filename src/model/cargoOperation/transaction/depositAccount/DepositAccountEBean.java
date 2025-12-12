package model.cargoOperation.transaction.depositAccount;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_TH_DEPOSIT_ACCOUNT")

public class DepositAccountEBean implements IAuditEBean,Serializable{
	
	private static final long serialVersionUID = 1L;
	
	// DB fields start
	@Id
	private String trans_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date trans_date;
	@Transient
	private String trans_date_s;
	
	private String agent_code;
	private String vessel_no;
	private String igm_no;
	private String instr_type;
	private String instr_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date instr_date;
	@Transient
	private String instr_date_s;
	
//	private String loco_no;
	private String branch_name;
	private String branch;
	private String amount;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;  
	
	private String zone_id;
	
	//Added by Soumita on 20.08.2013//
	private String agent_category;
	//DB fields end
	
	//non-DB fields starts
	
	@Transient private String instrTypeDesc;
	
	@Transient private String agentNm;
	@Transient private String agentCategory;		//added on 07.05.2013
	@Transient private String vesselNo;
	
	@Transient private String vcn;
	
	@Transient private String vessel_name;
	
	@Transient private String st_agent;

	@Transient private String deposit_amount;
	@Transient private String balance_amount;
	@Transient private String expence_amount;
	
	 /* Added by Soumita on 30.08.2013 to add Agent restriction */
	@Transient private String activity_flag;
	@Transient private String message;
	
	//non-DB fields end
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agentEBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vessel_no", insertable = false, updatable = false)
	private DepositAccountViewEBean viewEBean;
	
	//***getter setter***

	public String getTrans_no() {
		return trans_no;
	}

	public void setTrans_no(String trans_no) {
		this.trans_no = trans_no;
	}

	/* date */
	
	public Date getTrans_date() {
		return trans_date;
	}

	public void setTrans_date(Date trans_date) {
		this.trans_date = trans_date;
	}

	public String getTrans_date_s() {
		trans_date_s=ModelUtil.dateTimeYYYYToString(this.trans_date);
		return trans_date_s;
	}

	public void setTrans_date_s(String trans_date_s) {
		this.trans_date_s = trans_date_s;
		this.trans_date=ModelUtil.stringToDateTimeYYYY(this.trans_date_s);
	}
    //
	
	public String getAgent_code() {
		return agent_code;
	}

	public void setAgent_code(String agent_code) {
		this.agent_code = agent_code;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getIgm_no() {
		return igm_no;
	}

	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}

	public String getInstr_type() {
		return instr_type;
	}

	public void setInstr_type(String instr_type) {
		this.instr_type = instr_type;
	}

	public String getInstr_no() {
		return instr_no;
	}

	public void setInstr_no(String instr_no) {
		this.instr_no = instr_no;
	}

	/* Date */
	public Date getInstr_date() {
		return instr_date;
	}

	public void setInstr_date(Date instr_date) {
		this.instr_date = instr_date;
	}

	public String getInstr_date_s() {
		instr_date_s=ModelUtil.dateTimeYYYYToString(this.instr_date);
		return instr_date_s;
	}

	public void setInstr_date_s(String instr_date_s) {
		this.instr_date_s = instr_date_s;
		this.instr_date=ModelUtil.stringToDateTimeYYYY(this.instr_date_s);
	}
	//

	/*public String getLoco_no() {
		return loco_no;
	}

	public void setLoco_no(String loco_no) {
		this.loco_no = loco_no;
	}*/

	public String getBranch_name() {
		return branch_name;
	}

	public void setBranch_name(String branch_name) {
		this.branch_name = branch_name;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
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

	public String getInstrTypeDesc() {
		if(this.instr_type != null)
		{
				if(this.instr_type.equals("C"))
				return "Cheque";
				else 
				if(this.instr_type.equals("D"))
				return "Demand Draft";
				else 
				if(this.instr_type.equals("A"))
				return "Cash";
				else
				if(this.instr_type.equals("E"))
				return "EDI";
				else
				if(this.instr_type.equals("P"))
				return "PCS";
				else
				return "...";
		}
		return instrTypeDesc;
	}

	public void setInstrTypeDesc(String instrTypeDesc) {
		this.instrTypeDesc = instrTypeDesc;
	}

	public String getAgentNm() {
		/* Added By Soumita */
		if (this.agentEBean != null)
		{
			return this.agentEBean.getAgent_nm();
		}
		return agentNm;
	}

	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}

	public AgentRegistrationEBean getAgentEBean() {
		return agentEBean;
	}

	public void setAgentEBean(AgentRegistrationEBean agentEBean) {
		this.agentEBean = agentEBean;
	}

	public String getVesselNo() {
		return vesselNo;
	}

	public void setVesselNo(String vesselNo) {
		this.vesselNo = vesselNo;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getSt_agent() {
		return st_agent;
	}

	public void setSt_agent(String st_agent) {
		this.st_agent = st_agent;
	}

	public DepositAccountViewEBean getViewEBean() {
		return viewEBean;
	}

	public void setViewEBean(DepositAccountViewEBean viewEBean) {
		this.viewEBean = viewEBean;
	}

	public String getDeposit_amount() {
		return deposit_amount;
	}

	public void setDeposit_amount(String deposit_amount) {
		this.deposit_amount = deposit_amount;
	}

	public String getBalance_amount() {
		return balance_amount;
	}

	public void setBalance_amount(String balance_amount) {
		this.balance_amount = balance_amount;
	}

	public String getExpence_amount() {
		return expence_amount;
	}

	public void setExpence_amount(String expence_amount) {
		this.expence_amount = expence_amount;
	}

	public String getAgentCategory() {
		return agentCategory;
	}

	public void setAgentCategory(String agentCategory) {
		this.agentCategory = agentCategory;
	}

	public String getAgent_category() {
		return agent_category;
	}

	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}

	public String getActivity_flag() {
		return activity_flag;
	}

	public void setActivity_flag(String activity_flag) {
		this.activity_flag = activity_flag;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
}
