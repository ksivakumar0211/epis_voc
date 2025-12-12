
package model.portOperation.application.vesselAssesmentOfCharge;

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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.uom.UOMEBean;


@Entity
@IdClass(VesselAssesmentOfChargeDtlPK.class)
@Table(name="PO_TD_REQVAC_VESSEL_PCS")
public class VesselAssesmentOfChargeDtlEBean implements IAuditEBean, Serializable 
{
	private static final long serialVersionUID = 1L;
	
	@Id private String reqvac_vessel_number; 
	@Id private String reqvac_document_number; 
	@Id private String reqvac_amendment_number;
		
	private String record_type; 
	private String record_number; 
	private String service_type; 
	@Transient private String serviceTypeDesc;
	
//	@Transient private String servType;					// added on 9.10.2012.
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "servType", insertable = false, updatable = false)
//	private ServiceEBean serviceEBean;
	
	private String sub_service_type; 
	
//	@Transient private String servc;		
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "sub_service_type", insertable = false, updatable = false)
//	private ServiceEBean servEBean;
	
	private String quantity_1; 	
	private String uom_uqc_1; 
	
	@Transient private String unitOfMeasure;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom_uqc_1", insertable = false, updatable = false)
	private UOMEBean uomEBean;
	
	@Transient private String pcsUOMCode;	
	
	private String quentity_2; 
	private String uom_uqc_2; 
	
	@Transient private String unitOfMeasure2;	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom_uqc_2", insertable = false, updatable = false)
	private UOMEBean uomEBean2;

	@Transient private String pcsUOMCode2;
	
	private String from_location; 
	
	@Transient private String fromLocation;		
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "from_location", insertable = false, updatable = false)
	private LocationEBean fromLocEBean;

	//@Transient private String pcsPortCode;
	
	private String to_location; 

	@Transient private String toLocation;		
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "to_location", insertable = false, updatable = false)
	private LocationEBean toLocEBean;

	//@Transient private String pcsPortCode2;
	
	private String tug_used_indicator; 
	private String port_dock_movment_indicator; 
	private String lash_dumb_barge_indicator; 
	
	private String created_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	/////////////// One to One Mapping start for LOV	//////////////
	
	
	public String getServiceTypeDesc() {
//		if (this.serviceEBean != null)
//		{
//			return this.serviceEBean.getService_desc();
//		}
		return serviceTypeDesc;
	}
	public void setServiceTypeDesc(String serviceTypeDesc) {
		this.serviceTypeDesc = serviceTypeDesc;
	}
//	public ServiceEBean getServiceEBean() {
//		return serviceEBean;
//	}
//	public void setServiceEBean(ServiceEBean serviceEBean) {
//		this.serviceEBean = serviceEBean;
//	}	
//	public String getServType() {
//		if (this.serviceEBean != null)
//		{
//			return this.serviceEBean.getService_cd();
//		}
//		return servType;
//	}
//	public void setServType(String servType) {
//		this.servType = servType;
//	}
	//---------------------------------------------
//	public String getServc() {
//		if (this.servTypeEBean != null)
//		{
//			return this.servTypeEBean.getUom_desc();
//		}
//		return servc;
//	}
//	public void setServc(String servc) {
//		this.servc = servc;
//	}
//	public ServiceEBean getServEBean() {
//		return servEBean;
//	}
//	public void setServEBean(ServiceEBean servEBean) {
//		this.servEBean = servEBean;
//	}	
	//---------------------------------------------
	public String getUnitOfMeasure() {
		if (this.uomEBean != null)
		{
			return this.uomEBean.getUom_desc();
		}
		return unitOfMeasure;
	}
	public void setUnitOfMeasure(String unitOfMeasure) {
		this.unitOfMeasure = unitOfMeasure;
	}
	public UOMEBean getUomEBean() {
		return uomEBean;
	}
	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}	
	public String getPcsUOMCode() {
		if (this.uomEBean != null)
		{
			return this.uomEBean.getPcs_uom_cd();
		}
		return pcsUOMCode;
	}
	public void setPcsUOMCode(String pcsUOMCode) {
		this.pcsUOMCode = pcsUOMCode;
	}
	
	//----------------------------------------------
	
	public String getUnitOfMeasure2() {
		if (this.uomEBean2 != null)
		{
			return this.uomEBean2.getUom_desc();
		}
		return unitOfMeasure2;
	}
	public void setUnitOfMeasure2(String unitOfMeasure2) {
		this.unitOfMeasure2 = unitOfMeasure2;
	}
	public UOMEBean getUomEBean2() {
		return uomEBean2;
	}
	public void setUomEBean2(UOMEBean uomEBean2) {
		this.uomEBean2 = uomEBean2;
	}	
	public String getPcsUOMCode2() {
		if (this.uomEBean2 != null)
		{
			return this.uomEBean2.getPcs_uom_cd();
		}
		return pcsUOMCode2;
	}
	public void setPcsUOMCode2(String pcsUOMCode2) {
		this.pcsUOMCode2 = pcsUOMCode2;
	}
	//----------------------------------------------
	
	public String getFromLocation() {
		if (this.fromLocEBean != null)
		{
			return this.fromLocEBean.getMan_loc_cd();
		}
		return fromLocation;
	}
	public void setFromLocation(String fromLocation) {
		this.fromLocation = fromLocation;
	}
	public LocationEBean getFromLocEBean() {
		return fromLocEBean;
	}
	public void setFromLocEBean(LocationEBean fromLocEBean) {
		this.fromLocEBean = fromLocEBean;
	}	
/*	public String getPcsPortCode() {
		if (this.fromLocEBean != null)
		{
			return this.fromLocEBean.getMan_loc_cd();
		}
		return pcsPortCode;
	}
	public void setPcsPortCode(String pcsPortCode) {
		this.pcsPortCode = pcsPortCode;
	}*/
	//----------------------------------------------
	public String getToLocation() {
		if (this.toLocEBean != null)
		{
			return this.toLocEBean.getMan_loc_cd();
		}
		return toLocation;
	}
	public void setToLocation(String toLocation) {
		this.toLocation = toLocation;
	}
	public LocationEBean getToLocEBean() {
		return toLocEBean;
	}
	public void setToLocEBean(LocationEBean toLocEBean) {
		this.toLocEBean = toLocEBean;
	}	
/*	public String getPcsPortCode2() {
		if (this.fromLocEBean != null)
		{
			return this.fromLocEBean.getMan_loc_cd();
		}
		return pcsPortCode2;
	}
	public void setPcsPortCode2(String pcsPortCode2) {
		this.pcsPortCode2 = pcsPortCode2;
	}*/
	/////////////// One to One Mapping End for LOV	//////////////

	
	
	/* *****************************************
	 * Drop Down List Start
	 * *****************************************/				
		@Transient
		private String tugDesc;
		
		public String getTugDesc() {
			if(this.tug_used_indicator != null)
			{
				if(this.tug_used_indicator.equals("N"))
					return "No";
				else 
					if(this.tug_used_indicator.equals("Y"))
						return "Yes";
					else
						return "...";
			}
			return tugDesc;
		}
	
		public void setTugDesc(String tugDesc) {
			this.tugDesc= tugDesc;
		}
		
		@Transient
		private String portDockDesc;
		
		public String getPortDockDesc() {
			if(this.port_dock_movment_indicator != null)
			{
				if(this.port_dock_movment_indicator.equals("N"))
					return "No";
				else 
					if(this.port_dock_movment_indicator.equals("Y"))
						return "Yes";
					else
						return "...";
			}
			return portDockDesc;
		}
	
		public void setPortDockDesc(String portDockDesc) {
			this.portDockDesc = portDockDesc;
		}
		
		@Transient
		private String bargeDesc;
		
		public String getBargeDesc() {
			if(this.lash_dumb_barge_indicator != null)
			{
				if(this.lash_dumb_barge_indicator.equals("N"))
					return "No";
				else 
					if(this.lash_dumb_barge_indicator.equals("Y"))
						return "Yes";
					else
						return "...";
			}
			return bargeDesc;
		}
	
		public void setBargeDesc(String bargeDesc) {
			this.bargeDesc = bargeDesc;
		}
	
	
	////////////Many to One Mapping for Vessel Detail - Header  //////////////	
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name="reqvac_document_number", referencedColumnName="reqvac_document_number", insertable=false, updatable=false),
			@JoinColumn(name="reqvac_amendment_number", referencedColumnName="reqvac_amendment_number", insertable=false, updatable=false)
		})
	private VesselAssesmentOfChargeHdrEBean vesselHeaderEBean;

	public VesselAssesmentOfChargeHdrEBean getVesselHeaderEBean() {
		return vesselHeaderEBean;
	}
	public void setVesselHeaderEBean(
			VesselAssesmentOfChargeHdrEBean vesselHeaderEBean) {
		this.vesselHeaderEBean = vesselHeaderEBean;
	}
	
	
	////////////////////Getter -Setter methods start ///////////////////////
	
	public String getReqvac_vessel_number() {
		return reqvac_vessel_number;
	}
	public void setReqvac_vessel_number(String reqvac_vessel_number) {
		this.reqvac_vessel_number = reqvac_vessel_number;
	}
	public String getReqvac_document_number() {
		return reqvac_document_number;
	}
	public void setReqvac_document_number(String reqvac_document_number) {
		this.reqvac_document_number = reqvac_document_number;
	}
	public String getReqvac_amendment_number() {
		return reqvac_amendment_number;
	}
	public void setReqvac_amendment_number(String reqvac_amendment_number) {
		this.reqvac_amendment_number = reqvac_amendment_number;
	}
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	public String getRecord_number() {
		return record_number;
	}
	public void setRecord_number(String record_number) {
		this.record_number = record_number;
	}
	public String getService_type() {
		return service_type;
	}
	public void setService_type(String service_type) {
		this.service_type = service_type;
	}
	public String getSub_service_type() {
		return sub_service_type;
	}
	public void setSub_service_type(String sub_service_type) {
		this.sub_service_type = sub_service_type;
	}
	public String getQuantity_1() {
		return quantity_1;
	}
	public void setQuantity_1(String quantity_1) {
		this.quantity_1 = quantity_1;
	}
	public String getUom_uqc_1() {
		return uom_uqc_1;
	}
	public void setUom_uqc_1(String uom_uqc_1) {
		this.uom_uqc_1 = uom_uqc_1;
	}
	public String getQuentity_2() {
		return quentity_2;
	}
	public void setQuentity_2(String quentity_2) {
		this.quentity_2 = quentity_2;
	}
	public String getUom_uqc_2() {
		return uom_uqc_2;
	}
	public void setUom_uqc_2(String uom_uqc_2) {
		this.uom_uqc_2 = uom_uqc_2;
	}
	public String getFrom_location() {
		return from_location;
	}
	public void setFrom_location(String from_location) {
		this.from_location = from_location;
	}
	public String getTo_location() {
		return to_location;
	}
	public void setTo_location(String to_location) {
		this.to_location = to_location;
	}
	public String getTug_used_indicator() {
		return tug_used_indicator;
	}
	public void setTug_used_indicator(String tug_used_indicator) {
		this.tug_used_indicator = tug_used_indicator;
	}
	public String getPort_dock_movment_indicator() {
		return port_dock_movment_indicator;
	}
	public void setPort_dock_movment_indicator(String port_dock_movment_indicator) {
		this.port_dock_movment_indicator = port_dock_movment_indicator;
	}
	public String getLash_dumb_barge_indicator() {
		return lash_dumb_barge_indicator;
	}
	public void setLash_dumb_barge_indicator(String lash_dumb_barge_indicator) {
		this.lash_dumb_barge_indicator = lash_dumb_barge_indicator;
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
//	public String getServiceTypeDesc() {
//		if(this.service_type != null)
//		{
//			if(this.service_type.equals("P"))
//				return "P";
//			else 
//				if(this.service_type.equals("D"))
//					return "D";
//				else
//					if(this.service_type.equals("I"))
//						return "I";
//					else
//						if(this.service_type.equals("M"))
//							return "M";
//					else
//					return "...";
//		}
//		return serviceTypeDesc;
//	}
//	public void setServiceTypeDesc(String serviceTypeDesc) {
//		this.serviceTypeDesc = serviceTypeDesc;
//	}
	
	
	
}