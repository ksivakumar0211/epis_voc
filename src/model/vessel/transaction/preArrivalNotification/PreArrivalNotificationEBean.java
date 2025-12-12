/*********************************************************************
*
* File Name:				PreArrivalNotificationEBean.java
* Date of Creation:		    23-APR-2012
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

package model.vessel.transaction.preArrivalNotification;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;

@Entity
@Table(name="VS_T_PRE_ARRIVAL_NOTIFICATION") 
public class PreArrivalNotificationEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;

	@Id private String vessel_no; // PK
	
	private String calinv_vcn;
	private String agent_cd;
	private String remarks;
	private String calinv_amendment_number;
	private String wind_speed,classf_cd,pi_cd;
	
	private String zone_id; //Priyanka added as per instruction of suvashish da @ 03.04.2013 //

	@Temporal(TemporalType.TIMESTAMP)
	private Date pre_arrival_notf_date;
	@Transient private String pre_arrival_notf_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date insurance_doc_receive_date;
	@Transient private String insurance_doc_receive_date_s;
	
	private String pre_arrival_notf_flag;
	@Transient private String preArrivalNotiFlagDesc;

	private String insurance_doc_receive_flag;
	@Transient private String insuranceDocRcvFlagDesc;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date classf_issued_dt; 
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String assessed;
	@Transient private String realised;
	@Transient private String assDt;
	
	@Transient private String vesselNm;
	public String getClassf_cd() {
		return classf_cd;
	}
	public void setClassf_cd(String classf_cd) {
		this.classf_cd = classf_cd;
	}
	public String getPi_cd() {
		return pi_cd;
	}
	public void setPi_cd(String pi_cd) {
		this.pi_cd = pi_cd;
	}
	public Date getClassf_issued_dt() {
		return classf_issued_dt;
	}
	public void setClassf_issued_dt(Date classf_issued_dt) {
		this.classf_issued_dt = classf_issued_dt;
	}
	public String getClassf_detail() {
		return classf_detail;
	}
	public void setClassf_detail(String classf_detail) {
		this.classf_detail = classf_detail;
	}
	public String getClassf_issued_dt_s() {
		classf_issued_dt_s =ModelUtil.dateTimeYYYYToString(this.classf_issued_dt);
		return classf_issued_dt_s;
	}
	public void setClassf_issued_dt_s(String classf_issued_dt_s) {
		this.classf_issued_dt=ModelUtil.stringToDateTimeYYYY(classf_issued_dt_s);
		this.classf_issued_dt_s = classf_issued_dt_s;
	}
	public String getPi_detail() {
		return pi_detail;
	}
	public void setPi_detail(String pi_detail) {
		this.pi_detail = pi_detail;
	}
	@Transient private String agentNm;
	@Transient private String mv_mt_flag;
	@Transient private String mvMtDesc;
	@Transient private String voyageNo;
	@Transient private String classf_detail;
	@Transient private String classf_issued_dt_s;
	@Transient private String pi_detail;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "calinv_vcn", insertable = false, updatable = false)
	private VesselInfoViewEBean vslInfoViewEBean;
	
	
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getCalinv_amendment_number() {
		return calinv_amendment_number;
	}
	public void setCalinv_amendment_number(String calinv_amendment_number) {
		this.calinv_amendment_number = calinv_amendment_number;
	}
	public String getWind_speed() {
		return wind_speed;
	}
	public void setWind_speed(String wind_speed) {
		this.wind_speed = wind_speed;
	}
	public Date getPre_arrival_notf_date() {
		return pre_arrival_notf_date;
	}
	public void setPre_arrival_notf_date(Date pre_arrival_notf_date) {
		this.pre_arrival_notf_date = pre_arrival_notf_date;
	}
	public String getPre_arrival_notf_date_s() {
		pre_arrival_notf_date_s=ModelUtil.dateTimeYYYYToString(pre_arrival_notf_date);
		return pre_arrival_notf_date_s;
	}
	public void setPre_arrival_notf_date_s(String pre_arrival_notf_date_s) {
		this.pre_arrival_notf_date_s = pre_arrival_notf_date_s;
		this.pre_arrival_notf_date=ModelUtil.stringToDateTimeYYYY(pre_arrival_notf_date_s);
	}
	public Date getInsurance_doc_receive_date() {
		return insurance_doc_receive_date;
	}
	public void setInsurance_doc_receive_date(Date insurance_doc_receive_date) {
		this.insurance_doc_receive_date = insurance_doc_receive_date;
	}
	public String getInsurance_doc_receive_date_s() {
		insurance_doc_receive_date_s=ModelUtil.dateTimeYYYYToString(insurance_doc_receive_date);
		return insurance_doc_receive_date_s;
	}
	public void setInsurance_doc_receive_date_s(String insurance_doc_receive_date_s) {
		this.insurance_doc_receive_date_s = insurance_doc_receive_date_s;
		this.insurance_doc_receive_date=ModelUtil.stringToDateTimeYYYY(insurance_doc_receive_date_s);
	}
	public String getPre_arrival_notf_flag() {
		return pre_arrival_notf_flag;
	}
	public void setPre_arrival_notf_flag(String pre_arrival_notf_flag) {
		this.pre_arrival_notf_flag = pre_arrival_notf_flag;
	}
	public String getPreArrivalNotiFlagDesc() {
		if(this.pre_arrival_notf_flag != null)
		{
			if(this.pre_arrival_notf_flag.equals("Y"))
				return "Yes";
			else 
				if(this.pre_arrival_notf_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return preArrivalNotiFlagDesc;
	}
	public void setPreArrivalNotiFlagDesc(String preArrivalNotiFlagDesc) {
		this.preArrivalNotiFlagDesc = preArrivalNotiFlagDesc;
	}
	public String getInsurance_doc_receive_flag() {
		return insurance_doc_receive_flag;
	}
	public void setInsurance_doc_receive_flag(String insurance_doc_receive_flag) {
		this.insurance_doc_receive_flag = insurance_doc_receive_flag;
	}
	public String getInsuranceDocRcvFlagDesc() {
		if(this.pre_arrival_notf_flag != null)
		{
			if(this.insurance_doc_receive_flag.equals("Y"))
				return "Yes";
			else 
				if(this.insurance_doc_receive_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return insuranceDocRcvFlagDesc;
	}
	public void setInsuranceDocRcvFlagDesc(String insuranceDocRcvFlagDesc) {
		this.insuranceDocRcvFlagDesc = insuranceDocRcvFlagDesc;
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
	public String getVesselNm() {
		if(this.vslInfoViewEBean != null)
			return this.vslInfoViewEBean.getVessel_name();
		return vesselNm;
	}
	public void setVesselNm(String vesselNm) {
		this.vesselNm = vesselNm;
	}
	public String getAgentNm() {
		if(this.vslInfoViewEBean != null)
			return this.vslInfoViewEBean.getAgent();
		return agentNm;
	}
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}
	public String getMvMtDesc() {
		return mvMtDesc;
	}
	public void setMvMtDesc(String mvMtDesc) {
		this.mvMtDesc = mvMtDesc;
	}
	
	public String getVoyageNo() {
		if(this.vslInfoViewEBean != null)
			return this.vslInfoViewEBean.getVoyage_number();
		return voyageNo;
	}
	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}
	public String getMv_mt_flag() {
		if(this.vslInfoViewEBean != null)
			return this.vslInfoViewEBean.getMt_mv();
		return mv_mt_flag;
	}
	public void setMv_mt_flag(String mv_mt_flag) {
		this.mv_mt_flag = mv_mt_flag;
	}
	public VesselInfoViewEBean getVslInfoViewEBean() {
		return vslInfoViewEBean;
	}
	public void setVslInfoViewEBean(VesselInfoViewEBean vslInfoViewEBean) {
		this.vslInfoViewEBean = vslInfoViewEBean;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getAssessed() {
		if(this.vslInfoViewEBean != null)
			return this.vslInfoViewEBean.getAssessed();
		return assessed;
	}
	public void setAssessed(String assessed) {
		this.assessed = assessed;
	}
	public String getRealised() {
		if(this.vslInfoViewEBean != null)
			return this.vslInfoViewEBean.getRealised();
		return realised;
	}
	public void setRealised(String realised) {
		this.realised = realised;
	}
	public String getAssDt() {
		if(this.vslInfoViewEBean != null)
			return this.vslInfoViewEBean.getAssessment_dt();
		return assDt;
	}
	public void setAssDt(String assDt) {
		this.assDt = assDt;
	}
	

}