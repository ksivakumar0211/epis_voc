package model.railwayOperation.transaction.locoRequisition;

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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.railwayOperation.master.railwayStation.RailwayStationEBean;
import model.railwayOperation.transaction.rakeGeneration.RakeGenerationHdrEBean;
import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="RO_T_LOCO_REQUISITION")

public class LocoRequisitionEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id
	private String loco_ind_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ind_acp_ts;
	@Transient
	private String ind_acp_ts_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date ind_sub_ts;
	@Transient
	private String ind_sub_ts_s;
	
	private String loco_no;
	private String agent_cd;
		
	private String cargo_qty;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date loco_hire_ts;
	@Transient
	private String loco_hire_ts_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date loco_rel_ts;
	@Transient
	private String loco_rel_ts_s;
	
	private String from_stn_cd;
	private String remark;
	private String del_flg;

	@Transient
	private String stnName;
	
	@Transient
	private String agentNm;
	
	
	private String ia_ea_no;
	private String vessel_no;
	private String vessel_name;
	private String cargo_cd;
	private String cargo_cd_desc;
	
//	@Transient
//	private String agentCd;
	
// Priyanka Starts:adding two new fields for table alteration @ 12.08.2012 //
	private String asst_bill_done_flag;
	private String rake_gen_flag;
// Priyanka Starts:adding two new fields for table alteration @ 12.08.2012 //
	
	// Priyanka Starts:Mapping with Rake Generation For Loco Indent No //
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "loco_ind_no")
		@Transient private RakeGenerationHdrEBean rakeGenHdrEBean;
		
	// Priyanka Ends:Mapping with Rake Generation For Loco Indent No //
			
//	public String getAgentCd() {
//		if (this.agentRegistrationEBean != null)
//		{
//			return this.agentRegistrationEBean.getAgent_cd();
//		}
//		return agentCd;
//	}
//	public void setAgentCd(String agentCd) {
//		this.agentCd = agentCd;
//	}
	@Transient
	private String delFlagDesc;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String zone_id;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "from_stn_cd", insertable = false, updatable = false)
	private RailwayStationEBean railwayStationEBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	
	@OneToMany(mappedBy="locoRequisitionEBean",cascade=CascadeType.ALL)
	private List<LocoRequisitionEBean> locoRequisitionEBean;
	
	
	
	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}
	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}
	public RailwayStationEBean getRailwayStationEBean() {
		return railwayStationEBean;
	}
	public void setRailwayStationEBean(RailwayStationEBean railwayStationEBean) {
		this.railwayStationEBean = railwayStationEBean;
	}
	public List<LocoRequisitionEBean> getLocoRequisitionEBean() {
		return locoRequisitionEBean;
	}
	public void setLocoRequisitionEBean(
			List<LocoRequisitionEBean> locoRequisitionEBean) {
		this.locoRequisitionEBean = locoRequisitionEBean;
	}
	public String getLoco_ind_no() {
		return loco_ind_no;
	}
	public void setLoco_ind_no(String loco_ind_no) {
		this.loco_ind_no = loco_ind_no;
	}
	public Date getInd_acp_ts() {
		return ind_acp_ts;
	}
	public void setInd_acp_ts(Date ind_acp_ts) {
		this.ind_acp_ts = ind_acp_ts;
	}
	public String getInd_acp_ts_s() {
		ind_acp_ts_s=ModelUtil.dateTimeYYYYToString(this.ind_acp_ts);
		return ind_acp_ts_s;
	}
	public void setInd_acp_ts_s(String ind_acp_ts_s) {
		this.ind_acp_ts_s = ind_acp_ts_s;
		this.ind_acp_ts=ModelUtil.stringToDateTimeYYYY(this.ind_acp_ts_s);
	}
	
	public Date getInd_sub_ts() {
		return ind_sub_ts;
	}
	public void setInd_sub_ts(Date ind_sub_ts) {
		this.ind_sub_ts = ind_sub_ts;
	}
	public String getInd_sub_ts_s() {
		ind_sub_ts_s=ModelUtil.dateTimeYYYYToString(this.ind_sub_ts);
		return ind_sub_ts_s;
	}
	public void setInd_sub_ts_s(String ind_sub_ts_s) {
		this.ind_sub_ts_s = ind_sub_ts_s;
		this.ind_sub_ts=ModelUtil.stringToDateTimeYYYY(this.ind_sub_ts_s);
	}
	public String getLoco_no() {
		return loco_no;
	}
	public void setLoco_no(String loco_no) {
		this.loco_no = loco_no;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getCargo_qty() {
		return cargo_qty;
	}
	public void setCargo_qty(String cargo_qty) {
		this.cargo_qty = cargo_qty;
	}
	public Date getLoco_hire_ts() {
		return loco_hire_ts;
	}
	public void setLoco_hire_ts(Date loco_hire_ts) {
		this.loco_hire_ts = loco_hire_ts;
	}
	public String getLoco_hire_ts_s() {
		loco_hire_ts_s=ModelUtil.dateTimeYYYYToString(this.loco_hire_ts);
		return loco_hire_ts_s;
	}
	public void setLoco_hire_ts_s(String loco_hire_ts_s) {
		this.loco_hire_ts_s = loco_hire_ts_s;
		this.loco_hire_ts=ModelUtil.stringToDateTimeYYYY(this.loco_hire_ts_s);
	}
	public Date getLoco_rel_ts() {
		return loco_rel_ts;
	}
	public void setLoco_rel_ts(Date loco_rel_ts) {
		this.loco_rel_ts = loco_rel_ts;
	}
	public String getLoco_rel_ts_s() {
		loco_rel_ts_s=ModelUtil.dateTimeYYYYToString(this.loco_rel_ts);
		return loco_rel_ts_s;
	}
	public void setLoco_rel_ts_s(String loco_rel_ts_s) {
		this.loco_rel_ts_s = loco_rel_ts_s;
		this.loco_rel_ts=ModelUtil.stringToDateTimeYYYY(this.loco_rel_ts_s);
	}
	

	public String getStnName() {
		if (this.railwayStationEBean != null)
		{
			return this.railwayStationEBean.getStn_name();
		}
		return stnName;
	}
	public void setStnName(String stnName) {
		this.stnName = stnName;
	}
	

	public String getAgentNm() {
		if (this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}
		return agentNm;
	}
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}
	public String getFrom_stn_cd() {
		return from_stn_cd;
	}
	public void setFrom_stn_cd(String from_stn_cd) {
		this.from_stn_cd = from_stn_cd;
	}
	
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getDel_flg() {
		return del_flg;
	}
	public void setDel_flg(String del_flg) {
		this.del_flg = del_flg;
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
	public String getDelFlagDesc() {
		if(this.del_flg != null)
		{
			if(this.del_flg.equals("N"))
				return "Yes";
			else 
				if(this.del_flg.equals("Y"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}
	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public RakeGenerationHdrEBean getRakeGenHdrEBean() {
		return rakeGenHdrEBean;
	}
	public void setRakeGenHdrEBean(RakeGenerationHdrEBean rakeGenHdrEBean) {
		this.rakeGenHdrEBean = rakeGenHdrEBean;
	}
	public String getAsst_bill_done_flag() {
		return asst_bill_done_flag;
	}
	public void setAsst_bill_done_flag(String asst_bill_done_flag) {
		this.asst_bill_done_flag = asst_bill_done_flag;
	}
	public String getRake_gen_flag() {
		return rake_gen_flag;
	}
	public void setRake_gen_flag(String rake_gen_flag) {
		this.rake_gen_flag = rake_gen_flag;
	}
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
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
	
}