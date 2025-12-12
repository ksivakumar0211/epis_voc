package model.rsm.transaction.iftdgnBasic;

import java.io.File;
import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import model.util.IAuditEBean;

@Entity
@Table(name="RM_T_IFTDGN_Basic_Info")
public class IFTDGNBasicEBean implements IAuditEBean, Serializable {
	
	@Id
	private String vcn;
	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getCallSign() {
		return callSign;
	}

	public void setCallSign(String callSign) {
		this.callSign = callSign;
	}

	public String getImo_number() {
		return imo_number;
	}

	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}

	public String getVoyage_number() {
		return voyage_number;
	}

	public void setVoyage_number(String voyage_number) {
		this.voyage_number = voyage_number;
	}

	public String getVessel_country_code() {
		return vessel_country_code;
	}

	public void setVessel_country_code(String vessel_country_code) {
		this.vessel_country_code = vessel_country_code;
	}

	public String getShipping_agent() {
		return shipping_agent;
	}

	public void setShipping_agent(String shipping_agent) {
		this.shipping_agent = shipping_agent;
	}

	public String getShipping_line() {
		return shipping_line;
	}

	public void setShipping_line(String shipping_line) {
		this.shipping_line = shipping_line;
	}

	public String getIgm_number() {
		return igm_number;
	}

	public void setIgm_number(String igm_number) {
		this.igm_number = igm_number;
	}

	public String getIgm_date() {
		return igm_date;
	}

	public void setIgm_date(String igm_date) {
		this.igm_date = igm_date;
	}

	public String getRotation_number() {
		return rotation_number;
	}

	public void setRotation_number(String rotation_number) {
		this.rotation_number = rotation_number;
	}

	public String getRotation_number_date() {
		return rotation_number_date;
	}

	public void setRotation_number_date(String rotation_number_date) {
		this.rotation_number_date = rotation_number_date;
	}

	public String getDocument_type() {
		return document_type;
	}

	public void setDocument_type(String document_type) {
		this.document_type = document_type;
	}

	public String getDocument_name() {
		return document_name;
	}

	public void setDocument_name(String document_name) {
		this.document_name = document_name;
	}

	public String getDocument_number() {
		return document_number;
	}

	public void setDocument_number(String document_number) {
		this.document_number = document_number;
	}

	public String getCommon_ref_number() {
		return common_ref_number;
	}

	public void setCommon_ref_number(String common_ref_number) {
		this.common_ref_number = common_ref_number;
	}

	public String getMessage_type() {
		return message_type;
	}

	public void setMessage_type(String message_type) {
		this.message_type = message_type;
	}

	public String getSender_id() {
		return sender_id;
	}

	public void setSender_id(String sender_id) {
		this.sender_id = sender_id;
	}

	public String getRecord_type() {
		return record_type;
	}

	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	
	public File getIftdgn() {
		return iftdgn;
	}

	public void setIftdgn(File iftdgn) {
		this.iftdgn = iftdgn;
	}

	public String getIftdgnContentType() {
		return iftdgnContentType;
	}

	public void setIftdgnContentType(String iftdgnContentType) {
		this.iftdgnContentType = iftdgnContentType;
	}

	public String getIftdgnFileName() {
		return iftdgnFileName;
	}

	public void setIftdgnFileName(String iftdgnFileName) {
		this.iftdgnFileName = iftdgnFileName;
	}

	public String getIftdgn_server_path() {
		return iftdgn_server_path;
	}

	public void setIftdgn_server_path(String iftdgn_server_path) {
		this.iftdgn_server_path = iftdgn_server_path;
	}

	@Transient private File iftdgn;				//The actual file:auto populated
	@Transient private String iftdgnContentType; 	//The content type of the file:auto populated
	@Transient private String iftdgnFileName; 		//The uploaded file name:auto populated
	private String iftdgn_server_path;
	
	


	private String callSign;
	private String imo_number;
	private String voyage_number;
	private String vessel_country_code;
	private String shipping_agent;
	private String shipping_line;
	private String igm_number;
	private String igm_date;
	private String rotation_number;
	private String rotation_number_date;
	private String document_type;
	private String document_name;
	private String document_number;
	private String common_ref_number;
	private String message_type;
	private String sender_id;
	private String record_type;
	
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private static final long serialVersionUID = 1L;

	public IFTDGNBasicEBean() {
		super();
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
		 
	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	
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
