/*********************************************************************
*
* File Name:				LetExportOrderApplicationEBean.java
* Date of Creation:		    010-MAY-2012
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

package model.portOperation.application.letExportOrderApplication;

import java.io.File;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(LetExportOrderApplicationPK.class)
@Table(name="PO_T_CHPOE07_LEO_PCS") 

public class LetExportOrderApplicationEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	/*Composite Primary Key*/
	@Id
	private String chpoe07_document_number;//PK
	@Id
	private String chpoe07_amendment_number;//PK
	private String message_id;
	private String message_type;
	private String site_id;
	private String sb_no;
	@Temporal(TemporalType.DATE)
	private Date sb_date;//Date //Inserting from the jsp page
	private String rotation_no;
	@Temporal(TemporalType.DATE)
	private Date rotation_dt;//Date //Inserting from the jsp pae
	@Temporal(TemporalType.DATE)
	private Date leo_dt;//Date //Inserting from jsp page
	private String nature_of_cargo;
	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time;//Date
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;//Date
	private String status_flag;
	private String zone_id;
	private String leo_closure;
	private String leo_activity;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;//Date
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;//Date

	//Status Flag for draft/amendment
	@Transient
	private String statusFlagDesc;
	
	@Transient
	private String sb_date_s;
	@Transient
	private String rotation_dt_s;
	@Transient
	private String leo_dt_s;
	
	////A new field added on 09.12.2013 according to the Tender Line Item given by Subhabrata da.
	private String quantity; 	
	private String fob; 	
	private String vessel_name; 	
	
	
	/*XML Fields Start*/
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;	
		
	/*XML Fields End*/
	
	/*Getters Setters Start Here*/

	public String getChpoe07_document_number() {
		return chpoe07_document_number;
	}

	public void setChpoe07_document_number(String chpoe07_document_number) {
		this.chpoe07_document_number = chpoe07_document_number;
	}

	public String getChpoe07_amendment_number() {
		return chpoe07_amendment_number;
	}

	public void setChpoe07_amendment_number(String chpoe07_amendment_number) {
		this.chpoe07_amendment_number = chpoe07_amendment_number;
	}

	public String getMessage_id() {
		return message_id;
	}

	public void setMessage_id(String message_id) {
		this.message_id = message_id;
	}

	public String getMessage_type() {
		return message_type;
	}

	public void setMessage_type(String message_type) {
		this.message_type = message_type;
	}

	public String getSite_id() {
		return site_id;
	}

	public void setSite_id(String site_id) {
		this.site_id = site_id;
	}

	public String getSb_no() {
		return sb_no;
	}

	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}

	public Date getSb_date() {
		
		return sb_date;
		//return ModelUtil.dateTimeYYYYToString(this.sb_date);
		
	}

	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}

	public String getRotation_no() {
		return rotation_no;
	}

	public void setRotation_no(String rotation_no) {
		this.rotation_no = rotation_no;
	}

	public Date getRotation_dt() {
		return rotation_dt;
	}

	public void setRotation_dt(Date rotation_dt) {
		this.rotation_dt = rotation_dt;
	}

	public Date getLeo_dt() {
		return leo_dt;
	}

	public void setLeo_dt(Date leo_dt) {
		this.leo_dt = leo_dt;
	}

	public String getNature_of_cargo() {
		return nature_of_cargo;
	}

	public void setNature_of_cargo(String nature_of_cargo) {
		this.nature_of_cargo = nature_of_cargo;
	}

	public Date getPcs_client_time() {
		return pcs_client_time;
	}

	public void setPcs_client_time(Date pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}

	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}

	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}

	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getLeo_closure() {
		return leo_closure;
	}

	public void setLeo_closure(String leo_closure) {
		this.leo_closure = leo_closure;
	}

	public String getLeo_activity() {
		return leo_activity;
	}

	public void setLeo_activity(String leo_activity) {
		this.leo_activity = leo_activity;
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
	
	//Getters Setters for string to date-time conversion
	public String getSb_date_s() {
		return ModelUtil.dateYYYYToString(this.sb_date);
	}

	public void setSb_date_s(String sb_date_s) {
		this.sb_date =ModelUtil.stringToDateYYYY(sb_date_s);
	}

	public String getRotation_dt_s() {
		return ModelUtil.dateYYYYToString(this.rotation_dt);
	}

	public void setRotation_dt_s(String rotation_dt_s) {
		this.rotation_dt = ModelUtil.stringToDateYYYY(rotation_dt_s);
	}

	public String getLeo_dt_s() {
		return ModelUtil.dateYYYYToString(this.leo_dt);
	}

	public void setLeo_dt_s(String leo_dt_s) {
		this.leo_dt = ModelUtil.stringToDateYYYY(leo_dt_s);
	}

	/*public static long getSerialversionuid() {
		return serialVersionUID;
	}*/
	
	
	//StatusFlagDesc Getter Setters
	
	public String getStatusFlagDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("D")) {
				
				return "No";
			}
			else
				if(this.status_flag.equals("S")) {
					
					return "Yes";
				}
				else
					return "...";
		}
		
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	
	public String getXmlPath_msg() {
		return xmlPath_msg;
	}

	public void setXmlPath_msg(String xmlPath_msg) {
		this.xmlPath_msg = xmlPath_msg;
	}

	public File getXmlPath() {
		return xmlPath;
	}

	public void setXmlPath(File xmlPath) {
		this.xmlPath = xmlPath;
	}

	public String getXmlPathContentType() {
		return xmlPathContentType;
	}

	public void setXmlPathContentType(String xmlPathContentType) {
		this.xmlPathContentType = xmlPathContentType;
	}

	public String getXmlPathFileName() {
		return xmlPathFileName;
	}

	public void setXmlPathFileName(String xmlPathFileName) {
		this.xmlPathFileName = xmlPathFileName;
	}

	public String getXmlPath_file() {
		return xmlPath_file;
	}

	public void setXmlPath_file(String xmlPath_file) {
		this.xmlPath_file = xmlPath_file;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	public String getFob() {
		return fob;
	}

	public void setFob(String fob) {
		this.fob = fob;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	
	/*Getters Setters End Here*/	
}
