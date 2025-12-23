package model.railwayOperation.transaction.assesment;

import java.io.File;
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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;

@Entity
@Table(name = "RO_T_RAIL_CHARGE_ASS")
public class AssesmentHdrEBean implements IAuditEBean, Serializable {
private static final long serialVersionUID = 1L;

	@Id private String asst_bill_no; // PK
	
	private String cfs_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date cfs_date;
	
	@SuppressWarnings("unused")
	@Transient private String cfs_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date service_date;
	
	@SuppressWarnings("unused")
	@Transient private String service_date_s;
	
	
	private String vessel_no;
	@Transient private String vessel_name;
	//For Vessel(starts)
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vessel_no", insertable = false, updatable = false, referencedColumnName= "vessel_no")
	private VesselInfoViewEBean vesselInfoViewEBean;
	//For Vessel(ends)
	
	private String private_flag;
	@Transient private String privateFlagDesc;
	
	private String loco_flag;
	@Transient private String locoFlagDesc;
	
	private String loco_ind_no;
	
	private String agent_cd;
	
	@Transient private String sorRate;
	private String agent_category;
	
	@Transient private String agent;
	//For Agent(starts)
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentEBean;
	//For Agent(ends)
	
	private String cargo_cont_flag;
	@Transient private String cargoContFlagDesc;
	
	@Transient private String shipping_agent_cd;
	@Transient private String shipping_agent_name;
	
	private String cargo_cd;
	@Transient private String cargo;
	//For Cargo(starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_cd", insertable = false, updatable = false)
	private CargoEBean cargoEBean;
	//For Cargo(ends)

	private String cargo_qty;
	
	private String no_loaded_20;
	private String no_loaded_above_20;
	private String no_empty_20;
	private String no_empty_above_20;
	
	private String tot_amt;
	private String service_tax_amt;
	private String less_tds_amt;
	private String per_penalty;
	private String penalty_amt;
	private String grand_amt;
	
	private String authorized_by;
	private String income_code;
	
	private String zone_id;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String payment_mode;
	
	@Transient private String grand_amt_with_penalty_amt ; 
	
	@Transient private String uploadDoc_msg;
	@Transient private File uploadDoc;//The actual file:auto populated
	@Transient private String uploadDocContentType; //The content type of the file:auto populated
	@Transient private String uploadDocFileName; //The uploaded file name:auto populated	
	String upload;// to be stored in the table
	
	@Transient private String status;
	
	/*@Transient private String paymentModeDesc;
	
	public String getPaymentModeDesc() {
		if(this.payment_mode != null)
		{
			if(this.payment_mode.equals("P"))
				return "PCS";
			else 
				if(this.cargo_cont_flag.equals("E"))
					return "EDI";
				else
					if(this.cargo_cont_flag.equals("S"))
						return "Counter";
					else
					return "...";
		}
		
		return paymentModeDesc;
	}
	public void setPaymentModeDesc(String paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}*/
	public String getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public String getAsst_bill_no() {
		return asst_bill_no;
	}
	public void setAsst_bill_no(String asst_bill_no) {
		this.asst_bill_no = asst_bill_no;
	}
	public String getCfs_no() {
		return cfs_no;
	}
	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getPrivate_flag() {
		return private_flag;
	}
	public void setPrivate_flag(String private_flag) {
		this.private_flag = private_flag;
	}
	public String getLoco_flag() {
		return loco_flag;
	}
	public void setLoco_flag(String loco_flag) {
		this.loco_flag = loco_flag;
	}
	public String getLoco_ind_no() {
		return loco_ind_no;
	}
	public void setLoco_ind_no(String loco_ind_no) {
		this.loco_ind_no = loco_ind_no;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getTot_amt() {
		return tot_amt;
	}
	public void setTot_amt(String tot_amt) {
		this.tot_amt = tot_amt;
	}
	public String getService_tax_amt() {
		return service_tax_amt;
	}
	public void setService_tax_amt(String service_tax_amt) {
		this.service_tax_amt = service_tax_amt;
	}
	public String getLess_tds_amt() {
		return less_tds_amt;
	}
	public void setLess_tds_amt(String less_tds_amt) {
		this.less_tds_amt = less_tds_amt;
	}
	public String getPer_penalty() {
		return per_penalty;
	}
	public void setPer_penalty(String per_penalty) {
		this.per_penalty = per_penalty;
	}
	public String getPenalty_amt() {
		return penalty_amt;
	}
	public void setPenalty_amt(String penalty_amt) {
		this.penalty_amt = penalty_amt;
	}
	public String getGrand_amt() {
		return grand_amt;
	}
	public void setGrand_amt(String grand_amt) {
		this.grand_amt = grand_amt;
	}
	public String getAuthorized_by() {
		return authorized_by;
	}
	public void setAuthorized_by(String authorized_by) {
		this.authorized_by = authorized_by;
	}
	public String getIncome_code() {
		return income_code;
	}
	public void setIncome_code(String income_code) {
		this.income_code = income_code;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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
	
	public void setCfs_date(Date cfs_date) {
		this.cfs_date = cfs_date;
	}
	public Date getCfs_date() {
		return cfs_date;
	}
	public String getCargo_cont_flag() {
		return cargo_cont_flag;
	}
	public void setCargo_cont_flag(String cargo_cont_flag) {
		this.cargo_cont_flag = cargo_cont_flag;
	}
	public String getCargoContFlagDesc() {
		if(this.cargo_cont_flag != null)
		{
			if(this.cargo_cont_flag.equals("C"))
				return "Cargo";
			else 
				if(this.cargo_cont_flag.equals("T"))
					return "Container";
				/*else
					if(this.cargo_cont_flag.equals("S"))
						return "Select";*/
					else
					return "...";
		}
		return cargoContFlagDesc;
	}
	public void setCargoContFlagDesc(String cargoContFlagDesc) {
		this.cargoContFlagDesc = cargoContFlagDesc;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargo() {
		if(this.cargoEBean != null)
		{
			return this.cargoEBean.getCargo_cd_desc();
		}
		return cargo;
	}
	public void setCargo(String cargo) {
		this.cargo = cargo;
	}
	public CargoEBean getCargoEBean() {
		return cargoEBean;
	}
	public void setCargoEBean(CargoEBean cargoEBean) {
		this.cargoEBean = cargoEBean;
	}
	public String getCargo_qty() {
		return cargo_qty;
	}
	public void setCargo_qty(String cargo_qty) {
		this.cargo_qty = cargo_qty;
	}
	public String getNo_loaded_20() {
		return no_loaded_20;
	}
	public void setNo_loaded_20(String no_loaded_20) {
		this.no_loaded_20 = no_loaded_20;
	}
	public String getNo_loaded_above_20() {
		return no_loaded_above_20;
	}
	public void setNo_loaded_above_20(String no_loaded_above_20) {
		this.no_loaded_above_20 = no_loaded_above_20;
	}
	public String getNo_empty_20() {
		return no_empty_20;
	}
	public void setNo_empty_20(String no_empty_20) {
		this.no_empty_20 = no_empty_20;
	}
	public String getNo_empty_above_20() {
		return no_empty_above_20;
	}
	public void setNo_empty_above_20(String no_empty_above_20) {
		this.no_empty_above_20 = no_empty_above_20;
	}
	public String getPrivateFlagDesc() {
		if(this.private_flag != null)
		{
			if(this.private_flag.equals("Y"))
				return "Yes";
			else 
				if(this.private_flag.equals("N"))
					return "No";
			/*	else
					if(this.private_flag.equals("S"))
						return "Select";*/
					else
					return "...";
		}
		return privateFlagDesc;
	}
	public void setPrivateFlagDesc(String privateFlagDesc) {
		this.privateFlagDesc = privateFlagDesc;
	}
	public String getLocoFlagDesc() {
		if(this.loco_flag != null)
		{
			if(this.loco_flag.equals("Y"))
				return "With Loco";
			else 
				if(this.loco_flag.equals("N"))
					return "Without Loco";
				else
					return "...";
		}
		return locoFlagDesc;
	}
	public void setLocoFlagDesc(String locoFlagDesc) {
		this.locoFlagDesc = locoFlagDesc;
	}
	public String getAgent() {
		if(this.agentEBean != null)
		{
			return this.agentEBean.getAgent_nm();
		}
		return agent;
	}
	public void setAgent(String agent) {
		this.agent = agent;
	}
	public AgentRegistrationEBean getAgentEBean() {
		return agentEBean;
	}
	public void setAgentEBean(AgentRegistrationEBean agentEBean) {
		this.agentEBean = agentEBean;
	}
	public String getCfs_date_s() {
		//return ModelUtil.dateTimeYYYYToString(this.cfs_date); 
		return ModelUtil.dateYYYYToString(this.cfs_date); //Changed by debjit on 07/06/2013
	}
	public void setCfs_date_s(String cfs_date_s) {
		//this.cfs_date = ModelUtil.stringToDateTimeYYYY(cfs_date_s);stringToDateYYYY
		this.cfs_date = ModelUtil.stringToDateYYYY(cfs_date_s); //Changed by debjit on 07/06/2013
	}
	public String getVessel_name() {
		if(this.vesselInfoViewEBean != null)
		{
			return this.vesselInfoViewEBean.getVessel_name();
		}
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public VesselInfoViewEBean getVesselInfoViewEBean() {
		return vesselInfoViewEBean;
	}
	public void setVesselInfoViewEBean(VesselInfoViewEBean vesselInfoViewEBean) {
		this.vesselInfoViewEBean = vesselInfoViewEBean;
	}
	public Date getService_date() {
		return service_date;
	}
	public void setService_date(Date service_date) {
		this.service_date = service_date;
	}
	
	public String getService_date_s() {
		//return ModelUtil.dateYYYYToString(this.cfs_date);
		return ModelUtil.dateYYYYToString(this.service_date);
	}
	public void setService_date_s(String service_date_s) {
		//this.cfs_date = ModelUtil.stringToDateYYYY(cfs_date_s);
		this.service_date = ModelUtil.stringToDateYYYY(service_date_s);
	}
	public String getSorRate() {
		return sorRate;
	}
	public void setSorRate(String sorRate) {
		this.sorRate = sorRate;
	}
	public String getGrand_amt_with_penalty_amt() {
		return grand_amt_with_penalty_amt;
	}
	public void setGrand_amt_with_penalty_amt(String grand_amt_with_penalty_amt) {
		this.grand_amt_with_penalty_amt = grand_amt_with_penalty_amt;
	}
	public String getAgent_category() {
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}
	public String getShipping_agent_cd() {
		return shipping_agent_cd;
	}
	public void setShipping_agent_cd(String shipping_agent_cd) {
		this.shipping_agent_cd = shipping_agent_cd;
	}
	public String getShipping_agent_name() {
		return shipping_agent_name;
	}
	public void setShipping_agent_name(String shipping_agent_name) {
		this.shipping_agent_name = shipping_agent_name;
	}
	
	public String getUploadDoc_msg() {
	    return uploadDoc_msg;
	}

	public void setUploadDoc_msg(String uploadDoc_msg) {
	    this.uploadDoc_msg = uploadDoc_msg;
	}


	public File getUploadDoc() {
	    return uploadDoc;
	}

	public void setUploadDoc(File uploadDoc) {
	    this.uploadDoc = uploadDoc;
	}

	public String getUploadDocContentType() {
	    return uploadDocContentType;
	}

	public void setUploadDocContentType(String uploadDocContentType) {
	    this.uploadDocContentType = uploadDocContentType;
	}

	public String getUploadDocFileName() {
	    return uploadDocFileName;
	}

	public void setUploadDocFileName(String uploadDocFileName) {
	    this.uploadDocFileName = uploadDocFileName;
	}

	public String getUpload() {
	    return upload;
	}

	public void setUpload(String upload) {
	    this.upload = upload;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
}
