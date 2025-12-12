package model.view;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.cargoOperation.transaction.wharfageChargesCargo.WharfageChargesCargoEBean;
import model.portOperation.transaction.assessment.PortAssessmentHeaderEBean;
import model.portOperation.transaction.demurrageEndorsement.DemurrageEndorsementHdrEBean;

@Entity
@Table(name="LOCATION_TYPE_LOV_VW")
public class PortAssessmentLocationTypeViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String short_name;
	private String descript;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "short_name")
	@Transient private PortAssessmentHeaderEBean location;
	
	/***********Prosenjit Start Mapping for DemurrageEndorsementHdrEBean *************/	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "short_name")
	@Transient private DemurrageEndorsementHdrEBean demEndorsmntHeaderEBean;	
	
	public DemurrageEndorsementHdrEBean getDemEndorsmntHeaderEBean() {
		return demEndorsmntHeaderEBean;
	}
	public void setDemEndorsmntHeaderEBean(
			DemurrageEndorsementHdrEBean demEndorsmntHeaderEBean) {
		this.demEndorsmntHeaderEBean = demEndorsmntHeaderEBean;
	}
	/***********Prosenjit End Mapping for DemurrageEndorsementHdrEBean *************/
	
	
	// Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "short_name")
	@Transient private WharfageChargesCargoEBean wharfageCharges;	
	
	// Ayan End
	
	public String getShort_name() {
		return short_name;
	}
	public void setShort_name(String short_name) {
		this.short_name = short_name;
	}
	public String getDescript() {
		return descript;
	}
	public void setDescript(String descript) {
		this.descript = descript;
	}
	public PortAssessmentHeaderEBean getLocation() {
		return location;
	}
	public void setLocation(PortAssessmentHeaderEBean location) {
		this.location = location;
	}
	public WharfageChargesCargoEBean getWharfageCharges() {
		return wharfageCharges;
	}
	public void setWharfageCharges(WharfageChargesCargoEBean wharfageCharges) {
		this.wharfageCharges = wharfageCharges;
	}
}
