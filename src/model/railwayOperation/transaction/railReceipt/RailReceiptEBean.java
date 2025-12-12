/*********************************************************************
*
* File Name:				RailReceiptEBean.java
* Date of Creation:		    23-AUG-2012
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

package model.railwayOperation.transaction.railReceipt;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.JoinColumn;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import model.railwayOperation.master.owingRailway.OwingRailwayEBean;
import model.railwayOperation.master.railwayStation.RailwayStationEBean;
import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;


@Entity
@IdClass(RailReceiptPK.class)
@Table(name="RO_TH_IN_RAIL_RECEIPT")
public class RailReceiptEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id private String rr_no;
	@Id private String srl_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date rr_dt;
	@Transient private String rr_dt_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date rr_recv_dt;
	@Transient private String rr_recv_dt_s;
	
	private String inv_no;
	private String foreign_local_flag;
	private String handle_agent_cd;
	private String from_stn;
	private String to_stn;
	private String from_or_cd;
	private String agent_cd;
	private String freight_amt;
	private String other_charge;
	private String surcharge;
	private String remark;
	private String total_chargeable_wt;
	private String zone_id;
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String modified_by;
	
	private String rake_no;
	private String agent_category;
	@Transient private String foreignLocalFlagDesc;
//	@Transient private String agent_category;
	
	
/*	public String getAgent_category() {
		if (this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_category();
		}
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}*/



	public String getAgent_category() {
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}
	@OneToMany(mappedBy="railReceiptEBean",cascade=CascadeType.ALL)
    private List<WagonEBean> wagonEBean;
	
	
	public List<WagonEBean> getWagonEBean() {
		return wagonEBean;
	}
	public void setWagonEBean(List<WagonEBean> wagonEBean) {
		this.wagonEBean = wagonEBean;
	}
	
	
	public String getForeignLocalFlagDesc() {
		if(this.foreign_local_flag != null)
		{
			if(this.foreign_local_flag.equals("F"))
				return "Foreign";
			else 
				if(this.foreign_local_flag.equals("L"))
					return "Local";
				else
					return "...";
		}
		return foreignLocalFlagDesc;
	}
	public void setForeignLocalFlagDesc(String foreignLocalFlagDesc) {
		this.foreignLocalFlagDesc = foreignLocalFlagDesc;
	}
	
	public String getRr_no() {
		return rr_no;
	}
	public void setRr_no(String rr_no) {
		this.rr_no = rr_no;
	}
	public String getSrl_no() {
		return srl_no;
	}
	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
	}
	public Date getRr_dt() {
		return rr_dt;
	}
	public void setRr_dt(Date rr_dt) {
		this.rr_dt = rr_dt;
	}
	public String getRr_dt_s() {
		rr_dt_s=ModelUtil.dateTimeYYYYToString(this.rr_dt);
		return rr_dt_s;
	}
	public void setRr_dt_s(String rr_dt_s) {
		this.rr_dt_s = rr_dt_s;
		this.rr_dt=ModelUtil.stringToDateTimeYYYY(this.rr_dt_s);
	}
	public Date getRr_recv_dt() {
		return rr_recv_dt;
	}
	public void setRr_recv_dt(Date rr_recv_dt) {
		this.rr_recv_dt = rr_recv_dt;
	}
	public String getRr_recv_dt_s() {
		rr_recv_dt_s=ModelUtil.dateTimeYYYYToString(this.rr_recv_dt);
		return rr_recv_dt_s;
	}
	public void setRr_recv_dt_s(String rr_recv_dt_s) {
		this.rr_recv_dt_s = rr_recv_dt_s;
		this.rr_recv_dt=ModelUtil.stringToDateTimeYYYY(this.rr_recv_dt_s);
	}
	public String getInv_no() {
		return inv_no;
	}
	public void setInv_no(String inv_no) {
		this.inv_no = inv_no;
	}
	public String getForeign_local_flag() {
		return foreign_local_flag;
	}
	public void setForeign_local_flag(String foreign_local_flag) {
		this.foreign_local_flag = foreign_local_flag;
	}
	public String getHandle_agent_cd() {
		return handle_agent_cd;
	}
	public void setHandle_agent_cd(String handle_agent_cd) {
		this.handle_agent_cd = handle_agent_cd;
	}
	public String getFrom_stn() {
		return from_stn;
	}
	public void setFrom_stn(String from_stn) {
		this.from_stn = from_stn;
	}
	public String getTo_stn() {
		return to_stn;
	}
	public void setTo_stn(String to_stn) {
		this.to_stn = to_stn;
	}
	public String getFrom_or_cd() {
		return from_or_cd;
	}
	public void setFrom_or_cd(String from_or_cd) {
		this.from_or_cd = from_or_cd;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getFreight_amt() {
		return freight_amt;
	}
	public void setFreight_amt(String freight_amt) {
		this.freight_amt = freight_amt;
	}
	public String getOther_charge() {
		return other_charge;
	}
	public void setOther_charge(String other_charge) {
		this.other_charge = other_charge;
	}
	public String getSurcharge() {
		return surcharge;
	}
	public void setSurcharge(String surcharge) {
		this.surcharge = surcharge;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getTotal_chargeable_wt() {
		return total_chargeable_wt;
	}
	public void setTotal_chargeable_wt(String total_chargeable_wt) {
		this.total_chargeable_wt = total_chargeable_wt;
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
	/* Mapping for Owing Code starts.....*/
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "from_or_cd", insertable = false, updatable = false)
	private OwingRailwayEBean owingRailwayEBean;
	

	@Transient
	private String orDesc;


	public OwingRailwayEBean getOwingRailwayEBean() {
		return owingRailwayEBean;
	}
	public void setOwingRailwayEBean(OwingRailwayEBean owingRailwayEBean) {
		this.owingRailwayEBean = owingRailwayEBean;
	}
	public String getOrDesc() {
		if (this.owingRailwayEBean != null)
		{
			return this.owingRailwayEBean.getOr_desc();
		}
		return orDesc;
	}
	public void setOrDesc(String orDesc) {
		this.orDesc = orDesc;
	}
	/* Mapping for Owing Code ends.....*/
	
	/* Mapping for Handle Agent Code starts.....*/
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "handle_agent_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
//	
//	@Transient
//	private String agentCd;

	@Transient
	private String agentNm;
	
	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}
	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}
//	public String getAgentCd() {
//		return agentCd;
//	}
//	public void setAgentCd(String agentCd) {
//		this.agentCd = agentCd;
//	}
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
	
		/* Mapping for Handle Agent Code ends.....*/
	
	/* Mapping for  Agent Code starts.....*/
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean1;
	

		public AgentRegistrationEBean getAgentRegistrationEBean1() {
		return agentRegistrationEBean1;
		}
		public void setAgentRegistrationEBean1(
			AgentRegistrationEBean agentRegistrationEBean1) {
		this.agentRegistrationEBean1 = agentRegistrationEBean1;
		}
	
		@Transient
		private String agentName;
		
		public String getAgentName() {
			if (this.agentRegistrationEBean1 != null)
			{
				return this.agentRegistrationEBean1.getAgent_nm();
			}
			return agentName;
		}
		public void setAgentName(String agentName) {
			this.agentName = agentName;
		}
		
		/* Mapping for  Agent Code ends.....*/
	
		// Mapping with RailWay Station  //
	
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "from_stn", insertable = false, updatable = false)
			private RailwayStationEBean railWayStEBean;
			
			@Transient private String frmStnNm;


			public RailwayStationEBean getRailWayStEBean() {
				return railWayStEBean;
			}
			public void setRailWayStEBean(RailwayStationEBean railWayStEBean) {
				this.railWayStEBean = railWayStEBean;
			}
			public String getFrmStnNm() {
				if (this.railWayStEBean != null)
				{
					return this.railWayStEBean.getStn_name();
				}
				return frmStnNm;
			}
			public void setFrmStnNm(String frmStnNm) {
				this.frmStnNm = frmStnNm;
			}
			
			@Transient private String toStnNm;


			public String getToStnNm() {
				if (this.railWayStEBean != null)
				{
					return this.railWayStEBean.getStn_name();
				}
				return toStnNm;
			}
			public void setToStnNm(String toStnNm) {
				this.toStnNm = toStnNm;
			}
			public String getRake_no() {
				return rake_no;
			}
			public void setRake_no(String rake_no) {
				this.rake_no = rake_no;
			}
			
		
			// Mapping with RailWay Station//
}
