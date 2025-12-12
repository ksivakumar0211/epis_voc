package model.view;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.containerOperations.transaction.assessment.AssessmentHeaderEBean;
import model.portOperation.transaction.demurrageEndorsement.DemurrageEndorsementHdrEBean;
import model.portOperation.transaction.miscellaneousAssessment.MiscellaneousAssessmentEBean;

@Entity
@Table(name="PAYMENT_MODE_LOV_VW")
public class PortAssessmentPaymentModeViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String short_name;
	private String descript;
	
	/* Achintya Start - Mapped with MiscellaneousAssessmentEBean */
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "short_name")
	@Transient private MiscellaneousAssessmentEBean miscellaneousAssessmentEBean;
	
	/* Achintya End - Mapped with MiscellaneousAssessmentEBean */
	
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
	@Transient private AssessmentHeaderEBean cntAssess;

	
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
	public MiscellaneousAssessmentEBean getMiscellaneousAssessmentEBean() {
		return miscellaneousAssessmentEBean;
	}
	public void setMiscellaneousAssessmentEBean(
			MiscellaneousAssessmentEBean miscellaneousAssessmentEBean) {
		this.miscellaneousAssessmentEBean = miscellaneousAssessmentEBean;
	}
	public AssessmentHeaderEBean getCntAssess() {
		return cntAssess;
	}
	public void setCntAssess(AssessmentHeaderEBean cntAssess) {
		this.cntAssess = cntAssess;
	}
}