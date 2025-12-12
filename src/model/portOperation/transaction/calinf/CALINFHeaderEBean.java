package model.portOperation.transaction.calinf;

import java.io.File;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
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
import model.portOperation.master.configuration.TabDetPCSEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;


@Entity
@IdClass(CALINFHeaderPk.class)
@Table(name="PO_TH_CALINF_PCS")
public class CALINFHeaderEBean implements IAuditEBean, Serializable 
{
	private static final long serialVersionUID = 1L;		
	
	@Id private String calinf_document_number; 
	@Id private String calinf_amendment_number; 				
	
	private String record_type; 
	private String voyage_number; 
	private String imo_number; 				
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "imo_number", insertable = false, updatable = false)
	private CALINFVessTypeViewEBean calinfViewEBean;
	
	private String vessel_type;			
	@Transient private String vslName;
	@Transient private String pcsVslTypeCd;		
	@Transient private String vslTypeName;	
	
//	@Transient	String vslTypeName;	
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "vessel_type", insertable = false, updatable = false)
//	private VesselTypeEBean vesselTypeEBean;
	
	
	private String call_sign; 
	private String agent_code; 				
	@Transient
	String agentName;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;

	@Transient private String pcsPartyCd;		
	
	
	private String line_mlo_code; 			
	@Transient
	String agentName2;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "line_mlo_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBeanForMloCode;	
	
	private String terminal_dock_code; 
	private String port_code; 					
	@Transient
	String portName;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "port_code", insertable = false, updatable = false)
	private PortEBean portEBean;

	@Transient private String pcsPortCd;		
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_arrival_date;
	//	FOR NON - DB Field
	@Transient
	String expected_arrival_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_departure_date;
	//	FOR NON - DB Field
	@Transient
	String expected_departure_date_s;
	
	private String service_name; 
	private String departure_port; 			
	@Transient
	String portName2;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "departure_port", insertable = false, updatable = false)
	private PortEBean portEBeanForDeparture;

	@Transient private String pcsPortCd2;		
	
	
	private String last_port; 				
	@Transient
	String portName3;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "last_port", insertable = false, updatable = false)
	private PortEBean portEBeanForLastPort;

	@Transient private String pcsPortCd3;		
	
	
	private String expected_draft; 		
	private String purpose_of_visit; 		
	@Transient
	String descript;
	
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "purpose_of_visit", insertable = false, updatable = false)
	@Transient private TabDetPCSEBean tabdetPCSEBean;
	
	private String tot_num_20_ft_import; 
	private String tot_num_40_ft_import; 
	private String tot_num_20_ft_export; 
	private String tot_num_40_ft_export; 
	private String tot_container_tonnage; 
	private String cargo_desc; 
	private String cargo_tonnage; 
	
	private String voyage_type; 
	private String ship_operation_type; 
	@Transient private String shipOpTypeDesc;	// Transient field added on 08.10.2012.
	
	private String deck_cargo_tonnage; 
	private String status_foreign_coastal; 
	private String ballast_cargo_bc; 
	private String trade_change; 
	private String berthing; 				
	@Transient
	String berthingPriority;
	
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "berthing", insertable = false, updatable = false)
	@Transient private TabDetPCSEBean tabdetPCSEBean2;

	
	private String berth_type; 
	private String charterer_name; 
	private String oil_cess_paid; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date oil_cess_paid_date;
	//	FOR NON - DB Field
	@Transient
	String oil_cess_paid_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date oil_cess_valid_date;
	//	FOR NON - DB Field
	@Transient
	String oil_cess_valid_date_s;
	
	private String port_oil_cess_paid; 		
	@Transient
	String portName4;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "port_oil_cess_paid", insertable = false, updatable = false)
	private PortEBean portEBeanForOilCess;

	@Transient private String pcsPortCd4;		
	
	private String double_banking; 
	private String fenders_num; 
	private String dumb_vsl_barge_tug; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time;
	//	FOR NON - DB Field
	@Transient
	String pcs_client_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;
	//	FOR NON - DB Field
	@Transient
	String msg_trailer_date_s;
	
	private String status_flag; 
	private String calinf_closure; 
	private String zone_id;
	
	private String created_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String common_ref_number;			// new field added on 23.11.2012
	
	
	private String vessel_no;
	
	//Fields added for XML file parsing.
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	
	@Transient private String vcn;
	
	
	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	/****************Date Field - String TypeCast**************************/
	
	public String getExpected_arrival_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.expected_arrival_date);		
	}

	public void setExpected_arrival_date_s(String expected_arrival_date_s) {
		this.expected_arrival_date=ModelUtil.stringToDateTime(expected_arrival_date_s);	
		this.expected_arrival_date_s = expected_arrival_date_s;
	}
	
	public String getExpected_departure_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.expected_departure_date);		
	}

	public void setExpected_departure_date_s(String expected_departure_date_s) {
		this.expected_departure_date=ModelUtil.stringToDateTime(expected_departure_date_s);	
		this.expected_departure_date_s = expected_departure_date_s;
	}
	
//	public String getExpected_arrival_date_s() {
//		return ModelUtil.dateYYYYToString(this.expected_arrival_date);		
//	}
//
//	public void setExpected_arrival_date_s(String expected_arrival_date_s) {
//		this.expected_arrival_date=ModelUtil.stringToDateYYYY(expected_arrival_date_s);		
//	}
	
//	public String getExpected_departure_date_s() {
//		return ModelUtil.dateYYYYToString(this.expected_departure_date);		
//	}
//
//	public void setExpected_departure_date_s(String expected_departure_date_s) {
//		this.expected_departure_date=ModelUtil.stringToDateYYYY(expected_departure_date_s);		
//	}
	
	public String getOil_cess_paid_date_s() {
		return ModelUtil.dateYYYYToString(this.oil_cess_paid_date);		
	}

	public void setOil_cess_paid_date_s(String oil_cess_paid_date_s) {
		this.oil_cess_paid_date=ModelUtil.stringToDateYYYY(oil_cess_paid_date_s);		
	}
	
	public String getOil_cess_valid_date_s() {
		return ModelUtil.dateYYYYToString(this.oil_cess_valid_date);		
	}

	public void setOil_cess_valid_date_s(String oil_cess_valid_date_s) {
		this.oil_cess_valid_date=ModelUtil.stringToDateYYYY(oil_cess_valid_date_s);		
	}
	
	
	/* *****************************************
	 * Drop Down List Start
	 * *****************************************/
	@Transient
	private String statusDesc;
	
	public String getStatusDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("D"))
				return "Draft";	
			else 
				if(this.status_flag.equals("S"))
					return "Submit";
				else
					return "...";
		}
		return statusDesc;
	}

	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}
	
	@Transient
	private String voyageTypeDesc;
	
	public String getVoyageTypeDesc() {
		if(this.voyage_type != null)
		{
			if(this.voyage_type.equals("L"))
				return "Liner";
			else 
				if(this.voyage_type.equals("C"))
					return "Charter";
				else 
					if(this.voyage_type.equals("T"))
						return "Tramp";
				else
					return "...";
		}
		return voyageTypeDesc;
	}

	public void setVoyageTypeDesc(String voyageTypeDesc) {
		this.voyageTypeDesc = voyageTypeDesc;
	}
	
	// Drop-down field added on 08.10.2012 by Prosenjit,as instructed by Suvashis da.
	
	public String getShipOpTypeDesc() {
		if(this.ship_operation_type != null)
		{
			if(this.ship_operation_type.equals("L"))
				return "Loading";
			else 
				if(this.ship_operation_type.equals("U"))
					return "Unloading";
				else
					return "...";
		}
		return shipOpTypeDesc;
	}

	public void setShipOpTypeDesc(String shipOpTypeDesc) {
		this.shipOpTypeDesc = shipOpTypeDesc;
	}
	
	
	@Transient
	private String voyageStatusDesc;
	
	public String getVoyageStatusDesc() {
		if(this.status_foreign_coastal != null)
		{
			if(this.status_foreign_coastal.equals("F"))
				return "Foreign";
			else 
				if(this.status_foreign_coastal.equals("C"))
					return "Coastal";
				else
					return "...";
		}
		return voyageStatusDesc;
	}

	public void setVoyageStatusDesc(String voyageStatusDesc) {
		this.voyageStatusDesc = voyageStatusDesc;
	}
	
	@Transient
	private String ballastDesc;
	
	public String getBallastDesc() {
		if(this.ballast_cargo_bc != null)
		{
			if(this.ballast_cargo_bc.equals("B"))
				return "Ballast";
			else 
				if(this.ballast_cargo_bc.equals("C"))
					return "Cargo";
				else
					return "...";
		}
		return ballastDesc;
	}

	public void setBallastDesc(String ballastDesc) {
		this.ballastDesc = ballastDesc;
	}
	
	@Transient
	private String tradeChangeDesc;
	
	public String getTradeChangeDesc() {
		if(this.trade_change != null)
		{
			if(this.trade_change.equals("Y"))
				return "Yes";
			else 
				if(this.trade_change.equals("N"))
					return "No";
				else
					return "...";
		}
		return tradeChangeDesc;
	}

	public void setTradeChangeDesc(String tradeChangeDesc) {
		this.tradeChangeDesc = tradeChangeDesc;
	}
	
	@Transient
	private String oilCessPaidDesc;
	
	public String getInwardOutwardDesc() {
		if(this.oil_cess_paid != null)
		{
			if(this.oil_cess_paid.equals("N"))
				return "No";
			else 
				if(this.oil_cess_paid.equals("Y"))
					return "Yes";
				else
					return "...";
		}
		return oilCessPaidDesc;
	}

	public void setInwardOutwardDesc(String oilCessPaidDesc) {
		this.oilCessPaidDesc= oilCessPaidDesc;
	}
	
	@Transient
	private String doubleBankingDesc;
	
	public String getDoubleBankingDesc() {
		if(this.double_banking != null)
		{
			if(this.double_banking.equals("N"))
				return "No";
			else 
				if(this.double_banking.equals("Y"))
					return "Yes";
				else
					return "...";
		}
		return doubleBankingDesc;
	}

	public void setDoubleBankingDesc(String doubleBankingDesc) {
		this.doubleBankingDesc = doubleBankingDesc;
	}
	
	@Transient
	private String dumbVesselDesc;
	
	public String getDumbVesselDesc() {
		if(this.dumb_vsl_barge_tug != null)
		{
			if(this.dumb_vsl_barge_tug.equals("N"))
				return "No";
			else 
				if(this.dumb_vsl_barge_tug.equals("Y"))
					return "Yes";
				else
					return "...";
		}
		return dumbVesselDesc;
	}

	public void setDumbVesselDesc(String dumbVesselDesc) {
		this.dumbVesselDesc = dumbVesselDesc;
	}
	
	
	/* *****************************************
	 * Detail Part Start
	 * *****************************************/

		@OneToMany(mappedBy="calinfHeaderEBean",cascade=CascadeType.ALL)
		private List<CALINFDetailEBean> calinfDetailEBean;
		
		
		public List<CALINFDetailEBean> getCalinfDetailEBean() {
			return calinfDetailEBean;
		}
		public void setCalinfDetailEBean(List<CALINFDetailEBean> calinfDetailEBean) {
			this.calinfDetailEBean = calinfDetailEBean;
		}
		
	/* *******************************************
	 * Detail Part End
	 * *******************************************/
	
	
	
	////////////// getter-setter of One to One Mapping start for LOV show-edit //////////////
	
		/** Get-set of New transient field added on 18.10.2012 as instructed by Suvashis da. **/ 
		public String getVslTypeName() {
			if (this.calinfViewEBean != null)
			{
				return this.calinfViewEBean.getVsl_type_name();
			}
			return vslTypeName;
		}
		public void setVslTypeName(String vslTypeName) {
			this.vslTypeName = vslTypeName;
		}
		/** End of Get-set of new transient added on 18.10.2012. **/
		
		public String getPcsVslTypeCd() {
			if (this.calinfViewEBean != null)
			{
				return this.calinfViewEBean.getPcs_vsl_type_cd();
			}
			return pcsVslTypeCd;
		}
		public void setPcsVslTypeCd(String pcsVslTypeCd) {
			this.pcsVslTypeCd = pcsVslTypeCd;
		}
		
		public CALINFVessTypeViewEBean getCalinfViewEBean() {
			return calinfViewEBean;
		}
		public void setCalinfViewEBean(CALINFVessTypeViewEBean calinfViewEBean) {
			this.calinfViewEBean = calinfViewEBean;
		}
		
		
		public String getVslName() {
			if (this.calinfViewEBean != null)
			{
				return this.calinfViewEBean.getVessel_name();
			}
			return vslName;
		}
		public void setVslName(String vslName) {
			this.vslName = vslName;
		}
			
		
		
	
	
//	//-----------------------------------------------
//	public String getVslTypeName() {
//		if (this.vesselTypeEBean != null)
//		{
//			return this.vesselTypeEBean.getVsl_type_name();
//		}
//		return vslTypeName;
//	}
//	public void setVslTypeName(String vslTypeName) {
//		this.vslTypeName = vslTypeName;
//	}	
//	public VesselTypeEBean getVesselTypeEBean() {
//		return vesselTypeEBean;
//	}
//
//	public void setVesselTypeEBean(VesselTypeEBean vesselTypeEBean) {
//		this.vesselTypeEBean = vesselTypeEBean;
//	}
//	public String getPcsVslTypeCd() {
//		if (this.vesselTypeEBean != null)
//		{
//			return this.vesselTypeEBean.getPcs_vsl_type_cd();
//		}
//		return pcsVslTypeCd;
//	}
//	public void setPcsVslTypeCd(String pcsVslTypeCd) {
//		this.pcsVslTypeCd = pcsVslTypeCd;
//	}	
	//-----------------------------------------------	
	public String getPortName() {
		if (this.portEBean != null)
		{
			return this.portEBean.getPort_nm();
		}
		return portName;
	}
	public void setPortName(String portName) {
		this.portName = portName;
	}
	
	public PortEBean getPortEBean() {
		return portEBean;
	}
	public void setPortEBean(PortEBean portEBean) {
		this.portEBean = portEBean;
	}
	public String getPcsPortCd() {
		if (this.portEBean != null)
		{
			return this.portEBean.getPcs_port_cd();
		}
		return pcsPortCd;
	}
	public void setPcsPortCd(String pcsPortCd) {
		this.pcsPortCd = pcsPortCd;
	}

	//-----------------------------------------------
	public String getPortName2() {
		if (this.portEBeanForDeparture != null)
		{
			return this.portEBeanForDeparture.getPort_nm();
		}
		return portName2;
	}
	public void setPortName2(String portName2) {
		this.portName2 = portName2;
	}	
	public PortEBean getPortEBeanForDeparture() {
		return portEBeanForDeparture;
	}

	public void setPortEBeanForDeparture(PortEBean portEBeanForDeparture) {
		this.portEBeanForDeparture = portEBeanForDeparture;
	}
	public String getPcsPortCd2() {
		if (this.portEBeanForDeparture != null)
		{
			return this.portEBeanForDeparture.getPcs_port_cd();
		}
		return pcsPortCd2;
	}
	public void setPcsPortCd2(String pcsPortCd2) {
		this.pcsPortCd2 = pcsPortCd2;
	}

	//-----------------------------------------------
	public String getPortName3() {
		if (this.portEBeanForLastPort != null)
		{
			return this.portEBeanForLastPort.getPort_nm();
		}
		return portName3;
	}
	public void setPortName3(String portName3) {
		this.portName3 = portName3;
	}
	
	public PortEBean getPortEBeanForLastPort() {
		return portEBeanForLastPort;
	}

	public void setPortEBeanForLastPort(PortEBean portEBeanForLastPort) {
		this.portEBeanForLastPort = portEBeanForLastPort;
	}
	public String getPcsPortCd3() {
		if (this.portEBeanForLastPort != null)
		{
			return this.portEBeanForLastPort.getPcs_port_cd();
		}
		return pcsPortCd3;
	}
	public void setPcsPortCd3(String pcsPortCd3) {
		this.pcsPortCd3 = pcsPortCd3;
	}

	//-----------------------------------------------
	public String getPortName4() {
		if (this.portEBeanForOilCess != null)
		{
			return this.portEBeanForOilCess.getPort_nm();
		}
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
		if (this.portEBeanForLastPort != null)
		{
			return this.portEBeanForLastPort.getPcs_port_cd();
		}
		return pcsPortCd4;
	}
	public void setPcsPortCd4(String pcsPortCd4) {
		this.pcsPortCd4 = pcsPortCd4;
	}

	//-----------------------------------------------

	public String getAgentName() {
		if (this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}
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
	public String getPcsPartyCd() {
		if (this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getPcs_party_cd();
		}
		return pcsPartyCd;
	}
	public void setPcsPartyCd(String pcsPartyCd) {
		this.pcsPartyCd = pcsPartyCd;
	}
	//-----------------------------------------------
	public String getAgentName2() {
		if (this.agentRegistrationEBeanForMloCode != null)
		{
			return this.agentRegistrationEBeanForMloCode.getAgent_nm();
		}
		return agentName2;
	}
	public void setAgentName2(String agentName2) {
		this.agentName2 = agentName2;
	}
	
	public AgentRegistrationEBean getAgentRegistrationEBeanForMloCode() {
		return agentRegistrationEBeanForMloCode;
	}

	public void setAgentRegistrationEBeanForMloCode(
			AgentRegistrationEBean agentRegistrationEBeanForMloCode) {
		this.agentRegistrationEBeanForMloCode = agentRegistrationEBeanForMloCode;
	}

	//-----------------------------------------------
	public String getBerthingPriority() {
		if (this.tabdetPCSEBean2 != null)
		{
			return this.tabdetPCSEBean2.getField_code();
		}
		return berthingPriority;
	}
	public void setBerthingPriority(String berthingPriority) {
		this.berthingPriority = berthingPriority;
	}
	
	public TabDetPCSEBean getTabdetPCSEBean2() {
		return tabdetPCSEBean2;
	}

	public void setTabdetPCSEBean2(TabDetPCSEBean tabdetPCSEBean2) {
		this.tabdetPCSEBean2 = tabdetPCSEBean2;
	}

	//-----------------------------------------------
	public String getDescript() {
		if (this.tabdetPCSEBean != null)
		{
			return this.tabdetPCSEBean.getDescript();
		}
		return descript;
	}
	public void setDescript(String descript) {
		this.descript = descript;
	}

	public TabDetPCSEBean getTabdetPCSEBean() {
		return tabdetPCSEBean;
	}
	public void setTabdetPCSEBean(TabDetPCSEBean tabdetPCSEBean) {
		this.tabdetPCSEBean = tabdetPCSEBean;
	}
	
	//////////////// One to One Mapping end for LOV show-edit ////////////////
	
	
	
	//Getter and Setter Methods
	public String getCalinf_document_number() {
		return calinf_document_number;
	}

	public void setCalinf_document_number(String calinf_document_number) {
		this.calinf_document_number = calinf_document_number;
	}

	public String getCalinf_amendment_number() {
		return calinf_amendment_number;
	}

	public void setCalinf_amendment_number(String calinf_amendment_number) {
		this.calinf_amendment_number = calinf_amendment_number;
	}

	public String getRecord_type() {
		return record_type;
	}

	public void setRecord_type(String record_type) {
		this.record_type = record_type;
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
	
	public String getPort_code() {
		return port_code;
	}

	public void setPort_code(String port_code) {
		this.port_code = port_code;
	}

	public Date getExpected_arrival_date() {
		return expected_arrival_date;
	}

	public void setExpected_arrival_date(Date expected_arrival_date) {
		this.expected_arrival_date = expected_arrival_date;
	}

//	public String getExpected_arrival_date_s() {
//		return expected_arrival_date_s;
//	}
//
//	public void setExpected_arrival_date_s(String expected_arrival_date_s) {
//		this.expected_arrival_date_s = expected_arrival_date_s;
//	}

	

//	public String getExpected_departure_date_s() {
//		return expected_departure_date_s;
//	}
//
//	public void setExpected_departure_date_s(String expected_departure_date_s) {
//		this.expected_departure_date_s = expected_departure_date_s;
//	}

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

	public String getCargo_desc() {
		return cargo_desc;
	}

	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}

	public String getCargo_tonnage() {
		return cargo_tonnage;
	}

	public void setCargo_tonnage(String cargo_tonnage) {
		this.cargo_tonnage = cargo_tonnage;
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

	public Date getOil_cess_paid_date() {
		return oil_cess_paid_date;
	}

	public void setOil_cess_paid_date(Date oil_cess_paid_date) {
		this.oil_cess_paid_date = oil_cess_paid_date;
	}

//	public String getOil_cess_paid_date_s() {
//		return oil_cess_paid_date_s;
//	}
//
//	public void setOil_cess_paid_date_s(String oil_cess_paid_date_s) {
//		this.oil_cess_paid_date_s = oil_cess_paid_date_s;
//	}

	public Date getOil_cess_valid_date() {
		return oil_cess_valid_date;
	}

	public void setOil_cess_valid_date(Date oil_cess_valid_date) {
		this.oil_cess_valid_date = oil_cess_valid_date;
	}

//	public String getOil_cess_valid_date_s() {
//		return oil_cess_valid_date_s;
//	}
//
//	public void setOil_cess_valid_date_s(String oil_cess_valid_date_s) {
//		this.oil_cess_valid_date_s = oil_cess_valid_date_s;
//	}
	public Date getExpected_departure_date() {
		return expected_departure_date;
	}

	public void setExpected_departure_date(Date expected_departure_date) {
		this.expected_departure_date = expected_departure_date;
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

	public Date getPcs_client_time() {
		return pcs_client_time;
	}

	public void setPcs_client_time(Date pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}

	public String getPcs_client_time_s() {
		return pcs_client_time_s;
	}

	public void setPcs_client_time_s(String pcs_client_time_s) {
		this.pcs_client_time_s = pcs_client_time_s;
	}

	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}

	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}

	public String getMsg_trailer_date_s() {
		return msg_trailer_date_s;
	}

	public void setMsg_trailer_date_s(String msg_trailer_date_s) {
		this.msg_trailer_date_s = msg_trailer_date_s;
	}

	public String getCalinf_closure() {
		return calinf_closure;
	}

	public void setCalinf_closure(String calinf_closure) {
		this.calinf_closure = calinf_closure;
	}
			
	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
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

	/*public VesselTypeEBean getVesselTypeEBean() {
		return vesselTypeEBean;
	}

	public void setVesselTypeEBean(VesselTypeEBean vesselTypeEBean) {
		this.vesselTypeEBean = vesselTypeEBean;
	}*/

	
	/*public AgentRegistrationEBean getAgentRegistrationEBeanForMloCode() {
		return agentRegistrationEBeanForMloCode;
	}

	public void setAgentRegistrationEBeanForMloCode(
			AgentRegistrationEBean agentRegistrationEBeanForMloCode) {
		this.agentRegistrationEBeanForMloCode = agentRegistrationEBeanForMloCode;
	}*/

	public String getTerminal_dock_code() {
		return terminal_dock_code;
	}

	public void setTerminal_dock_code(String terminal_dock_code) {
		this.terminal_dock_code = terminal_dock_code;
	}

	/*public PortEBean getPortEBean() {
		return portEBean;
	}

	public void setPortEBean(PortEBean portEBean) {
		this.portEBean = portEBean;
	}

	public PortEBean getPortEBeanForDeparture() {
		return portEBeanForDeparture;
	}

	public void setPortEBeanForDeparture(PortEBean portEBeanForDeparture) {
		this.portEBeanForDeparture = portEBeanForDeparture;
	}

	public PortEBean getPortEBeanForLastPort() {
		return portEBeanForLastPort;
	}

	public void setPortEBeanForLastPort(PortEBean portEBeanForLastPort) {
		this.portEBeanForLastPort = portEBeanForLastPort;
	}

	public TabDetPCSEBean getTabdetPCSEBean() {
		return tabdetPCSEBean;
	}

	public void setTabdetPCSEBean(TabDetPCSEBean tabdetPCSEBean) {
		this.tabdetPCSEBean = tabdetPCSEBean;
	}

	public TabDetPCSEBean getTabdetPCSEBean2() {
		return tabdetPCSEBean2;
	}

	public void setTabdetPCSEBean2(TabDetPCSEBean tabdetPCSEBean2) {
		this.tabdetPCSEBean2 = tabdetPCSEBean2;
	}

	public PortEBean getPortEBeanForOilCess() {
		return portEBeanForOilCess;
	}

	public void setPortEBeanForOilCess(PortEBean portEBeanForOilCess) {
		this.portEBeanForOilCess = portEBeanForOilCess;
	}*/

	public String getOilCessPaidDesc() {
		return oilCessPaidDesc;
	}

	public void setOilCessPaidDesc(String oilCessPaidDesc) {
		this.oilCessPaidDesc = oilCessPaidDesc;
	}

	//Getter-setter for xml parsing
	public String getXmlPath_msg() {
		return xmlPath_msg;
	}

	public void setXmlPath_msg(String xmlPath_msg) {
		this.xmlPath_msg = xmlPath_msg;
	}

	public File getXmlPath() {
		return xmlPath;
	}

	public void setXmlPath(File xmlPath) {
		this.xmlPath = xmlPath;
	}

	public String getXmlPathContentType() {
		return xmlPathContentType;
	}

	public void setXmlPathContentType(String xmlPathContentType) {
		this.xmlPathContentType = xmlPathContentType;
	}

	public String getXmlPathFileName() {
		return xmlPathFileName;
	}

	public void setXmlPathFileName(String xmlPathFileName) {
		this.xmlPathFileName = xmlPathFileName;
	}

	public String getXmlPath_file() {
		return xmlPath_file;
	}

	public void setXmlPath_file(String xmlPath_file) {
		this.xmlPath_file = xmlPath_file;
	}

	public String getCommon_ref_number() {
		return common_ref_number;
	}

	public void setCommon_ref_number(String common_ref_number) {
		this.common_ref_number = common_ref_number;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	

}
