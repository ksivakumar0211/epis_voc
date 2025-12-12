package model.vessel.common;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.uom.UOMEBean;

@Entity
@IdClass(ServiceReqViewPK.class)
@Table(name = "VS_PCS_SERVICE_REQ_VW")
public class ServiceReqViewEBean implements Serializable,IAuditEBean{

	private static final long serialVersionUID = 1L;
	
	@Id
	private String vcn;
	private String party_code;
	private String reqvac_document_number;
	private String reqvac_amendment_number;
	@Id
	private String service_type;
	@Id
	private String sub_service_type;
	private String quantity_1;
	private String uom_uqc_1;
	private String quentity_2;
	private String uom_uqc_2;
	private String from_location;
	private String to_location;
	private String tug_used_indicator;
	private String port_dock_movment_indicator;
	private String lash_dumb_barge_indicator;
	private String reqvac_vessel_number;
	
	private String enter_in_ballast, tonnage_on_deck, berth_type;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date date_of_last_visit_vessel;
	@Transient
	private String date_of_last_visit_vessel_s;
	
	
	@Transient
	String created_by;
	@Transient
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	@Transient
	String modified_by;
	@Transient
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	@Transient
	private String service_cd,service_desc,service_type_desc,uom_desc,location_from_desc,location_to_desc;
	
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom_uqc_1", referencedColumnName="uom_cd", insertable = false, updatable = false)
	private UOMEBean uomEBean;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "to_location", referencedColumnName="location_cd", insertable = false, updatable = false)
	private LocationEBean locationEBean;
	
	
	
		/*@OneToOne(fetch = FetchType.EAGER)
		@JoinColumns({@JoinColumn(name="sub_service_type",referencedColumnName="pcs_service_cd",insertable=false, updatable=false),
			@JoinColumn(name="service_type", referencedColumnName="pcs_vsl_service_type_cd", insertable=false, updatable=false)})	
		private ServiceEBean serviceEBean;*/
	
	//pcs_service_cd=10,1, pcs_vsl_service_type_cd=m/p
	
	
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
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
	public String getEnter_in_ballast() {
		return enter_in_ballast;
	}
	public void setEnter_in_ballast(String enter_in_ballast) {
		this.enter_in_ballast = enter_in_ballast;
	}
	public String getTonnage_on_deck() {
		return tonnage_on_deck;
	}
	public void setTonnage_on_deck(String tonnage_on_deck) {
		this.tonnage_on_deck = tonnage_on_deck;
	}
	public String getBerth_type() {
		return berth_type;
	}
	public void setBerth_type(String berth_type) {
		this.berth_type = berth_type;
	}
	public Date getDate_of_last_visit_vessel() {
		return date_of_last_visit_vessel;
	}
	public void setDate_of_last_visit_vessel(Date date_of_last_visit_vessel) {
		this.date_of_last_visit_vessel = date_of_last_visit_vessel;
	}
	public String getDate_of_last_visit_vessel_s() {
		date_of_last_visit_vessel_s=ModelUtil.dateTimeYYYYToString(this.date_of_last_visit_vessel);
		return date_of_last_visit_vessel_s;
	}
	public void setDate_of_last_visit_vessel_s(String date_of_last_visit_vessel_s) {
		this.date_of_last_visit_vessel=ModelUtil.stringToDateTimeYYYY(date_of_last_visit_vessel_s);
		this.date_of_last_visit_vessel_s = date_of_last_visit_vessel_s;
	}
	public String getService_cd() {
		/*if(this.serviceEBean!=null)
			return this.service_cd=serviceEBean.getService_cd();
		else*/
		return service_cd;
	}
	public void setService_cd(String service_cd) {
		this.service_cd = service_cd;
	}
	public String getService_desc() {
	/*	if(this.serviceEBean!=null)
			return this.service_desc=serviceEBean.getService_desc();
		else*/
		return service_desc;
	}
	public void setService_desc(String service_desc) {
		this.service_desc = service_desc;
	}
	/*public ServiceEBean getServiceEBean() {
		return serviceEBean;
	}
	public void setServiceEBean(ServiceEBean serviceEBean) {
		this.serviceEBean = serviceEBean;
	}*/
	public String getReqvac_vessel_number() {
		return reqvac_vessel_number;
	}
	public String getService_type_desc() {
		return service_type_desc;
	}
	public void setService_type_desc(String service_type_desc) {
		this.service_type_desc = service_type_desc;
	}
	public void setReqvac_vessel_number(String reqvac_vessel_number) {
		this.reqvac_vessel_number = reqvac_vessel_number;
	}
	public String getUom_desc() {
		if(uomEBean!=null)
			this.uom_desc=uomEBean.getUom_desc();
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	public String getLocation_from_desc() {
		return location_from_desc;
	}
	public void setLocation_from_desc(String location_from_desc) {
		this.location_from_desc = location_from_desc;
	}
	public String getLocation_to_desc() {
		
		if(locationEBean!=null)
			this.location_to_desc=locationEBean.getLocation_name();
		
		return location_to_desc;
	}
	public void setLocation_to_desc(String location_to_desc) {
		this.location_to_desc = location_to_desc;
	}
	public UOMEBean getUomEBean() {
		return uomEBean;
	}
	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}
	public LocationEBean getLocationEBean() {
		return locationEBean;
	}
	public void setLocationEBean(LocationEBean locationEBean) {
		this.locationEBean = locationEBean;
	}
	
	
}
