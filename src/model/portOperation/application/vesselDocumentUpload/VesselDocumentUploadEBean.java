package model.portOperation.application.vesselDocumentUpload;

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
import model.util.ModelUtil;

@Entity
@Table(name="VS_T_VESSEL_DOCUMENT") 
public class VesselDocumentUploadEBean implements IAuditEBean, Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id
	private String tran_no;//PK   
	
	@Temporal(TemporalType.DATE)
	private Date upload_date;
	
	@Transient
	private String upload_date_s;
	
	private String vessel_no;    
	private String srl_no;    
	private String calinv_vcn;    
	private String vsl_name;    
	private String document_ref_no;    
	private String service;    
	private String request_id_cfs_no;    
	private String document_type; 
	
	private String status;
	
	//Status Flag for New/Verified& Confirmed by Operational Department/Verified by Finance Department
		@Transient
		private String statusDesc;
	    
	
	
	@Transient private String uploadDocumentPath_msg;
	@Transient private File uploadDocumentPath;//The actual file:auto populated
	@Transient private String uploadDocumentPathContentType; //The content type of the file:auto populated
	@Transient private String uploadDocumentPathFileName; //The uploaded file name:auto populated	
    String upload_document_path;
	
	private String remarks;    
    
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;//Date
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;//Date
	
	
	
	
	
		public String getTran_no() {
		return tran_no;
	}
	public void setTran_no(String tran_no) {
		this.tran_no = tran_no;
	}
	public Date getUpload_date() {
		return upload_date;
	}
	public void setUpload_date(Date upload_date) {
		this.upload_date = upload_date;
	}
	public String getUpload_date_s() {
		return ModelUtil.dateYYYYToString(this.upload_date);
	}
	public void setUpload_date_s(String upload_date_s) {
		this.upload_date = ModelUtil.stringToDateYYYY(upload_date_s);
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getSrl_no() {
		return srl_no;
	}
	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
	}
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getVsl_name() {
		return vsl_name;
	}
	public void setVsl_name(String vsl_name) {
		this.vsl_name = vsl_name;
	}
	public String getDocument_ref_no() {
		return document_ref_no;
	}
	public void setDocument_ref_no(String document_ref_no) {
		this.document_ref_no = document_ref_no;
	}
	public String getService() {
		return service;
	}
	public void setService(String service) {
		this.service = service;
	}
	public String getRequest_id_cfs_no() {
		return request_id_cfs_no;
	}
	public void setRequest_id_cfs_no(String request_id_cfs_no) {
		this.request_id_cfs_no = request_id_cfs_no;
	}
	public String getDocument_type() {
		return document_type;
	}
	public void setDocument_type(String document_type) {
		this.document_type = document_type;
	}
	public String getUploadDocumentPath_msg() {
		return uploadDocumentPath_msg;
	}
	public void setUploadDocumentPath_msg(String uploadDocumentPath_msg) {
		this.uploadDocumentPath_msg = uploadDocumentPath_msg;
	}
	public File getUploadDocumentPath() {
		return uploadDocumentPath;
	}
	public void setUploadDocumentPath(File uploadDocumentPath) {
		this.uploadDocumentPath = uploadDocumentPath;
	}
	public String getUploadDocumentPathContentType() {
		return uploadDocumentPathContentType;
	}
	public void setUploadDocumentPathContentType(
			String uploadDocumentPathContentType) {
		this.uploadDocumentPathContentType = uploadDocumentPathContentType;
	}
	public String getUploadDocumentPathFileName() {
		return uploadDocumentPathFileName;
	}
	public void setUploadDocumentPathFileName(String uploadDocumentPathFileName) {
		this.uploadDocumentPathFileName = uploadDocumentPathFileName;
	}
	public String getUpload_document_path() {
		return upload_document_path;
	}
	public void setUpload_document_path(String upload_document_path) {
		this.upload_document_path = upload_document_path;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getStatusDesc() {
		
		if(this.status != null)
		{
			if(this.status.equals("N")) {
				
				return "New";
			}
			else
				if(this.status.equals("C")) {
					
					return "Verified & Confirmed by Operational Department";
				}
				else
					if(this.status.equals("V")) {
						
						return "Verified by Finance Department";
					}
					else
					    return "...";
		}
		return statusDesc;
	}
	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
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
	
	
	

}
