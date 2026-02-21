
/*********************************************************************
*
* File Name:				PortEBean.java
* Date of Creation:		    24-APR-2012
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
package model.vessel.master.port;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.vesselProfile.VesselProfileEBean;
import model.cargoOperation.transaction.manualEntryReqcac.ManEntryReqcacEBean;
import model.cargoOperation.transaction.wharfageChargesCargo.WharfageChargesCargoEBean;
import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationContainerDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationConventionalDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationDODEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrderDetailEBean;
import model.portOperation.application.bermanApplication.AccidentDetailsDtlEBean;
import model.portOperation.application.bermanApplication.BermanApplicationHdrEBean;
import model.portOperation.application.bermanApplication.CargoSummeryDetailsDtlEBean;
import model.portOperation.application.bermanApplication.ContainerSummeryDetailsDtlEBean;
import model.portOperation.application.bermanApplication.VesselRouteDetailsDtlEBean;
import model.portOperation.application.dailyTransactionSummary.DailyTransactionSummaryHdrEBean;
import model.portOperation.application.shippingBill.ShippingBillHdrEBean;
import model.portOperation.application.transshipmentPermitApplication.TransshipmentPermitApplicationEBean;
import model.portOperation.transaction.calinf.CALINFHeaderEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.portOperation.transaction.igmManifestation.IGMManifestationHeaderEBean;
import model.util.IAuditEBean;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.country.CountryEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.transaction.vesselEntryCertificate.VesselEntryCertificateEBean;

@Entity
@Table(name = "VS_M_PORT")
public class PortEBean implements Serializable,IAuditEBean{
    private static final long serialVersionUID = 1L;
    @Id
    private String port_cd;
    private String country_cd;
    private String man_port_cd;
    private String port_nm;
    private String flag_one;
    private String flag_two;
    private String flag_three;
    private String del_flag;
    private String un_lo_code;
    private BigInteger cmb_srl_no;
    private String pcs_port_cd;
    private String port_side;
    
    /* Added By Sumoy */
    
    private String ipa_port_cd;
    
    /* Added By Sumoy */
    
    String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	@JoinColumn(name = "country_cd", referencedColumnName = "country_cd",insertable=false, updatable=false)
    @ManyToOne
    private CountryEBean countryEBean;
	
	@Transient
	private String country_name;
	
	/* Achintya Start - Mapped with ShippingBillHdrEBean */
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "port_cd")
	@Transient private ShippingBillHdrEBean shippingBillHdrEBeanForPortOfDestination;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "port_cd")
	@Transient private ShippingBillHdrEBean shippingBillHdrEBeanForPortOfOrigin;
	
	/* Achintya End - Mapped with ShippingBillHdrEBean */
	
	//Amritava Start
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "port_cd")
	@Transient private DailyTransactionSummaryHdrEBean dailyTransSummaryHdrEBean;
	
	
	//Amritava End
	
	// Ayan Start
	
				@OneToOne(cascade = CascadeType.ALL)
				@JoinColumn(name = "port_cd")
				@Transient private ImportExportApplicationHeaderEBean importExportLoading;
				
				@OneToOne(cascade = CascadeType.ALL)
				@JoinColumn(name = "port_cd")
				@Transient private ImportExportApplicationHeaderEBean importExportDischarge;
				
				@OneToOne(cascade = CascadeType.ALL)
				@JoinColumn(name = "port_cd")
				@Transient private ImportExportApplicationConventionalDetailEBean conv;
				
				@OneToOne(cascade = CascadeType.ALL)
				@JoinColumn(name = "port_cd")
				@Transient private ImportExportApplicationContainerDetailEBean cont;
				
				@OneToOne(cascade = CascadeType.ALL)
				@JoinColumn(name = "port_cd")
				@Transient private ImportExportApplicationDODEBean importExportDischargeContDOD;
				
				@OneToOne(cascade = CascadeType.ALL)
				@JoinColumn(name = "port_cd")
				@Transient private ImportExportApplicationDODEBean importExportLoadingContDOD;
				
				@OneToOne(cascade = CascadeType.ALL)
				@JoinColumn(name = "port_cd")
				@Transient private VesselProfileEBean portOfReg;
				
				@OneToOne(cascade = CascadeType.ALL)
				@JoinColumn(name = "port_cd")
				@Transient private VesselProfileEBean portOfApp;
				
				@OneToOne(cascade = CascadeType.ALL)
				@JoinColumn(name = "port_cd")
				@Transient private WharfageChargesCargoEBean wharf;
	// Ayan End
				
	// Priyanka Starts //
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "port_cd")
	@Transient private VesselEntryCertificateEBean vslEntryCertEBean;

	@Transient private VesselInfoViewEBean vesselInfoViewEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "port_cd")
	@Transient private LocationEBean locEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "port_cd")
	@Transient private ContainerGateInEBean containerGateInForOriginPort;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "port_cd")
	@Transient private ContainerGateInEBean containerGateInForTranshipmentPort;
			
		// Priyanka Ends:mapping for container gate in //
	
	// Priyanka Ends //
	/*  ***************************************************************************
	 *  Rittwika Starts:mapping for Agent Delivery Order Detail:Port of Loading LOV
	 *  ************************************************************************/
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "port_cd")
		@Transient private AgentDeliveryOrderDetailEBean agDeliveryOrderDtlEBean;
		
		public AgentDeliveryOrderDetailEBean getAgDeliveryOrderDtlEBean() {
			return agDeliveryOrderDtlEBean;
		}
		public void setAgDeliveryOrderDtlEBean(
				AgentDeliveryOrderDetailEBean agDeliveryOrderDtlEBean) {
			this.agDeliveryOrderDtlEBean = agDeliveryOrderDtlEBean;
		}
		
	/*  ***************************************************************************
	 *  Rittwika Ends:mapping for Agent Delivery Order Detail:Port of Loading LOV
	 *  ************************************************************************/
	
	/*  ***************************************************************************
	 *  Rittwika Starts:mapping for Agent Delivery Order Detail:Port of Discharge LOV 
	 *  ************************************************************************/
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "port_cd")
		@Transient private AgentDeliveryOrderDetailEBean agDelOrderDtlEBean;
		
		
		public AgentDeliveryOrderDetailEBean getAgDelOrderDtlEBean() {
			return agDelOrderDtlEBean;
		}
		public void setAgDelOrderDtlEBean(
				AgentDeliveryOrderDetailEBean agDelOrderDtlEBean) {
			this.agDelOrderDtlEBean = agDelOrderDtlEBean;
		}
	/*  ***************************************************************************
	 *  Rittwika Ends:mapping for Agent Delivery Order Detail:Port of Discharge LOV 
	 *  ************************************************************************/

		//Added By Nivedita (starts)
		@NotFound(action = NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.LAZY)
		@JoinColumn(name = "port_cd")
		@Transient private IGMHeaderEBean igmForPortArrivalEBean;
				
		@NotFound(action = NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.LAZY)
		@JoinColumn(name = "port_cd")
		@Transient private IGMHeaderEBean igmForlastPortCalledEBean;
				
		@NotFound(action = NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.LAZY)
		@JoinColumn(name = "port_cd")
		@Transient private IGMHeaderEBean igmForPCPLEBean;
				
		@NotFound(action = NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.LAZY)
		@JoinColumn(name = "port_cd")
		@Transient private IGMHeaderEBean igmForPCPLLPCEBean;
		////Added By Nivedita (ends)
		
		//Added By Nivedita (starts)
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "port_cd")
		@Transient private IGMManifestationHeaderEBean igmManifestationForPortArrivalEBean;
						
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "port_cd")
		@Transient private IGMManifestationHeaderEBean igmManifestationForlastPortCalledEBean;
						
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "port_cd")
		@Transient private IGMManifestationHeaderEBean igmManifestationForPCPLEBean;
						
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "port_cd")
		@Transient private IGMManifestationHeaderEBean igmManifestationForPCPLLPCEBean;
		////Added By Nivedita (ends)

	@Transient
	private String delFlagDesc;
	
	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("N"))
				return "Yes";
			else 
				if(this.del_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}
	
	/***********Prosenjit Start One-to-one Mapping for CALINFHeaderEBean LOV show-edit****************/
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "port_cd")
		@Transient private CALINFHeaderEBean calinfHeaderEBeanForPortCode;
		
		public CALINFHeaderEBean getCalinfHeaderEBeanForPortCode() {
			return calinfHeaderEBeanForPortCode;
		}
		public void setCalinfHeaderEBeanForPortCode(
				CALINFHeaderEBean calinfHeaderEBeanForPortCode) {
			this.calinfHeaderEBeanForPortCode = calinfHeaderEBeanForPortCode;
		}
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "port_cd")
		@Transient private CALINFHeaderEBean calinfHeaderEBeanForDeparture;
		
		public CALINFHeaderEBean getCalinfHeaderEBeanForDeparture() {
			return calinfHeaderEBeanForDeparture;
		}
		public void setCalinfHeaderEBeanForDeparture(
				CALINFHeaderEBean calinfHeaderEBeanForDeparture) {
			this.calinfHeaderEBeanForDeparture = calinfHeaderEBeanForDeparture;
		}
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "port_cd")
		@Transient private CALINFHeaderEBean calinfHeaderEBeanForLastPort;
		
		public CALINFHeaderEBean getCalinfHeaderEBeanForLastPort() {
			return calinfHeaderEBeanForLastPort;
		}
		public void setCalinfHeaderEBeanForLastPort(
				CALINFHeaderEBean calinfHeaderEBeanForLastPort) {
			this.calinfHeaderEBeanForLastPort = calinfHeaderEBeanForLastPort;
		}
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "port_cd")
		@Transient private CALINFHeaderEBean calinfHeaderEBeanForOilCess;
		
		public CALINFHeaderEBean getCalinfHeaderEBeanForOilCess() {
			return calinfHeaderEBeanForOilCess;
		}
		public void setCalinfHeaderEBeanForOilCess(
				CALINFHeaderEBean calinfHeaderEBeanForOilCess) {
			this.calinfHeaderEBeanForOilCess = calinfHeaderEBeanForOilCess;
		}
	/***********Prosenjit End One-to-one Mapping for CALINFHeaderEBean LOV show-edit****************/
	/** Prosenjit one-to-one mapping start for ManEntryReqcacEBean **/
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "port_cd")
	@Transient private ManEntryReqcacEBean portForManReqcac;
	
	/** Prosenjit one-to-one mapping end for ManEntryReqcacEBean **/
		
	
	
	
	
	public String getPort_cd() {
		return port_cd;
	}
	public void setPort_cd(String port_cd) {
		this.port_cd = port_cd;
	}
	public String getCountry_cd() {
		return country_cd;
	}
	public void setCountry_cd(String country_cd) {
		this.country_cd = country_cd;
	}
	public String getMan_port_cd() {
		return man_port_cd;
	}
	public void setMan_port_cd(String man_port_cd) {
		this.man_port_cd = man_port_cd;
	}
	public String getPort_nm() {
		return port_nm;
	}
	public void setPort_nm(String port_nm) {
		this.port_nm = port_nm;
	}
	public String getFlag_one() {
		return flag_one;
	}
	public void setFlag_one(String flag_one) {
		this.flag_one = flag_one;
	}
	public String getFlag_two() {
		return flag_two;
	}
	public void setFlag_two(String flag_two) {
		this.flag_two = flag_two;
	}
	public String getFlag_three() {
		return flag_three;
	}
	public void setFlag_three(String flag_three) {
		this.flag_three = flag_three;
	}
	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}
	public String getUn_lo_code() {
		return un_lo_code;
	}
	public void setUn_lo_code(String un_lo_code) {
		this.un_lo_code = un_lo_code;
	}
	public BigInteger getCmb_srl_no() {
		return cmb_srl_no;
	}
	public void setCmb_srl_no(BigInteger cmb_srl_no) {
		this.cmb_srl_no = cmb_srl_no;
	}
	
	
	public String getPort_side() {
		return port_side;
	}
	public void setPort_side(String port_side) {
		this.port_side = port_side;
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
	public String getCountry_name() {
		
		if(this.countryEBean!=null)
			return countryEBean.getCountry_name();
			else
		
		return country_name;
	}
	public void setCountry_name(String country_name) {
		this.country_name = country_name;
	}


	public CountryEBean getCountryEBean() {
		return countryEBean;
	}


	public void setCountryEBean(CountryEBean countryEBean) {
		this.countryEBean = countryEBean;
	}


	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}


	public ImportExportApplicationHeaderEBean getImportExportLoading() {
		return importExportLoading;
	}


	public void setImportExportLoading(
			ImportExportApplicationHeaderEBean importExportLoading) {
		this.importExportLoading = importExportLoading;
	}


	public ImportExportApplicationHeaderEBean getImportExportDischarge() {
		return importExportDischarge;
	}


	public void setImportExportDischarge(
			ImportExportApplicationHeaderEBean importExportDischarge) {
		this.importExportDischarge = importExportDischarge;
	}


//	public ImportExportApplicationContainerDetailEBean getImportExportLoadingContainer() {
//		return importExportLoadingContainer;
//	}
//
//
//	public void setImportExportLoadingContainer(
//			ImportExportApplicationContainerDetailEBean importExportLoadingContainer) {
//		this.importExportLoadingContainer = importExportLoadingContainer;
//	}
//
//
//	public ImportExportApplicationContainerDetailEBean getImportExportDischargeContainer() {
//		return importExportDischargeContainer;
//	}
//
//
//	public void setImportExportDischargeContainer(
//			ImportExportApplicationContainerDetailEBean importExportDischargeContainer) {
//		this.importExportDischargeContainer = importExportDischargeContainer;
//	}


	public ImportExportApplicationDODEBean getImportExportDischargeContDOD() {
		return importExportDischargeContDOD;
	}


	public void setImportExportDischargeContDOD(
			ImportExportApplicationDODEBean importExportDischargeContDOD) {
		this.importExportDischargeContDOD = importExportDischargeContDOD;
	}


	public ImportExportApplicationDODEBean getImportExportLoadingContDOD() {
		return importExportLoadingContDOD;
	}


	public void setImportExportLoadingContDOD(
			ImportExportApplicationDODEBean importExportLoadingContDOD) {
		this.importExportLoadingContDOD = importExportLoadingContDOD;
	}


	public VesselProfileEBean getPortOfReg() {
		return portOfReg;
	}


	public void setPortOfReg(VesselProfileEBean portOfReg) {
		this.portOfReg = portOfReg;
	}


	public VesselProfileEBean getPortOfApp() {
		return portOfApp;
	}


	public void setPortOfApp(VesselProfileEBean portOfApp) {
		this.portOfApp = portOfApp;
	}


	public String getPcs_port_cd() {
		return pcs_port_cd;
	}


	public void setPcs_port_cd(String pcs_port_cd) {
		this.pcs_port_cd = pcs_port_cd;
	}



	public VesselEntryCertificateEBean getVslEntryCertEBean() {
		return vslEntryCertEBean;
	}


	public void setVslEntryCertEBean(VesselEntryCertificateEBean vslEntryCertEBean) {
		this.vslEntryCertEBean = vslEntryCertEBean;
	}
	//Sunando start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "port_cd")
	@Transient private TransshipmentPermitApplicationEBean transpermitapp;
	
	public TransshipmentPermitApplicationEBean getTranspermitapp() {
		return transpermitapp;
	}
	public void setTranspermitapp(TransshipmentPermitApplicationEBean transpermitapp) {
		this.transpermitapp = transpermitapp;
	}
	
	//Sunando End
	
	//Ranjan Start

		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "port_cd")
		@Transient private BermanApplicationHdrEBean bermanApplicationNextPortOfCall;
		
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "port_cd")
		@Transient private AccidentDetailsDtlEBean accidentDetailsDtlInspect;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "port_cd")
		@Transient private VesselRouteDetailsDtlEBean VesselRouteDetailsDtlPortCode;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "port_cd")
		@Transient private CargoSummeryDetailsDtlEBean cargoSummeryDetailsDtl;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "port_cd")
		@Transient private ContainerSummeryDetailsDtlEBean containerSummeryDetailsDtl;
		
		public BermanApplicationHdrEBean getBermanApplicationNextPortOfCall() {
			return bermanApplicationNextPortOfCall;
		}
		public void setBermanApplicationNextPortOfCall(
				BermanApplicationHdrEBean bermanApplicationNextPortOfCall) {
			this.bermanApplicationNextPortOfCall = bermanApplicationNextPortOfCall;
		}
		public AccidentDetailsDtlEBean getAccidentDetailsDtlInspect() {
			return accidentDetailsDtlInspect;
		}
		public void setAccidentDetailsDtlInspect(
				AccidentDetailsDtlEBean accidentDetailsDtlInspect) {
			this.accidentDetailsDtlInspect = accidentDetailsDtlInspect;
		}
		public VesselRouteDetailsDtlEBean getVesselRouteDetailsDtlPortCode() {
			return VesselRouteDetailsDtlPortCode;
		}
		public void setVesselRouteDetailsDtlPortCode(
				VesselRouteDetailsDtlEBean vesselRouteDetailsDtlPortCode) {
			VesselRouteDetailsDtlPortCode = vesselRouteDetailsDtlPortCode;
		}
		
		public CargoSummeryDetailsDtlEBean getCargoSummeryDetailsDtl() {
			return cargoSummeryDetailsDtl;
		}
		public void setCargoSummeryDetailsDtl(
				CargoSummeryDetailsDtlEBean cargoSummeryDetailsDtl) {
			this.cargoSummeryDetailsDtl = cargoSummeryDetailsDtl;
		}
		public ContainerSummeryDetailsDtlEBean getContainerSummeryDetailsDtl() {
			return containerSummeryDetailsDtl;
		}
		public void setContainerSummeryDetailsDtl(
				ContainerSummeryDetailsDtlEBean containerSummeryDetailsDtl) {
			this.containerSummeryDetailsDtl = containerSummeryDetailsDtl;
		}
		
		//Ranjan End

	//Amritava Starts: For Mapping
	public DailyTransactionSummaryHdrEBean getDailyTransSummaryHdrEBean() {
		return dailyTransSummaryHdrEBean;
	}

	public void setDailyTransSummaryHdrEBean(
			DailyTransactionSummaryHdrEBean dailyTransSummaryHdrEBean) {
		this.dailyTransSummaryHdrEBean = dailyTransSummaryHdrEBean;
	}
	//Amritava Ends: For Mapping

	public IGMHeaderEBean getIgmForPortArrivalEBean() {
		return igmForPortArrivalEBean;
	}
	public void setIgmForPortArrivalEBean(IGMHeaderEBean igmForPortArrivalEBean) {
		this.igmForPortArrivalEBean = igmForPortArrivalEBean;
	}
	public IGMHeaderEBean getIgmForlastPortCalledEBean() {
		return igmForlastPortCalledEBean;
	}
	public void setIgmForlastPortCalledEBean(
			IGMHeaderEBean igmForlastPortCalledEBean) {
		this.igmForlastPortCalledEBean = igmForlastPortCalledEBean;
	}
	public IGMHeaderEBean getIgmForPCPLEBean() {
		return igmForPCPLEBean;
	}
	public void setIgmForPCPLEBean(IGMHeaderEBean igmForPCPLEBean) {
		this.igmForPCPLEBean = igmForPCPLEBean;
	}
	public IGMHeaderEBean getIgmForPCPLLPCEBean() {
		return igmForPCPLLPCEBean;
	}
	public void setIgmForPCPLLPCEBean(IGMHeaderEBean igmForPCPLLPCEBean) {
		this.igmForPCPLLPCEBean = igmForPCPLLPCEBean;
	}
	public IGMManifestationHeaderEBean getIgmManifestationForPortArrivalEBean() {
		return igmManifestationForPortArrivalEBean;
	}
	public void setIgmManifestationForPortArrivalEBean(
			IGMManifestationHeaderEBean igmManifestationForPortArrivalEBean) {
		this.igmManifestationForPortArrivalEBean = igmManifestationForPortArrivalEBean;
	}
	public IGMManifestationHeaderEBean getIgmManifestationForlastPortCalledEBean() {
		return igmManifestationForlastPortCalledEBean;
	}
	public void setIgmManifestationForlastPortCalledEBean(
			IGMManifestationHeaderEBean igmManifestationForlastPortCalledEBean) {
		this.igmManifestationForlastPortCalledEBean = igmManifestationForlastPortCalledEBean;
	}
	public IGMManifestationHeaderEBean getIgmManifestationForPCPLEBean() {
		return igmManifestationForPCPLEBean;
	}
	public void setIgmManifestationForPCPLEBean(
			IGMManifestationHeaderEBean igmManifestationForPCPLEBean) {
		this.igmManifestationForPCPLEBean = igmManifestationForPCPLEBean;
	}
	public IGMManifestationHeaderEBean getIgmManifestationForPCPLLPCEBean() {
		return igmManifestationForPCPLLPCEBean;
	}
	public void setIgmManifestationForPCPLLPCEBean(
			IGMManifestationHeaderEBean igmManifestationForPCPLLPCEBean) {
		this.igmManifestationForPCPLLPCEBean = igmManifestationForPCPLLPCEBean;
	}
	public LocationEBean getLocEBean() {
		return locEBean;
	}
	public void setLocEBean(LocationEBean locEBean) {
		this.locEBean = locEBean;
	}
public VesselInfoViewEBean getVesselInfoViewEBean() {
		return vesselInfoViewEBean;
	}
	public void setVesselInfoViewEBean(VesselInfoViewEBean vesselInfoViewEBean) {
		this.vesselInfoViewEBean = vesselInfoViewEBean;
	}
	public ShippingBillHdrEBean getShippingBillHdrEBeanForPortOfDestination() {
		return shippingBillHdrEBeanForPortOfDestination;
	}
	public void setShippingBillHdrEBeanForPortOfDestination(
			ShippingBillHdrEBean shippingBillHdrEBeanForPortOfDestination) {
		this.shippingBillHdrEBeanForPortOfDestination = shippingBillHdrEBeanForPortOfDestination;
	}
	public ShippingBillHdrEBean getShippingBillHdrEBeanForPortOfOrigin() {
		return shippingBillHdrEBeanForPortOfOrigin;
	}
	public void setShippingBillHdrEBeanForPortOfOrigin(
			ShippingBillHdrEBean shippingBillHdrEBeanForPortOfOrigin) {
		this.shippingBillHdrEBeanForPortOfOrigin = shippingBillHdrEBeanForPortOfOrigin;
	}
	public ImportExportApplicationConventionalDetailEBean getConv() {
		return conv;
	}
	public void setConv(ImportExportApplicationConventionalDetailEBean conv) {
		this.conv = conv;
	}
	public ImportExportApplicationContainerDetailEBean getCont() {
		return cont;
	}
	public void setCont(ImportExportApplicationContainerDetailEBean cont) {
		this.cont = cont;
	}
	public ContainerGateInEBean getContainerGateInForOriginPort() {
		return containerGateInForOriginPort;
	}
	public void setContainerGateInForOriginPort(
			ContainerGateInEBean containerGateInForOriginPort) {
		this.containerGateInForOriginPort = containerGateInForOriginPort;
	}
	public ContainerGateInEBean getContainerGateInForTranshipmentPort() {
		return containerGateInForTranshipmentPort;
	}
	public void setContainerGateInForTranshipmentPort(
			ContainerGateInEBean containerGateInForTranshipmentPort) {
		this.containerGateInForTranshipmentPort = containerGateInForTranshipmentPort;
	}
	public WharfageChargesCargoEBean getWharf() {
		return wharf;
	}
	public void setWharf(WharfageChargesCargoEBean wharf) {
		this.wharf = wharf;
	}
	public ManEntryReqcacEBean getPortForManReqcac() {
		return portForManReqcac;
	}
	public void setPortForManReqcac(ManEntryReqcacEBean portForManReqcac) {
		this.portForManReqcac = portForManReqcac;
	}
	
	/* Added By Sumoy */
	
	public String getIpa_port_cd() {
		return ipa_port_cd;
	}
	public void setIpa_port_cd(String ipa_port_cd) {
		this.ipa_port_cd = ipa_port_cd;
	}
	
	/* Added By Sumoy */
	

	

}
