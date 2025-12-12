package model.rsm.transaction.incidentEntry;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(IncidentEntryEBeanPK.class)
@Table(name="RM_T_Incident")
public class IncidentEntryEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	private String vcn;
	
	private String vessel_name;
	
	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}



	private String imdg_code_or_page_no;
	
	@Id
	private String imdg_un_no; 
	
	private Date incident_date;
	
	@Transient
	private String incident_date_s;
	
	public String getIncident_date_s() {
		DateFormat formatterDateTimeYYYY = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		return formatterDateTimeYYYY.format(this.incident_date);
	}

	public void setIncident_date_s(String incident_date_s) {
		this.incident_date_s = incident_date_s;
		this.incident_date = ModelUtil.stringToDateTimeYYYY(incident_date_s);
	}

	public Date getIncident_date() {
		return incident_date;
	}

	public void setIncident_date(Date incident_date) {
		this.incident_date = incident_date;
	}

	

	private String cargo_no;
	private String equipments_ids;
	private String equipments_name;
	private String causes;
	private String remarks;
	private String container_no;
	private String location_name;
	
	private String is_reported;
	private String report_history;
	
	private String email_ids;
	
	@Transient
	private String ca_code_agent;
	@Transient
	private String ca_code_pcs;
	
	public String getReport_history() {
		return report_history;
	}

	public void setReport_history(String report_history) {
		this.report_history = report_history;
	}

	public String getEmail_ids() {
		return email_ids;
	}

	public void setEmail_ids(String email_ids) {
		this.email_ids = email_ids;
	}

	
	public String getLocation_name() {
		return location_name;
	}

	public void setLocation_name(String location_name) {
		this.location_name = location_name;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getImdg_code_or_page_no() {
		return imdg_code_or_page_no;
	}

	public void setImdg_code_or_page_no(String imdg_code_or_page_no) {
		this.imdg_code_or_page_no = imdg_code_or_page_no;
	}

	public String getImdg_un_no() {
		return imdg_un_no;
	}

	public void setImdg_un_no(String imdg_un_no) {
		this.imdg_un_no = imdg_un_no;
	}

	public String getContainer_no() {
		return container_no;
	}

	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}

	public String getCargo_no() {
		return cargo_no;
	}

	public void setCargo_no(String cargo_no) {
		this.cargo_no = cargo_no;
	}

	public String getEquipments_ids() {
		return equipments_ids;
	}

	public void setEquipments_ids(String equipments_ids) {
		this.equipments_ids = equipments_ids;
	}

	public String getEquipments_name() {
		return equipments_name;
	}

	public void setEquipments_name(String equipments_name) {
		this.equipments_name = equipments_name;
	}

	public String getCauses() {
		return causes;
	}

	public void setCauses(String causes) {
		this.causes = causes;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getIs_reported() {
		return is_reported;
	}

	public void setIs_reported(String is_reported) {
		this.is_reported = is_reported;
	}




	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Override
	public String getCreated_by() {
		return created_by;
	}

	@Override
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	@Override
	public Date getCreated_on() {
		return created_on;
	}
	
	@Override
	public String getModified_by() {
		return modified_by;
	}

	@Override
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	
	@Override
	public Date getModified_on() {
		return modified_on;
	}

	@Override
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}


	@Override
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public String getCa_code_agent() {
		return ca_code_agent;
	}

	public void setCa_code_agent(String ca_code_agent) {
		this.ca_code_agent = ca_code_agent;
	}

	public String getCa_code_pcs() {
		return ca_code_pcs;
	}

	public void setCa_code_pcs(String ca_code_pcs) {
		this.ca_code_pcs = ca_code_pcs;
	}

}
