/*********************************************************************
*
* File Name:				SurveyReportEBean.java
* Date of Creation:		    04-JUN-2012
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

package model.portOperation.transaction.surveyReport;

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
import model.vessel.master.uom.UOMEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@IdClass(SurveyReportPK.class)
@Table(name = "PO_T_SURVEY_REPORT_TR")
public class SurveyReportEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String survey_document_no, survey_amend_no; /* Composite PK */
	
	private String vcn_no;
	@Temporal(TemporalType.DATE)
	private Date survey_date;
//	FOR NON - DB Field
	@Transient
	String survey_date_s;
	
	private String shift;
	private String location;
	@Temporal(TemporalType.TIMESTAMP)
	private Date start_opr_time;
	@Temporal(TemporalType.TIMESTAMP)
	private Date end_opr_time;


	private String cargo_code;
	private String quantity;
	private String uom;
	@Temporal(TemporalType.TIMESTAMP)
	private Date lld;
	private String survey_closer;
	private String survey_activity;
	private String ia_ea_flag;
	
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String zone_id;
	
	/* Achintya Start - 17-AUG-2012
	 * Reason: To synchronize with DB, as instructed by Subhabrata Da. */
	
	private String ia_ea_no;
	private String item_no;

	@Transient
	private String cargoDesc;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumns(		
			{
				@JoinColumn(name = "vcn_no", referencedColumnName = "vcn", insertable = false, updatable = false),
				@JoinColumn(name = "ia_ea_no", referencedColumnName = "ia_ea_no", insertable = false, updatable = false)
			}
		)
	private SurveyReportIAEAViewEBean surveyReportIAEAViewEBean;
	/* Achintya End - 17-AUG-2012 */
	
	@Transient
	private String iaEaFlagDesc,surveyActivityDesc,surveyUOMDesc,locationDesc,start_opr_time_s,end_opr_time_s,vesselName,lld_s,surveyShiftDesc;
	
	public String getSurveyShiftDesc() {
		if(this.surveyShiftEBean != null)
		{
			return this.surveyShiftEBean.getShift_name();
		}
		return surveyShiftDesc;
	}

	public void setSurveyShiftDesc(String surveyShiftDesc) {
		this.surveyShiftDesc = surveyShiftDesc;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	
	public Date getStart_opr_time() {
		return start_opr_time;
	}

	public void setStart_opr_time(Date start_opr_time) {
		this.start_opr_time = start_opr_time;
	}

	public Date getEnd_opr_time() {
		return end_opr_time;
	}

	public void setEnd_opr_time(Date end_opr_time) {
		this.end_opr_time = end_opr_time;
	}
	
	public String getLocationDesc() {//locationEBean
		
		if(this.locationEBean != null)
		{
			return this.locationEBean.getLocation_name();
		}
		return locationDesc;
	}

	public void setLocationDesc(String locationDesc) {
		this.locationDesc = locationDesc;
	}

	public String getSurveyUOMDesc() {
		
		if(this.uomEBean != null)
		{
			return this.uomEBean.getUom_desc();
		}
		
		return surveyUOMDesc;
	}

	public void setSurveyUOMDesc(String surveyUOMDesc) {
		this.surveyUOMDesc = surveyUOMDesc;
	}

	public String getShift() {
		return shift;
	}

	public void setShift(String shift) {
		this.shift = shift;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}
	

	public String getStart_opr_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.start_opr_time);
	
	}

	public void setStart_opr_time_s(String start_opr_time_s) {
		this.start_opr_time=ModelUtil.stringToDateTimeYYYY(start_opr_time_s);
	
	}

	public String getEnd_opr_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.end_opr_time);
		
	}

	public void setEnd_opr_time_s(String end_opr_time_s) {
		this.end_opr_time=ModelUtil.stringToDateTimeYYYY(end_opr_time_s);
		
	}

	public String getCargo_code() {
		return cargo_code;
	}

	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	public String getUom() {
		return uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	public String getLld_s() {
		return ModelUtil.dateTimeYYYYToString(this.lld);
		
	}

	public void setLld_s(String lld_s) {
		this.lld=ModelUtil.stringToDateTimeYYYY(lld_s);
		
	}

	

	public Date getLld() {
		return lld;
	}

	public void setLld(Date lld) {
		this.lld = lld;
	}



	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom", insertable = false, updatable = false)
	private UOMEBean uomEBean;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "shift", insertable = false, updatable = false)
	private SurveyShiftEBean surveyShiftEBean;
	

	/* Achintya Start - 21-08-2012 */
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "vcn_no", insertable = false, updatable = false)
//	private CalinvVCNViewEBean  calinvVCNViewEBean ;
	/* Achintya End - 21-08-2012 */
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "location", insertable = false, updatable = false)
	private LocationEBean locationEBean;
	
	
	public SurveyShiftEBean getSurveyShiftEBean() {
		return surveyShiftEBean;
	}

	public void setSurveyShiftEBean(SurveyShiftEBean surveyShiftEBean) {
		this.surveyShiftEBean = surveyShiftEBean;
	}
	
//	public CalinvVCNViewEBean getCalinvVCNViewEBean() {
//		return calinvVCNViewEBean;
//	}
//
//	public void setCalinvVCNViewEBean(CalinvVCNViewEBean calinvVCNViewEBean) {
//		this.calinvVCNViewEBean = calinvVCNViewEBean;
//	}

	public LocationEBean getLocationEBean() {
		return locationEBean;
	}

	public void setLocationEBean(LocationEBean locationEBean) {
		this.locationEBean = locationEBean;
	}

	public String getSurvey_document_no() {
		return survey_document_no;
	}

	public void setSurvey_document_no(String survey_document_no) {
		this.survey_document_no = survey_document_no;
	}

	public String getSurvey_amend_no() {
		return survey_amend_no;
	}

	public void setSurvey_amend_no(String survey_amend_no) {
		this.survey_amend_no = survey_amend_no;
	}

	public String getVcn_no() {
		return vcn_no;
	}

	public void setVcn_no(String vcn_no) {
		this.vcn_no = vcn_no;
	}

	public Date getSurvey_date() {
		return survey_date;
	}

	public void setSurvey_date(Date survey_date) {
		this.survey_date = survey_date;
	}

	public String getSurvey_date_s() {
		return ModelUtil.dateYYYYToString(this.survey_date);
//		return survey_date_s;
	}

	public void setSurvey_date_s(String survey_date_s) {
		this.survey_date = ModelUtil.stringToDateYYYY(survey_date_s);
		this.survey_date_s = survey_date_s;
	}

	

	public String getIa_ea_flag() {
		return ia_ea_flag;
	}

	public void setIa_ea_flag(String ia_ea_flag) {
		this.ia_ea_flag = ia_ea_flag;
	}

	public String getSurvey_closer() {
		return survey_closer;
	}

	public void setSurvey_closer(String survey_closer) {
		this.survey_closer = survey_closer;
	}

	public String getSurvey_activity() {
		return survey_activity;
	}

	public void setSurvey_activity(String survey_activity) {
		this.survey_activity = survey_activity;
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

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getIaEaFlagDesc() {
		if(this.getIa_ea_flag() != null)
		{
			if(this.ia_ea_flag.equals("I"))
			{
				return "Import";
			}
			else if(this.ia_ea_flag.equals("E"))
			{
				return "Export";
			}
			else if(this.ia_ea_flag.equals("T"))
			{
				return "Transhipment";
			}
			else
			{
				return "...";
			}
		}
		return iaEaFlagDesc;
	}

	public void setIaEaFlagDesc(String iaEaFlagDesc) {
		this.iaEaFlagDesc = iaEaFlagDesc;
	}

	
	
	

	public UOMEBean getUomEBean() {
		return uomEBean;
	}

	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}

	public String getSurveyActivityDesc() {
		if(this.getSurvey_activity() != null)
		{
			if(this.getSurvey_activity().equals("N"))
				return "No";
			else if(this.getSurvey_activity().equals("Y"))
				return "Yes";
			else
				return "...";
		}
		return surveyActivityDesc;
	}

	public void setSurveyActivityDesc(String surveyActivityDesc) {
		this.surveyActivityDesc = surveyActivityDesc;
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getItem_no() {
		return item_no;
	}

	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}

	public String getCargoDesc() {
		if(this.surveyReportIAEAViewEBean != null)
		{
			return this.surveyReportIAEAViewEBean.getDescription_of_goods();
		}
		return cargoDesc;
	}

	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}

	public SurveyReportIAEAViewEBean getSurveyReportIAEAViewEBean() {
		return surveyReportIAEAViewEBean;
	}

	public void setSurveyReportIAEAViewEBean(
			SurveyReportIAEAViewEBean surveyReportIAEAViewEBean) {
		this.surveyReportIAEAViewEBean = surveyReportIAEAViewEBean;
	}
}// End of Class.
