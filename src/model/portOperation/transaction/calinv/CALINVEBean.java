package model.portOperation.transaction.calinv;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.agent.master.vesselProfile.VesselProfileEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentHeaderEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.common.PortOprTabDetails8025ViewEBean;
import model.vessel.master.port.PortEBean;
import model.vessel.master.vesselType.VesselTypeEBean;

@Entity
@IdClass(CALINVPk.class)
@Table(name="PO_T_CALINV_PCS")
public class CALINVEBean implements IAuditEBean, Serializable 
{
	
	
	 private static final long serialVersionUID = 1L;
	 @Id
	private String calinv_vcn;//PK
	 
	/*************************Fields are newly added by Jayanta Start(25/5/2012)*************************************/ 
	 @Id private String  calinv_amendment_number;
	private String conv_type;
	private String conv_purpose;
	@Temporal(TemporalType.TIMESTAMP)
	private Date conv_date;
	@Transient
	private String conv_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Transient private Date allotedDt;
	@Transient private String allotedDt_s;
	
	
	@Transient private String mtMv; //added by priyanka
	/**************************Fields are newly added by Jayanta End(25/5/2012)************************************/ 
	

	private String calinf_document_number; //FK
   private String calinf_amendment_number;//FK

	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_arrival_date;
	
	@Transient
	private String expected_arrival_date_s;

	@Temporal(TemporalType.TIMESTAMP)
   private Date expected_departure_date;
	@Transient
	  private String expected_departure_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date oil_cess_paid_date;
	@Transient
	@Temporal(TemporalType.TIMESTAMP)
	private String oil_cess_paid_date_s;

	@Temporal(TemporalType.TIMESTAMP)
   private Date oil_cess_valid_date;
	@Transient
	 private String oil_cess_valid_date_s;

	@Temporal(TemporalType.TIMESTAMP)
   private Date pcs_client_time;

	@Temporal(TemporalType.TIMESTAMP)
   private Date msg_trailer_date;

	@Temporal(TemporalType.TIMESTAMP)
   private Date approved_reject_on;

   private String zone_id;

   private String record_type;
  

   private String voyage_number;

   private String imo_number;

   private String vessel_type;

   private String call_sign;

   private String agent_code;

   private String line_mlo_code;

   private String terminal_dock_code;

   private String port_code;

   private String service_name;

   private String departure_port;

   private String last_port;
  
   private String expected_draft;

   private String purpose_of_visit;

   private String tot_num_20_ft_import;

   private String tot_num_40_ft_import;

   private String tot_num_20_ft_export;

   private String tot_num_40_ft_export;

   private String tot_container_tonnage;

   private String cargo_desc;
   
   @Transient
   private String cargo_cd_desc;

   private String cargo_tonnage;

   private String voyage_type;

   private String ship_operation_type;

   private String deck_cargo_tonnage;

   private String status_foreign_coastal;

   private String ballast_cargo_bc;

   private String trade_change;

   private String berthing;

   private String berth_type;

   private String charterer_name;

   private String oil_cess_paid;

   private String port_oil_cess_paid;

   private String double_banking;

   private String fenders_num;

   private String dumb_vsl_barge_tug;

   private String status_flag;

   private String calinf_closure;

   private String approved_reject_by;

   private String remarks;//'approved_reject_remarks' has been modified  by jayanta on 25/5/2012
   
   private String reject_flag;//added by jayanta
   //==================Fildes are added for berman===========
   @Transient
	 private String name_of_master;
   	@Transient
	 private String next_port_of_call;
	@Transient
	 private String next_port_of_call_name;
	 @Transient
	 private String specfic_berth;
	 
	 @Transient
	 private String specficBerthName; // Priyanka added as per instruction of suvashis da @ 07.06.2013 //
	 
	 @Transient
	 private String convAgentName; // Priyanka added as per instruction of suvashis da @ 18.06.2013 //
	 
	 @Transient
	 private String convAgentCd; // Priyanka added as per instruction of suvashis da @ 09.07.2013 //
	 
	 @Transient
	 private String  draft_fwd_meter;
	 @Transient
	 private String draft_aft_meter ;
	 @Transient
	 private String  sailing_draft_fwd;
	 @Transient
	 private String sailing_draft_aft;
	 @Transient
	 private String pi_insurance_valid_upto;
	 @Transient
	 private String  ship_registry_cert_number;
	 @Transient
	 private String  ship_registry_validity_date;
	 @Transient
	 private String   safety_mgmt_certificate;
	 @Transient
	 private String  safety_mgmt_cert_validity_date;
	 @Transient
	 private String loa_meter;
	 @Transient
	 private String  grt_mt;  
	 @Transient
	 private String  nrt_mt;  
	 @Transient
	 private String dwt_mt; 
	 @Transient
	 private String  beam_meter;
	 @Transient
	 private String  agency_code;
	 @Transient
	 private String vespro_document_number, vespro_amendment_number;
	 
	 @Transient
	 private String berman_document_number, berman_ammendment_number;
	 @Transient
	 private String  reduce_grt;  
   //=================Berman===============================
   
	
   String created_by;
  	@Temporal(TemporalType.TIMESTAMP)
  	private Date created_on;
  	String modified_by;
  	@Temporal(TemporalType.TIMESTAMP)
  	private Date modified_on;
  	
  	
  	@Transient
	@Temporal(TemporalType.TIMESTAMP)
  	private Date vessel_no_created_on;
  	
  	
  	@Transient
  	private String vessel_created_by;
  	
  	@Transient
  	private String vessel_number;
  	@Transient
  	private String vessel_name;
 
   
   @Transient
 	private String approvalStatus;
   
   @Transient
   private String vessel_type_name,svagent,imp_exp,cargodesc,ton,status_foreign_coastal_reg;
   
   public String getStatus_foreign_coastal_reg() {
	return status_foreign_coastal_reg;
}

public void setStatus_foreign_coastal_reg(String status_foreign_coastal_reg) {
	this.status_foreign_coastal_reg = status_foreign_coastal_reg;
}


//Added by Nivedita on 28.1.13
   @Transient
   @Temporal(TemporalType.DATE)
 	private Date expected_date_of_berthing;
   @Transient
	private String nationality_of_the_vessel,nationality_of_the_vessel_name,expected_date_of_berthing_s,vessel_no ;
 //Added by Nivedita on 28.1.13
   
   // Mapping by Priyanka : starts //
   
   @NotFound(action=NotFoundAction.IGNORE)
   @OneToOne(fetch = FetchType.EAGER)
   @JoinColumn(name = "imo_number",referencedColumnName = "imo_number",insertable = false, updatable = false)
	private VesselProfileEBean vespro;
   
   // Mapping by Priyanka : ends //
   
   /* *****************************************
	 * Equipment Requisition Part Start Subhajit Saha
	 * *****************************************/		
	 
	 public String getSvagent() {
	return svagent;
}

public void setSvagent(String svagent) {
	this.svagent = svagent;
}

public String getImp_exp() {
	return imp_exp;
}

public void setImp_exp(String imp_exp) {
	this.imp_exp = imp_exp;
}

public String getCargodesc() {
	return cargodesc;
}

public void setCargodesc(String cargodesc) {
	this.cargodesc = cargodesc;
}

public String getTon() {
	return ton;
}

public void setTon(String ton) {
	this.ton = ton;
}


		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "calinv_vcn")
		@Transient private ResourceIndentHeaderEBean resourceIndentHeaderEBean;
	
	/* *****************************************
	 * Equipment Requisition Part End Subhajit Saha
	 * *****************************************/
 	

   public String getApprovalStatus() {
   	
   	if(this.status_flag != null)
 		{
   		int amtNo=Integer.parseInt(this.calinv_amendment_number);
   		
 			if(amtNo>0)
 				return "Approve";
 			else 
 				if(amtNo==0)
 					return "Submit";
 				else
 					return "...";
 		}
		return approvalStatus;
	}


   /***********************Mapping with Transient Variable        Start  JAYANTA PAL(31/5/2012)***************************************/
   @Transient
   private String vslTypeName;
   @Transient 
   private String pcsVslTypeCd;
   
   	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vessel_type",referencedColumnName="vsl_type_cd", insertable = false, updatable = false)
	private VesselTypeEBean vesselTypeEBean;
   
    @Transient private String shippingAgNm;  // added by priyanka as per instruction of suvashis da
	@Transient private String stevedores_agent,stevedores_agent_name;  // added by priyanka as per instruction of suvashis da
	@Transient private String agentName2;  // added by priyanka as per instruction of suvashis da
	
	
	@Transient String agentName;
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_code", referencedColumnName="party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	
	

	@Transient
	private String vslName;
	
	@Transient private String pcsPartyCd;		
	
	@Transient
	String portName;
	@Transient 
	private String pcsPortCd;	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "port_code", referencedColumnName="port_cd", insertable = false, updatable = false)
	private PortEBean portEBean;
	
	
	@Transient
	private String portName2;
	@Transient
	private String pcsPortCd2;	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "departure_port", insertable = false, updatable = false)
	private PortEBean portEBeanForDeparture;

	@Transient
	private String portName3;
	@Transient
	private String pcsPortCd3;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "last_port", insertable = false, updatable = false)
	private PortEBean portEBeanForLastPort;
	
	@Transient
	private String descript;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "purpose_of_visit", referencedColumnName="field_code", insertable = false, updatable = false)
	/* Achintya Start - 10092013 
	 * Type of Change: Commented Transient Annotation 
	 * Reason for Change: To resolve previously existing issue during Unit Testing (Issue ID: VS22AUG13_0021). 
	 * Previous Issue (Not Logged in Issue ID: VS22AUG13_0021): Purpose of Visit field only shows code instead of description. */
	/*@Transient*/ private PortOprTabDetails8025ViewEBean  tabDetails8025ViewEBean;
	/* Achintya End - 10092013 */
	
		@Transient	private String berthingPriority;
	 	@Transient
		private String portName4;
		@Transient private String pcsPortCd4;
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "port_oil_cess_paid", insertable = false, updatable = false)
		private PortEBean portEBeanForOilCess;

		

	  /***********************Mapping with Transient Variable   End  JAYANTA PAL(31/5/2012)***************************************/

	public String getVslName() {
		return vslName;
	}
	
	public void setVslName(String vslName) {
		this.vslName = vslName;
	}

	public String getPcsPartyCd() {
		if(agentRegistrationEBean!=null)
			pcsPartyCd=agentRegistrationEBean.getPcs_party_cd();
		return pcsPartyCd;
	}

	public void setPcsPartyCd(String pcsPartyCd) {
		this.pcsPartyCd = pcsPartyCd;
	}

	public String getPortName4() {
		if(portEBeanForOilCess!=null)
			portName4=portEBeanForOilCess.getPort_nm();
		return portName4;
	}

	public void setPortName4(String portName4) {
		this.portName4 = portName4;
	}

	public PortEBean getPortEBeanForOilCess() {
		return portEBeanForOilCess;
	}

	public void setPortEBeanForOilCess(PortEBean portEBeanForOilCess) {
		this.portEBeanForOilCess = portEBeanForOilCess;
	}
	public String getPcsPortCd4() {
		if(portEBeanForOilCess!=null)
			pcsPortCd4=portEBeanForOilCess.getPcs_port_cd();
		return pcsPortCd4;
	}

	public void setPcsPortCd4(String pcsPortCd4) {
		this.pcsPortCd4 = pcsPortCd4;
	}

	public String getBerthingPriority() {
		return berthingPriority;
	}






	public void setBerthingPriority(String berthingPriority) {
		this.berthingPriority = berthingPriority;
	}


	public String getDescript() {
		if(tabDetails8025ViewEBean!=null)
		descript=tabDetails8025ViewEBean.getDescript();		
		return descript;
	}
	public void setDescript(String descript) {
		this.descript = descript;
	}
	public PortOprTabDetails8025ViewEBean getTabDetails8025ViewEBean() {
		return tabDetails8025ViewEBean;
	}
	public void setTabDetails8025ViewEBean(
			PortOprTabDetails8025ViewEBean tabDetails8025ViewEBean) {
		this.tabDetails8025ViewEBean = tabDetails8025ViewEBean;
	}

	public String getPortName3() {
		if(portEBeanForLastPort!=null)
		portName3=portEBeanForLastPort.getPort_nm();
		return portName3;
	}

	public void setPortName3(String portName3) {
		this.portName3 = portName3;
	}
	public String getPcsPortCd3() {
		if(portEBeanForLastPort!=null)
		pcsPortCd3=portEBeanForLastPort.getPcs_port_cd();
		return pcsPortCd3;
	}
	public void setPcsPortCd3(String pcsPortCd3) {
		this.pcsPortCd3 = pcsPortCd3;
	}
	public PortEBean getPortEBeanForLastPort() {
		return portEBeanForLastPort;
	}

	public void setPortEBeanForLastPort(PortEBean portEBeanForLastPort) {
		this.portEBeanForLastPort = portEBeanForLastPort;
	}

	public String getPortName2() {
		if(portEBeanForDeparture!=null)
		portName2=portEBeanForDeparture.getPort_nm();
		return portName2;
	}

	public void setPortName2(String portName2) {
		this.portName2 = portName2;
	}


	public String getPcsPortCd2() {
		if(portEBeanForDeparture!=null)
		pcsPortCd2=portEBeanForDeparture.getPcs_port_cd();
		return pcsPortCd2;
	}

	public void setPcsPortCd2(String pcsPortCd2) {
		this.pcsPortCd2 = pcsPortCd2;
	}

	public PortEBean getPortEBeanForDeparture() {
		return portEBeanForDeparture;
	}
	public void setPortEBeanForDeparture(PortEBean portEBeanForDeparture) {
		this.portEBeanForDeparture = portEBeanForDeparture;
	}
	public String getPortName() {
		if(portEBean!=null)
		portName=portEBean.getPort_nm();
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	public String getPcsPortCd() {
		if(portEBean!=null)
		pcsPortCd=portEBean.getPcs_port_cd();
		return pcsPortCd;
	}



	public void setPcsPortCd(String pcsPortCd) {
		this.pcsPortCd = pcsPortCd;
	}



	public PortEBean getPortEBean() {
		return portEBean;
	}



	public void setPortEBean(PortEBean portEBean) {
		this.portEBean = portEBean;
	}



	public void setAgentName2(String agentName2) {
		this.agentName2 = agentName2;
	}


	public String getAgentName() {
//		if(agentRegistrationEBean!=null)
//		return agentRegistrationEBean.getAgent_nm();
		return agentName;
	}



	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}



	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}



	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}



	public String getVslTypeName() {
		if(vesselTypeEBean!=null)
		this.vslTypeName=vesselTypeEBean.getVsl_type_name();
		return vslTypeName;
	}



	public void setVslTypeName(String vslTypeName) {
		this.vslTypeName = vslTypeName;
	}



	public VesselTypeEBean getVesselTypeEBean() {
		return vesselTypeEBean;
	}



	public void setVesselTypeEBean(VesselTypeEBean vesselTypeEBean) {
		this.vesselTypeEBean = vesselTypeEBean;
	}



	public String getPcsVslTypeCd() {
		if(vesselTypeEBean!=null)
		pcsVslTypeCd=vesselTypeEBean.getPcs_vsl_type_cd();
		return pcsVslTypeCd;
	}



	public void setPcsVslTypeCd(String pcsVslTypeCd) {
		this.pcsVslTypeCd = pcsVslTypeCd;
	}



	public void setApprovalStatus(String approvalStatus) {
		this.approvalStatus = approvalStatus;
	}



	public Date getExpected_arrival_date() {
		return expected_arrival_date;
	}

	public void setExpected_arrival_date(Date expected_arrival_date) {
		this.expected_arrival_date = expected_arrival_date;
	}

	public Date getExpected_departure_date() {
		return expected_departure_date;
	}

	public void setExpected_departure_date(Date expected_departure_date) {
		this.expected_departure_date = expected_departure_date;
	}

	public Date getOil_cess_paid_date() {
		return oil_cess_paid_date;
	}

	public void setOil_cess_paid_date(Date oil_cess_paid_date) {
		this.oil_cess_paid_date = oil_cess_paid_date;
	}

	public Date getOil_cess_valid_date() {
		return oil_cess_valid_date;
	}

	public void setOil_cess_valid_date(Date oil_cess_valid_date) {
		this.oil_cess_valid_date = oil_cess_valid_date;
	}

	public Date getPcs_client_time() {
		return pcs_client_time;
	}

	public void setPcs_client_time(Date pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}

	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}

	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}

	public Date getApproved_reject_on() {
		return approved_reject_on;
	}

	public void setApproved_reject_on(Date approved_reject_on) {
		this.approved_reject_on = approved_reject_on;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getRecord_type() {
		return record_type;
	}

	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}

	public String getCalinv_vcn() {
		return calinv_vcn;
	}

	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}

	public String getVoyage_number() {
		return voyage_number;
	}

	public void setVoyage_number(String voyage_number) {
		this.voyage_number = voyage_number;
	}

	public String getImo_number() {
		return imo_number;
	}

	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}

	public String getVessel_type() {
		return vessel_type;
	}

	public void setVessel_type(String vessel_type) {
		this.vessel_type = vessel_type;
	}

	public String getCall_sign() {
		return call_sign;
	}

	public void setCall_sign(String call_sign) {
		this.call_sign = call_sign;
	}

	public String getAgent_code() {
		return agent_code;
	}

	public void setAgent_code(String agent_code) {
		this.agent_code = agent_code;
	}

	public String getLine_mlo_code() {
		return line_mlo_code;
	}

	public void setLine_mlo_code(String line_mlo_code) {
		this.line_mlo_code = line_mlo_code;
	}

	public String getTerminal_dock_code() {
		return terminal_dock_code;
	}

	public void setTerminal_dock_code(String terminal_dock_code) {
		this.terminal_dock_code = terminal_dock_code;
	}

	public String getPort_code() {
		return port_code;
	}

	public void setPort_code(String port_code) {
		this.port_code = port_code;
	}

	public String getService_name() {
		return service_name;
	}

	public void setService_name(String service_name) {
		this.service_name = service_name;
	}

	public String getDeparture_port() {
		return departure_port;
	}

	public void setDeparture_port(String departure_port) {
		this.departure_port = departure_port;
	}

	public String getLast_port() {
		return last_port;
	}

	public void setLast_port(String last_port) {
		this.last_port = last_port;
	}

	
	public String getExpected_draft() {
		return expected_draft;
	}



	public void setExpected_draft(String expected_draft) {
		this.expected_draft = expected_draft;
	}



	public String getPurpose_of_visit() {
		return purpose_of_visit;
	}

	public void setPurpose_of_visit(String purpose_of_visit) {
		this.purpose_of_visit = purpose_of_visit;
	}

	
	

	public String getCargo_desc() {
		return cargo_desc;
	}

	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}

	

	public String getVoyage_type() {
		return voyage_type;
	}

	public void setVoyage_type(String voyage_type) {
		this.voyage_type = voyage_type;
	}

	public String getShip_operation_type() {
		return ship_operation_type;
	}

	public void setShip_operation_type(String ship_operation_type) {
		this.ship_operation_type = ship_operation_type;
	}

	

	public String getCargo_tonnage() {
		return cargo_tonnage;
	}



	public void setCargo_tonnage(String cargo_tonnage) {
		this.cargo_tonnage = cargo_tonnage;
	}



	public String getDeck_cargo_tonnage() {
		return deck_cargo_tonnage;
	}



	public void setDeck_cargo_tonnage(String deck_cargo_tonnage) {
		this.deck_cargo_tonnage = deck_cargo_tonnage;
	}



	public String getStatus_foreign_coastal() {
		return status_foreign_coastal;
	}

	public void setStatus_foreign_coastal(String status_foreign_coastal) {
		this.status_foreign_coastal = status_foreign_coastal;
	}

	public String getBallast_cargo_bc() {
		return ballast_cargo_bc;
	}

	public void setBallast_cargo_bc(String ballast_cargo_bc) {
		this.ballast_cargo_bc = ballast_cargo_bc;
	}

	public String getTrade_change() {
		return trade_change;
	}

	public void setTrade_change(String trade_change) {
		this.trade_change = trade_change;
	}

	public String getBerthing() {
		return berthing;
	}

	public void setBerthing(String berthing) {
		this.berthing = berthing;
	}

	public String getBerth_type() {
		return berth_type;
	}

	public void setBerth_type(String berth_type) {
		this.berth_type = berth_type;
	}

	public String getCharterer_name() {
		return charterer_name;
	}

	public void setCharterer_name(String charterer_name) {
		this.charterer_name = charterer_name;
	}

	public String getOil_cess_paid() {
		return oil_cess_paid;
	}

	public void setOil_cess_paid(String oil_cess_paid) {
		this.oil_cess_paid = oil_cess_paid;
	}

	public String getPort_oil_cess_paid() {
		return port_oil_cess_paid;
	}

	public void setPort_oil_cess_paid(String port_oil_cess_paid) {
		this.port_oil_cess_paid = port_oil_cess_paid;
	}

	public String getDouble_banking() {
		return double_banking;
	}

	public void setDouble_banking(String double_banking) {
		this.double_banking = double_banking;
	}

	

	public String getFenders_num() {
		return fenders_num;
	}



	public void setFenders_num(String fenders_num) {
		this.fenders_num = fenders_num;
	}



	public String getDumb_vsl_barge_tug() {
		return dumb_vsl_barge_tug;
	}

	public void setDumb_vsl_barge_tug(String dumb_vsl_barge_tug) {
		this.dumb_vsl_barge_tug = dumb_vsl_barge_tug;
	}

	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}

	

	public String getApproved_reject_by() {
		return approved_reject_by;
	}

	public void setApproved_reject_by(String approved_reject_by) {
		this.approved_reject_by = approved_reject_by;
	}

	

	public String getRemarks() {
		return remarks;
	}



	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	
	public String getCalinf_document_number() {
		return calinf_document_number;
	}

	public void setCalinf_document_number(String calinf_document_number) {
		
		
		this.calinf_document_number = calinf_document_number;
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

	public Date getVessel_no_created_on() {
		return vessel_no_created_on;
	}

	public void setVessel_no_created_on(Date vessel_no_created_on) {
		this.vessel_no_created_on = vessel_no_created_on;
	}

	public String getVessel_created_by() {
		return vessel_created_by;
	}

	public void setVessel_created_by(String vessel_created_by) {
		this.vessel_created_by = vessel_created_by;
	}

	public String getVessel_number() {
		return vessel_number;
	}

	public void setVessel_number(String vessel_number) {
		this.vessel_number = vessel_number;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}



	public String getCalinf_amendment_number() {
		return calinf_amendment_number;
	}



	public void setCalinf_amendment_number(String calinf_amendment_number) {
		this.calinf_amendment_number = calinf_amendment_number;
	}



	public String getTot_num_20_ft_import() {
		return tot_num_20_ft_import;
	}



	public void setTot_num_20_ft_import(String tot_num_20_ft_import) {
		this.tot_num_20_ft_import = tot_num_20_ft_import;
	}



	public String getTot_num_40_ft_import() {
		return tot_num_40_ft_import;
	}



	public void setTot_num_40_ft_import(String tot_num_40_ft_import) {
		this.tot_num_40_ft_import = tot_num_40_ft_import;
	}



	public String getTot_num_20_ft_export() {
		return tot_num_20_ft_export;
	}



	public void setTot_num_20_ft_export(String tot_num_20_ft_export) {
		this.tot_num_20_ft_export = tot_num_20_ft_export;
	}



	public String getTot_num_40_ft_export() {
		return tot_num_40_ft_export;
	}



	public void setTot_num_40_ft_export(String tot_num_40_ft_export) {
		this.tot_num_40_ft_export = tot_num_40_ft_export;
	}



	public String getTot_container_tonnage() {
		return tot_container_tonnage;
	}



	public void setTot_container_tonnage(String tot_container_tonnage) {
		this.tot_container_tonnage = tot_container_tonnage;
	}



	public String getCalinf_closure() {
		return calinf_closure;
	}



	public void setCalinf_closure(String calinf_closure) {
		this.calinf_closure = calinf_closure;
	}



	public ResourceIndentHeaderEBean getResourceIndentHeaderEBean() {
		return resourceIndentHeaderEBean;
	}



	public void setResourceIndentHeaderEBean(ResourceIndentHeaderEBean resourceIndentHeaderEBean) {
		this.resourceIndentHeaderEBean = resourceIndentHeaderEBean;
	}



	public String getCalinv_amendment_number() {
		return calinv_amendment_number;
	}



	public void setCalinv_amendment_number(String calinv_amendment_number) {
		this.calinv_amendment_number = calinv_amendment_number;
	}



	public String getConv_type() {
		return conv_type;
	}



	public void setConv_type(String conv_type) {
		this.conv_type = conv_type;
	}



	public String getConv_purpose() {
		return conv_purpose;
	}



	public void setConv_purpose(String conv_purpose) {
		this.conv_purpose = conv_purpose;
	}



	public Date getConv_date() {
		return conv_date;
	}



	public void setConv_date(Date conv_date) {
		this.conv_date = conv_date;
	}



	public String getExpected_arrival_date_s() {
		expected_arrival_date_s=ModelUtil.dateTimeYYYYToString(this.expected_arrival_date);
		return expected_arrival_date_s;
	}



	public void setExpected_arrival_date_s(String expected_arrival_date_s) {
		this.expected_arrival_date_s = expected_arrival_date_s;
		this.expected_arrival_date=ModelUtil.stringToDateTimeYYYY(expected_arrival_date_s);
		
	}
	public String getExpected_departure_date_s() {
		expected_departure_date_s=ModelUtil.dateTimeYYYYToString(this.expected_departure_date);
		return expected_departure_date_s;
	}
	public void setExpected_departure_date_s(String expected_departure_date_s) {
		this.expected_departure_date_s = expected_departure_date_s;
		this.expected_departure_date=ModelUtil.stringToDateTimeYYYY(expected_departure_date_s);
		
	}
	public String getOil_cess_paid_date_s() {
		oil_cess_paid_date_s=ModelUtil.dateTimeYYYYToString(this.oil_cess_paid_date);
		return oil_cess_paid_date_s;
	}

	public void setOil_cess_paid_date_s(String oil_cess_paid_date_s) {
		this.oil_cess_paid_date=ModelUtil.stringToDateTimeYYYY(oil_cess_paid_date_s);
		this.oil_cess_paid_date_s = oil_cess_paid_date_s;
	}
	public String getOil_cess_valid_date_s() {
		oil_cess_valid_date_s=ModelUtil.dateTimeYYYYToString(this.oil_cess_valid_date);
		return oil_cess_valid_date_s;
	}

	public void setOil_cess_valid_date_s(String oil_cess_valid_date_s) {
		this.oil_cess_valid_date=ModelUtil.stringToDateTimeYYYY(oil_cess_valid_date_s);
		this.oil_cess_valid_date_s = oil_cess_valid_date_s;
	}

	public String getConv_date_s() {
		conv_date_s=ModelUtil.dateTimeYYYYToString(this.conv_date);
		return conv_date_s;
	}

	public void setConv_date_s(String conv_date_s) {
		this.conv_date=ModelUtil.stringToDateTimeYYYY(conv_date_s);
		this.conv_date_s = conv_date_s;
	}

	public String getVessel_type_name() {
		return vessel_type_name;
	}

	public void setVessel_type_name(String vessel_type_name) {
		this.vessel_type_name = vessel_type_name;
	}

	public String getReject_flag() {
		return reject_flag;
	}

	public void setReject_flag(String reject_flag) {
		this.reject_flag = reject_flag;
	}

	public String getName_of_master() {
		return name_of_master;
	}

	public void setName_of_master(String name_of_master) {
		this.name_of_master = name_of_master;
	}

	public String getNext_port_of_call() {
		return next_port_of_call;
	}

	public void setNext_port_of_call(String next_port_of_call) {
		this.next_port_of_call = next_port_of_call;
	}

	public String getSpecfic_berth() {
		return specfic_berth;
	}

	public void setSpecfic_berth(String specfic_berth) {
		this.specfic_berth = specfic_berth;
	}

	public String getDraft_fwd_meter() {
		return draft_fwd_meter;
	}

	public void setDraft_fwd_meter(String draft_fwd_meter) {
		this.draft_fwd_meter = draft_fwd_meter;
	}

	public String getDraft_aft_meter() {
		return draft_aft_meter;
	}

	public void setDraft_aft_meter(String draft_aft_meter) {
		this.draft_aft_meter = draft_aft_meter;
	}

	public String getSailing_draft_fwd() {
		return sailing_draft_fwd;
	}

	public void setSailing_draft_fwd(String sailing_draft_fwd) {
		this.sailing_draft_fwd = sailing_draft_fwd;
	}

	public String getSailing_draft_aft() {
		return sailing_draft_aft;
	}

	public void setSailing_draft_aft(String sailing_draft_aft) {
		this.sailing_draft_aft = sailing_draft_aft;
	}

	public String getPi_insurance_valid_upto() {
		return pi_insurance_valid_upto;
	}

	public void setPi_insurance_valid_upto(String pi_insurance_valid_upto) {
		this.pi_insurance_valid_upto = pi_insurance_valid_upto;
	}

	public String getShip_registry_cert_number() {
		return ship_registry_cert_number;
	}

	public void setShip_registry_cert_number(String ship_registry_cert_number) {
		this.ship_registry_cert_number = ship_registry_cert_number;
	}

	public String getShip_registry_validity_date() {
		return ship_registry_validity_date;
	}

	public void setShip_registry_validity_date(String ship_registry_validity_date) {
		this.ship_registry_validity_date = ship_registry_validity_date;
	}

	public String getSafety_mgmt_certificate() {
		return safety_mgmt_certificate;
	}

	public void setSafety_mgmt_certificate(String safety_mgmt_certificate) {
		this.safety_mgmt_certificate = safety_mgmt_certificate;
	}

	public String getSafety_mgmt_cert_validity_date() {
		return safety_mgmt_cert_validity_date;
	}

	public void setSafety_mgmt_cert_validity_date(
			String safety_mgmt_cert_validity_date) {
		this.safety_mgmt_cert_validity_date = safety_mgmt_cert_validity_date;
	}

	public String getLoa_meter() {
		return loa_meter;
	}

	public void setLoa_meter(String loa_meter) {
		this.loa_meter = loa_meter;
	}

	public String getGrt_mt() {
		return grt_mt;
	}

	public void setGrt_mt(String grt_mt) {
		this.grt_mt = grt_mt;
	}

	public String getNrt_mt() {
		return nrt_mt;
	}

	public void setNrt_mt(String nrt_mt) {
		this.nrt_mt = nrt_mt;
	}

	public String getDwt_mt() {
		return dwt_mt;
	}

	public void setDwt_mt(String dwt_mt) {
		this.dwt_mt = dwt_mt;
	}

	public String getBeam_meter() {
		return beam_meter;
	}

	public void setBeam_meter(String beam_meter) {
		this.beam_meter = beam_meter;
	}

	public String getAgency_code() {
		return agency_code;
	}

	public void setAgency_code(String agency_code) {
		this.agency_code = agency_code;
	}

	public String getNext_port_of_call_name() {
		return next_port_of_call_name;
	}

	public void setNext_port_of_call_name(String next_port_of_call_name) {
		this.next_port_of_call_name = next_port_of_call_name;
	}

	public String getVespro_document_number() {
		return vespro_document_number;
	}

	public void setVespro_document_number(String vespro_document_number) {
		this.vespro_document_number = vespro_document_number;
	}

	public String getVespro_amendment_number() {
		return vespro_amendment_number;
	}

	public void setVespro_amendment_number(String vespro_amendment_number) {
		this.vespro_amendment_number = vespro_amendment_number;
	}

	public String getBerman_document_number() {
		return berman_document_number;
	}

	public void setBerman_document_number(String berman_document_number) {
		this.berman_document_number = berman_document_number;
	}

	public String getBerman_ammendment_number() {
		return berman_ammendment_number;
	}

	public void setBerman_ammendment_number(String berman_ammendment_number) {
		this.berman_ammendment_number = berman_ammendment_number;
	}

	public String getReduce_grt() {
		return reduce_grt;
	}

	public void setReduce_grt(String reduce_grt) {
		this.reduce_grt = reduce_grt;
	}
	
	//Added
	public String getNationality_of_the_vessel() {
		if(vespro!=null)
		{
			return vespro.getNationality_of_the_vessel();
		}
		return nationality_of_the_vessel;
	}

	public void setNationality_of_the_vessel(String nationality_of_the_vessel) {
		this.nationality_of_the_vessel = nationality_of_the_vessel;
	}

	public String getStevedores_agent() {
		if(vespro!=null)
		{
			return vespro.getAgency_code();
		}
		return stevedores_agent;
	}

	public void setStevedores_agent(String stevedores_agent) {
		this.stevedores_agent = stevedores_agent;
	}

/*	public String getRequired_from_date_s() {
		required_from_date_s=ModelUtil.dateYYYYToString(this.required_from_date);
		return required_from_date_s;
	}

	public void setRequired_from_date_s(String required_from_date_s) {
		this.required_from_date=ModelUtil.stringToDateYYYY(required_from_date_s);
		this.required_from_date_s = required_from_date_s;
	}

	public Date getRequired_from_date() {
		return required_from_date;
	}

	public void setRequired_from_date(Date required_from_date) {
		this.required_from_date = required_from_date;
	}*/

	public Date getExpected_date_of_berthing() {
		return expected_date_of_berthing;
	}

	public void setExpected_date_of_berthing(Date expected_date_of_berthing) {
		this.expected_date_of_berthing = expected_date_of_berthing;
	}

	public String getExpected_date_of_berthing_s() {
		expected_date_of_berthing_s=ModelUtil.dateYYYYToString(this.expected_date_of_berthing);
		return expected_date_of_berthing_s;
		
	}

	public void setExpected_date_of_berthing_s(String expected_date_of_berthing_s) {

		this.expected_date_of_berthing=ModelUtil.stringToDateYYYY(expected_date_of_berthing_s);
		this.expected_date_of_berthing_s = expected_date_of_berthing_s;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getNationality_of_the_vessel_name() {
		if(vespro!=null)
		{
			return vespro.getNationality_of_the_vessel_name();
		}
		return nationality_of_the_vessel_name;
	}

	public void setNationality_of_the_vessel_name(
			String nationality_of_the_vessel_name) {
		this.nationality_of_the_vessel_name = nationality_of_the_vessel_name;
	}

	public String getStevedores_agent_name() {
//		if(agentRegistrationEBean!=null)
//		{
//			return agentRegistrationEBean.getAgent_nm();
//		}
		return stevedores_agent_name;
	}

	public void setStevedores_agent_name(String stevedores_agent_name) {
		this.stevedores_agent_name = stevedores_agent_name;
	}

	 public String getCargo_cd_desc() {
			return cargo_cd_desc;
		}

		public void setCargo_cd_desc(String cargo_cd_desc) {
			this.cargo_cd_desc = cargo_cd_desc;
		}

		public String getMtMv() {
			return mtMv;
		}

		public void setMtMv(String mtMv) {
			this.mtMv = mtMv;
		}

		public String getSpecficBerthName() {
			return specficBerthName;
		}

		public void setSpecficBerthName(String specficBerthName) {
			this.specficBerthName = specficBerthName;
		}

		public VesselProfileEBean getVespro() {
			return vespro;
		}

		public void setVespro(VesselProfileEBean vespro) {
			this.vespro = vespro;
		}

		public String getConvAgentName() {
			if(agentRegistrationEBean!=null)
				return agentRegistrationEBean.getAgent_nm();
			return convAgentName;
		}

		public void setConvAgentName(String convAgentName) {
			this.convAgentName = convAgentName;
		}

		public String getConvAgentCd() {
			return convAgentCd;
		}

		public void setConvAgentCd(String convAgentCd) {
			this.convAgentCd = convAgentCd;
		}
	//Added

		public String getShippingAgNm() {
			return shippingAgNm;
		}

		public void setShippingAgNm(String shippingAgNm) {
			this.shippingAgNm = shippingAgNm;
		}

		public String getAgentName2() {
			return agentName2;
		}

		public Date getAllotedDt() {
			return allotedDt;
		}

		public void setAllotedDt(Date allotedDt) {
			this.allotedDt = allotedDt;
		}

		public String getAllotedDt_s() {
			allotedDt_s=ModelUtil.dateTimeYYYYToString(this.allotedDt);
			return allotedDt_s;
		}

		public void setAllotedDt_s(String allotedDt_s) {
			this.allotedDt_s = allotedDt_s;
			this.allotedDt=ModelUtil.stringToDateTimeYYYY(allotedDt_s);
		}
}
