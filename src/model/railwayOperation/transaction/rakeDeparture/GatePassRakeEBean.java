package model.railwayOperation.transaction.rakeDeparture;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.railwayOperation.master.owingRailway.OwingRailwayEBean;
import model.railwayOperation.master.railwayStation.RailwayStationEBean;
import model.railwayOperation.transaction.placementForLoading.PlacementForLoadingEBean;
import model.railwayOperation.transaction.placementForLoading.PlacementForLoadingPK;
import model.util.IAuditEBean;

@Entity
@IdClass(GatePassRakePK.class)
@Table(name="RO_TD_REQ_GATE_PASS_RAKE")
public class GatePassRakeEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String gate_pass_no;
	@Id private String rake_no; 
	
	//private String gate_pass_no; 
	private String destination_stn_cd; 
	@Transient private String destination_stn;
	//For From OR Code(starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "destination_stn_cd", insertable = false, updatable = false)
	private RailwayStationEBean railwayStationEBean;
	//For From OR Code(ends)
		
	private String from_or_cd; 
	@Transient private String from_or;
	//For From OR Code(starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "from_or_cd", insertable = false, updatable = false)
	private OwingRailwayEBean fromOwingRailwayEBean;
	//For From OR Code(ends)
	
	private String to_or_cd; 
	@Transient private String to_or;
	//For From OR Code(starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "to_or_cd", insertable = false, updatable = false)
	private OwingRailwayEBean toOwingRailwayEBean;
	//For From OR Code(ends)
	
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@ManyToOne
	@JoinColumns(
		{
		 @JoinColumn(name="gate_pass_no",referencedColumnName="gate_pass_no",insertable=false,updatable=false)
		}
	)
	private GatePassRakeHdrEBean gatePassReq;
	
	public GatePassRakeHdrEBean getGatePassReq() {
		return gatePassReq;
	}
	public void setGatePassReq(GatePassRakeHdrEBean gatePassReq) {
		this.gatePassReq = gatePassReq;
	}

	public String getGate_pass_no() {
		return gate_pass_no;
	}
	public void setGate_pass_no(String gate_pass_no) {
		this.gate_pass_no = gate_pass_no;
	}
	public String getDestination_stn_cd() {
		return destination_stn_cd;
	}
	public void setDestination_stn_cd(String destination_stn_cd) {
		this.destination_stn_cd = destination_stn_cd;
	}
	public String getFrom_or_cd() {
		return from_or_cd;
	}
	public void setFrom_or_cd(String from_or_cd) {
		this.from_or_cd = from_or_cd;
	}
	public String getTo_or_cd() {
		return to_or_cd;
	}
	public void setTo_or_cd(String to_or_cd) {
		this.to_or_cd = to_or_cd;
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
	public String getDestination_stn() {
		if (this.railwayStationEBean != null)
		{
			return this.railwayStationEBean.getStn_name();
		}
		return destination_stn;
	}
	public void setDestination_stn(String destination_stn) {
		this.destination_stn = destination_stn;
	}
	public RailwayStationEBean getRailwayStationEBean() {
		return railwayStationEBean;
	}
	public void setRailwayStationEBean(RailwayStationEBean railwayStationEBean) {
		this.railwayStationEBean = railwayStationEBean;
	}
	public String getFrom_or() {
		if (this.fromOwingRailwayEBean != null)
		{
			return this.fromOwingRailwayEBean.getOr_desc();
		}
		return from_or;
	}
	public void setFrom_or(String from_or) {
		this.from_or = from_or;
	}
	public OwingRailwayEBean getFromOwingRailwayEBean() {
		return fromOwingRailwayEBean;
	}
	public void setFromOwingRailwayEBean(OwingRailwayEBean fromOwingRailwayEBean) {
		this.fromOwingRailwayEBean = fromOwingRailwayEBean;
	}
	public String getTo_or() {
		if (this.toOwingRailwayEBean != null)
		{
			return this.toOwingRailwayEBean.getOr_desc();
		}
		return to_or;
	}
	public void setTo_or(String to_or) {
		this.to_or = to_or;
	}
	public OwingRailwayEBean getToOwingRailwayEBean() {
		return toOwingRailwayEBean;
	}
	public void setToOwingRailwayEBean(OwingRailwayEBean toOwingRailwayEBean) {
		this.toOwingRailwayEBean = toOwingRailwayEBean;
	}
	public String getRake_no() {
		return rake_no;
	}
	public void setRake_no(String rake_no) {
		this.rake_no = rake_no;
	}
	
	
}
