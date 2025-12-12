package model.portOperation.transaction.permitIssue;

import java.io.File;
import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;


@Entity
@Table(name="PO_T_PHOTO_PASS_ISSUE_TR")
public class PhotoPassEBean implements IAuditEBean ,Serializable {
	
	private static final long serialVersionUID = 1L;
	

	@Id private String issue_number;
	
	@Temporal(TemporalType.TIMESTAMP) private Date issue_date;//Date
	@Transient private String issue_date_s;
	
	private String reference_doc_number;
	private String application_number;
	
	@Temporal(TemporalType.TIMESTAMP) private Date application_date;//Date
	@Transient private String application_date_s;
		
	private String pass_type;
	private String card_number;
	private String photo_path;
	private String photo_file_name;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP) private Date created_on;//Date
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP) private Date modified_on;//Date
	
	@Transient private String picPath_msg;
	@Transient private File picPath;
	@Transient private String picPathContentType;
	@Transient private String picPathFileName;
	@Transient private String picPath_file;
	
	//Transient Getter Setters Start
	public String getPicPath_msg() {
		return picPath_msg;
	}
	public void setPicPath_msg(String picPath_msg) {
		this.picPath_msg = picPath_msg;
	}
	public File getPicPath() {
		return picPath;
	}
	public void setPicPath(File picPath) {
		this.picPath = picPath;
	}
	public String getPicPathContentType() {
		return picPathContentType;
	}
	public void setPicPathContentType(String picPathContentType) {
		this.picPathContentType = picPathContentType;
	}
	public String getPicPathFileName() {
		return picPathFileName;
	}
	public void setPicPathFileName(String picPathFileName) {
		this.picPathFileName = picPathFileName;
	}
	public String getPicPath_file() {
		return picPath_file;
	}
	public void setPicPath_file(String picPath_file) {
		this.picPath_file = picPath_file;
	}
	
	//Transient Getter Setters End
	
	//Getter Setters Start
	
	
	public String getIssue_number() {
		return issue_number;
	}
	public void setIssue_number(String issue_number) {
		this.issue_number = issue_number;
	}
	public Date getIssue_date() {
		return issue_date;
	}
	public void setIssue_date(Date issue_date) {
		this.issue_date = issue_date;
	}
	public String getIssue_date_s() {
		return issue_date_s;
	}
	public void setIssue_date_s(String issue_date_s) {
		this.issue_date_s = issue_date_s;
	}
	public String getReference_doc_number() {
		return reference_doc_number;
	}
	public void setReference_doc_number(String reference_doc_number) {
		this.reference_doc_number = reference_doc_number;
	}
	public String getApplication_number() {
		return application_number;
	}
	public void setApplication_number(String application_number) {
		this.application_number = application_number;
	}
	public Date getApplication_date() {
		return application_date;
	}
	public void setApplication_date(Date application_date) {
		this.application_date = application_date;
	}
	public String getApplication_date_s() {
		return application_date_s;
	}
	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
	}
	public String getPass_type() {
		return pass_type;
	}
	public void setPass_type(String pass_type) {
		this.pass_type = pass_type;
	}
	public String getCard_number() {
		return card_number;
	}
	public void setCard_number(String card_number) {
		this.card_number = card_number;
	}
	public String getPhoto_path() {
		return photo_path;
	}
	public void setPhoto_path(String photo_path) {
		this.photo_path = photo_path;
	}
	public String getPhoto_file_name() {
		return photo_file_name;
	}
	public void setPhoto_file_name(String photo_file_name) {
		this.photo_file_name = photo_file_name;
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
	
	//Getter Setters End

}
