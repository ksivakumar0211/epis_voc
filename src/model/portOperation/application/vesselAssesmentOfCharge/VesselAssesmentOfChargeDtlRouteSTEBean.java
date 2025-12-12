
package model.portOperation.application.vesselAssesmentOfCharge;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@IdClass(VesselAssesmentOfChargeDtlRoutePK.class)
@Table(name="PO_TD_REQVAC_ROUTE_PCS_ST")
public class VesselAssesmentOfChargeDtlRouteSTEBean implements IAuditEBean, Serializable 
{
	private static final long serialVersionUID = 1L;
	
	@Id private String reqvac_route_no;
	@Id private String reqvac_document_number; 
	@Id private String reqvac_amendment_number;
	
	private String record_type; 
	private String record_number; 
	private String route_no; 
	private String vessel_route; 	
		
	private String created_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	
	
	
	
	////////////Many to One Mapping for Detail - Header  //////////////	
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name="reqvac_document_number", referencedColumnName="reqvac_document_number", insertable=false, updatable=false),
		@JoinColumn(name="reqvac_amendment_number", referencedColumnName="reqvac_amendment_number", insertable=false, updatable=false)
			})
	private VesselAssesmentOfChargeHdrSTEBean routeHeaderEBean;

	public VesselAssesmentOfChargeHdrSTEBean getRouteHeaderEBean() {
		return routeHeaderEBean;
	}
	public void setRouteHeaderEBean(VesselAssesmentOfChargeHdrSTEBean routeHeaderEBean) {
		this.routeHeaderEBean = routeHeaderEBean;
	}
	
	
	////////////////////Getter -Setter methods start ///////////////////////
	
	
	public String getReqvac_route_no() {
		return reqvac_route_no;
	}
	public void setReqvac_route_no(String reqvac_route_no) {
		this.reqvac_route_no = reqvac_route_no;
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
	public String getRoute_no() {
		return route_no;
	}
	public void setRoute_no(String route_no) {
		this.route_no = route_no;
	}
	public String getVessel_route() {
		return vessel_route;
	}
	public void setVessel_route(String vessel_route) {
		this.vessel_route = vessel_route;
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
	
	
}