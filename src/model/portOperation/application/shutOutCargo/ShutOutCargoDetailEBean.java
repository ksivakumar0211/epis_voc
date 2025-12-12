package model.portOperation.application.shutOutCargo;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(ShutOutCargoDetailPK.class)
@Table(name="PO_TD_CHPOE09_SHUT_OUT_PCS")
public class ShutOutCargoDetailEBean  implements IAuditEBean, Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String chpoe09_cont_srl_no; 
	@Id private String chpoe09_document_number; 
	@Id private String chpoe09_amendment_number; 
	
	private String message_type; 
	private String site_id; 
	private String sb_no; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date sb_date; 
	@Transient private String sb_date_s; 
	
	private String container_no; 
	private String pkg_no; 
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="chpoe09_document_number",referencedColumnName="chpoe09_document_number",insertable=false, updatable=false),
				 	@JoinColumn(name="chpoe09_amendment_number",referencedColumnName="chpoe09_amendment_number",insertable=false, updatable=false)
				  }
				)
	private ShutOutCargoHeaderEBean shutOutCargoHeader;
	
	
	public String getChpoe09_cont_srl_no() {
		return chpoe09_cont_srl_no;
	}

	public void setChpoe09_cont_srl_no(String chpoe09_cont_srl_no) {
		this.chpoe09_cont_srl_no = chpoe09_cont_srl_no;
	}

	public String getChpoe09_document_number() {
		return chpoe09_document_number;
	}

	public void setChpoe09_document_number(String chpoe09_document_number) {
		this.chpoe09_document_number = chpoe09_document_number;
	}

	public String getChpoe09_amendment_number() {
		return chpoe09_amendment_number;
	}

	public void setChpoe09_amendment_number(String chpoe09_amendment_number) {
		this.chpoe09_amendment_number = chpoe09_amendment_number;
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
	}

	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}

	public String getSb_date_s() {
		sb_date_s=ModelUtil.dateTimeYYYYToString(this.sb_date);
		return sb_date_s;
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
		this.sb_date=ModelUtil.stringToDateTimeYYYY(sb_date_s);
	}

	public String getContainer_no() {
		return container_no;
	}

	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}

	public String getPkg_no() {
		return pkg_no;
	}

	public void setPkg_no(String pkg_no) {
		this.pkg_no = pkg_no;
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

	public ShutOutCargoHeaderEBean getShutOutCargoHeader() {
		return shutOutCargoHeader;
	}

	public void setShutOutCargoHeader(ShutOutCargoHeaderEBean shutOutCargoHeader) {
		this.shutOutCargoHeader = shutOutCargoHeader;
	}
	
}
