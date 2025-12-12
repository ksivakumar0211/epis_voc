package model.railwayOperation.transaction.rakeGeneration;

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

import model.agent.master.registration.AgentRegistrationEBean;
import model.railwayOperation.master.railwayStation.RailwayStationEBean;
import model.railwayOperation.transaction.locoRequisition.LocoRequisitionEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@Table(name="RO_TH_RAKE_GENERATION")
public class RakeGenerationHdrEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;

	@Id private String rake_no; 
	
	private String train_name; 
	private String power_no; 
	private String agent_cd;
	private String loco_ind_no; 
	private String source_stn_cd; 
	private String asst_bill_no; 
	private String endr_bill_no; 
	private String zone_id; 
	
	private String departure_flag; 
	@Transient private String departureFlagDesc; 
	
	private String loco_flag; 
	@Transient private String locoFlagDesc; 
	
	private String asst_done_flag; 
	@Transient private String asstDoneFlagDesc; 
	
	private String endr_done_flag; 
	@Transient private String endrDoneFlagDesc; 
	
	private String private_flag ; 
	@Transient private String privateFlagDesc;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date arrival_dt; 
	@Transient private String arrival_dt_s; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String modified_by;
	private String cargo_qty;
	private String no_of_wagon;
	private String rake_consignee_cd;
	@Transient private String rake_consignee_name;
	@Transient private String agent_category;
	
	// Mapping with Agent for Agent Name //
	
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "agent_cd", insertable = false, updatable = false)
		private AgentRegistrationEBean agRegEBean;
		
		@Transient private String agentNm;
		
	// Mapping with Agent for Agent Name //
		
	// Mapping with RailWay Station for Source Station //
	
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "source_stn_cd", insertable = false, updatable = false)
		private RailwayStationEBean railWayStEBean;
		
		@Transient private String sourceStnNm;
		
	// Mapping with RailWay Station for Source Station //
		
	// Mapping with Loco Requisition for Loco Ind No //
	
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "loco_ind_no", insertable = false, updatable = false)
		private LocoRequisitionEBean locoReqEBean;
		
	// Mapping with Loco Requisition for Loco Ind No //
	
	//Mapping with Wagon Detail
		
	/*@OneToMany(mappedBy="rakeGenerationHdr",cascade=CascadeType.ALL)
    private List<WagonDetailEBean> wagon;
	*/
	//Mapping with Vessel Detail
	
	@OneToMany(mappedBy="rakeGenerationHdr",cascade=CascadeType.ALL)
    private List<VesselDetailEBean> vessel;
	
	
	public String getRake_no() {
		return rake_no;
	}
	public void setRake_no(String rake_no) {
		this.rake_no = rake_no;
	}
	public String getTrain_name() {
		return train_name;
	}
	public void setTrain_name(String train_name) {
		this.train_name = train_name;
	}
	public Date getArrival_dt() {
		return arrival_dt;
	}
	public void setArrival_dt(Date arrival_dt) {
		this.arrival_dt = arrival_dt;
	}
	public String getArrival_dt_s() {
		arrival_dt_s=ModelUtil.dateTimeYYYYToString(this.arrival_dt);
		return arrival_dt_s;
	}
	public void setArrival_dt_s(String arrival_dt_s) {
		this.arrival_dt_s = arrival_dt_s;
		this.arrival_dt=ModelUtil.stringToDateTimeYYYY(this.arrival_dt_s);
	}
	public String getPower_no() {
		return power_no;
	}
	public void setPower_no(String power_no) {
		this.power_no = power_no;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getDeparture_flag() {
		return departure_flag;
	}
	public void setDeparture_flag(String departure_flag) {
		this.departure_flag = departure_flag;
	}
	public String getDepartureFlagDesc() {
		return departureFlagDesc;
	}
	public void setDepartureFlagDesc(String departureFlagDesc) {
		this.departureFlagDesc = departureFlagDesc;
	}
	public String getLoco_flag() {
		return loco_flag;
	}
	public void setLoco_flag(String loco_flag) {
		this.loco_flag = loco_flag;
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
	public String getLoco_ind_no() {
		return loco_ind_no;
	}
	public void setLoco_ind_no(String loco_ind_no) {
		this.loco_ind_no = loco_ind_no;
	}
	public String getSource_stn_cd() {
		return source_stn_cd;
	}
	public void setSource_stn_cd(String source_stn_cd) {
		this.source_stn_cd = source_stn_cd;
	}
	public String getAsst_bill_no() {
		return asst_bill_no;
	}
	public void setAsst_bill_no(String asst_bill_no) {
		this.asst_bill_no = asst_bill_no;
	}
	public String getEndr_bill_no() {
		return endr_bill_no;
	}
	public void setEndr_bill_no(String endr_bill_no) {
		this.endr_bill_no = endr_bill_no;
	}
	public String getAsst_done_flag() {
		return asst_done_flag;
	}
	public void setAsst_done_flag(String asst_done_flag) {
		this.asst_done_flag = asst_done_flag;
	}
	public String getAsstDoneFlagDesc() {
		return asstDoneFlagDesc;
	}
	public void setAsstDoneFlagDesc(String asstDoneFlagDesc) {
		this.asstDoneFlagDesc = asstDoneFlagDesc;
	}
	public String getEndr_done_flag() {
		return endr_done_flag;
	}
	public void setEndr_done_flag(String endr_done_flag) {
		this.endr_done_flag = endr_done_flag;
	}
	public String getEndrDoneFlagDesc() {
		return endrDoneFlagDesc;
	}
	public void setEndrDoneFlagDesc(String endrDoneFlagDesc) {
		this.endrDoneFlagDesc = endrDoneFlagDesc;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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
	/*public List<WagonDetailEBean> getWagon() {
		return wagon;
	}
	public void setWagon(List<WagonDetailEBean> wagon) {
		this.wagon = wagon;
	}*/
	public AgentRegistrationEBean getAgRegEBean() {
		return agRegEBean;
	}
	public void setAgRegEBean(AgentRegistrationEBean agRegEBean) {
		this.agRegEBean = agRegEBean;
	}
	public String getAgentNm() {
		if (this.agRegEBean != null)
		{
			return this.agRegEBean.getAgent_nm();
		}
		return agentNm;
	}
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}
	public RailwayStationEBean getRailWayStEBean() {
		return railWayStEBean;
	}
	public void setRailWayStEBean(RailwayStationEBean railWayStEBean) {
		this.railWayStEBean = railWayStEBean;
	}
	public String getSourceStnNm() {
		if (this.railWayStEBean != null)
		{
			return this.railWayStEBean.getStn_name();
		}
		return sourceStnNm;
	}
	public void setSourceStnNm(String sourceStnNm) {
		this.sourceStnNm = sourceStnNm;
	}
	public LocoRequisitionEBean getLocoReqEBean() {
		return locoReqEBean;
	}
	public void setLocoReqEBean(LocoRequisitionEBean locoReqEBean) {
		this.locoReqEBean = locoReqEBean;
	}
	public List<VesselDetailEBean> getVessel() {
		return vessel;
	}
	public void setVessel(List<VesselDetailEBean> vessel) {
		this.vessel = vessel;
	}
	public String getPrivate_flag() {
		return private_flag;
	}
	public void setPrivate_flag(String private_flag) {
		this.private_flag = private_flag;
	}
	public String getPrivateFlagDesc() {
		return privateFlagDesc;
	}
	public void setPrivateFlagDesc(String privateFlagDesc) {
		this.privateFlagDesc = privateFlagDesc;
	}
	public String getCargo_qty() {
		return cargo_qty;
	}
	public void setCargo_qty(String cargo_qty) {
		this.cargo_qty = cargo_qty;
	}
	public String getNo_of_wagon() {
		return no_of_wagon;
	}
	public void setNo_of_wagon(String no_of_wagon) {
		this.no_of_wagon = no_of_wagon;
	}
	public String getRake_consignee_cd() {
		return rake_consignee_cd;
	}
	public void setRake_consignee_cd(String rake_consignee_cd) {
		this.rake_consignee_cd = rake_consignee_cd;
	}
	public String getRake_consignee_name() {
		return rake_consignee_name;
	}
	public void setRake_consignee_name(String rake_consignee_name) {
		this.rake_consignee_name = rake_consignee_name;
	}
	public String getAgent_category() {
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}
	
}
