package model.rsm.transaction.dgShiftingEBean;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;


@Entity
@IdClass(DGShiftingEBeanPK.class)
@Table(name="RM_T_DG_Shifting")
public class DGShiftingEBean implements IAuditEBean, Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id
	private String vcn;
	
	@Id
	private String imdg_un_no;
	
	private String ca_code_agent;
	private String ca_code_pcs;
	
	private String active_notification;
	
	private Date notification_date;
	private String notify_status;
	private String email_ids;
	
	private String grant_permission;
	private String approval_marine_dept;
	
	private String is_unloaded;
	private String is_shifted_to_storage;
	private String is_shifted_to_destination;
	
	private String is_loaded;
	
	private String safety_instruction_status;
	private String ems_availability_status;
	private String mfag_availability_status;
	private String equipments_availability_status;
	
	private String equipments_remarks;
	
	private String location_id;
	private String location_name;
	
	private String import_or_export;
	
	
	@Transient
	private String location_id_master;
	@Transient
	private String location_name_master;
	
	@Transient
	private String agent_name;
	
	@Transient
	private String agent_phone;
	
	@Transient
	private String agent_address;
	
	@Transient
	private String agent_email_id;
	
	@Transient
	private String marine_dept_email_id;
	
	@Transient
	private String fire_n_safety_dept_email_id;
	
	@Transient
	private String non_approval_remarks;
	
	@Transient
	private String mail_sent;
	
	private String notification_remarks;
	
	public String getLocation_id() {
		return location_id;
	}

	public void setLocation_id(String location_id) {
		this.location_id = location_id;
	}

	public String getLocation_name() {
		return location_name;
	}

	public void setLocation_name(String location_name) {
		this.location_name = location_name;
	}

	public String getLocation_id_master() {
		return location_id_master;
	}

	public void setLocation_id_master(String location_id_master) {
		this.location_id_master = location_id_master;
	}

	public String getLocation_name_master() {
		return location_name_master;
	}

	public void setLocation_name_master(String location_name_master) {
		this.location_name_master = location_name_master;
	}
	public String getNotification_remarks() {
		return notification_remarks;
	}

	public void setNotification_remarks(String notification_remarks) {
		this.notification_remarks = notification_remarks;
	}

	public Date getNotification_date() {
		return notification_date;
	}

	public void setNotification_date(Date notification_date) {
		this.notification_date = notification_date;
	}

	public String getNotify_status() {
		return notify_status;
	}

	public void setNotify_status(String notify_status) {
		this.notify_status = notify_status;
	}

	public String getEmail_ids() {
		return email_ids;
	}

	public void setEmail_ids(String email_ids) {
		this.email_ids = email_ids;
	}
	
	public String getMail_sent() {
		return mail_sent;
	}

	public void setMail_sent(String mail_sent) {
		this.mail_sent = mail_sent;
	}

	public String getAgent_name() {
		return agent_name;
	}

	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}

	public String getAgent_phone() {
		return agent_phone;
	}

	public void setAgent_phone(String agent_phone) {
		this.agent_phone = agent_phone;
	}

	public String getAgent_address() {
		return agent_address;
	}

	public void setAgent_address(String agent_address) {
		this.agent_address = agent_address;
	}

	public String getAgent_email_id() {
		return agent_email_id;
	}

	public void setAgent_email_id(String agent_email_id) {
		this.agent_email_id = agent_email_id;
	}

	public String getMarine_dept_email_id() {
		return marine_dept_email_id;
	}

	public void setMarine_dept_email_id(String marine_dept_email_id) {
		this.marine_dept_email_id = marine_dept_email_id;
	}

	public String getFire_n_safety_dept_email_id() {
		return fire_n_safety_dept_email_id;
	}

	public void setFire_n_safety_dept_email_id(String fire_n_safety_dept_email_id) {
		this.fire_n_safety_dept_email_id = fire_n_safety_dept_email_id;
	}

	public String getNon_approval_remarks() {
		return non_approval_remarks;
	}

	public void setNon_approval_remarks(String non_approval_remarks) {
		this.non_approval_remarks = non_approval_remarks;
	}
		
	public String getEquipments_remarks() {
		return equipments_remarks;
	}

	public void setEquipments_remarks(String equipments_remarks) {
		this.equipments_remarks = equipments_remarks;
	}

	public String getEquipments_availability_status() {
		return equipments_availability_status;
	}

	public void setEquipments_availability_status(
			String equipments_availability_status) {
		this.equipments_availability_status = equipments_availability_status;
	}

	public String getEms_availability_status() {
		return ems_availability_status;
	}

	public void setEms_availability_status(String ems_availability_status) {
		this.ems_availability_status = ems_availability_status;
	}

	public String getMfag_availability_status() {
		return mfag_availability_status;
	}

	public void setMfag_availability_status(String mfag_availability_status) {
		this.mfag_availability_status = mfag_availability_status;
	}

		
	public String getSafety_instruction_status() {
		return safety_instruction_status;
	}

	public void setSafety_instruction_status(String safety_instruction_status) {
		this.safety_instruction_status = safety_instruction_status;
	}

	public String getImport_or_export() {
		return import_or_export;
	}

	public void setImport_or_export(String import_or_export) {
		this.import_or_export = import_or_export;
	}
	
	public String getCa_code_pcs() {
		return ca_code_pcs;
	}

	public void setCa_code_pcs(String ca_code_pcs) {
		this.ca_code_pcs = ca_code_pcs;
	}

	public String getCa_code_agent() {
		return ca_code_agent;
	}

	public void setCa_code_agent(String ca_code_agent) {
		this.ca_code_agent = ca_code_agent;
	}
	
	public String getActive_notification() {
		return active_notification;
	}

	public void setActive_notification(String active_notification) {
		this.active_notification = active_notification;
	}

	public String getGrant_permission() {
		return grant_permission;
	}

	public void setGrant_permission(String grant_permission) {
		this.grant_permission = grant_permission;
	}

	public String getApproval_marine_dept() {
		return approval_marine_dept;
	}

	public void setApproval_marine_dept(String approval_marine_dept) {
		this.approval_marine_dept = approval_marine_dept;
	}
	
	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	
	public String getImdg_un_no() {
		return imdg_un_no;
	}

	public void setImdg_un_no(String imdg_un_no) {
		this.imdg_un_no = imdg_un_no;
	}

	public String getIs_loaded() {
		return is_loaded;
	}

	public void setIs_loaded(String is_loaded) {
		this.is_loaded = is_loaded;
	}

	public String getIs_unloaded() {
		return is_unloaded;
	}

	public void setIs_unloaded(String is_unloaded) {
		this.is_unloaded = is_unloaded;
	}

	public String getIs_shifted_to_storage() {
		return is_shifted_to_storage;
	}

	public void setIs_shifted_to_storage(String is_shifted_to_storage) {
		this.is_shifted_to_storage = is_shifted_to_storage;
	}

	public String getIs_shifted_to_destination() {
		return is_shifted_to_destination;
	}

	public void setIs_shifted_to_destination(String is_shifted_to_destination) {
		this.is_shifted_to_destination = is_shifted_to_destination;
	}

	//--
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

}
