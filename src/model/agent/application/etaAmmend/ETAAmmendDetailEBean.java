package model.agent.application.etaAmmend;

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
@IdClass(ETAAmmendPK.class)
@Table(name="VS_TD_ETA_AMD") 
public class ETAAmmendDetailEBean implements IAuditEBean,Serializable {
private static final long serialVersionUID = 1L;
	
	@Id private String vessel_no,eta_amd_no;
	
	private String loc_cd_to;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date eta_amd  ;
	@Temporal(TemporalType.TIMESTAMP)
	private Date etd_amd  ; 
	
	
	private String created_by  ;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on	;
	
	private String modified_by  ;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on ;
	
	private String del_flag  ;
	private String remarks ;
	
	@Transient
	private String eta_amd_s, etd_amd_s, del_flag_s ;
	
	@ManyToOne
	@JoinColumns({@JoinColumn(name="vessel_no",referencedColumnName="vessel_no",insertable=false, updatable=false)
		        })
	
	private ETAAmmendEBean hdrBean;

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getEta_amd_no() {
		return eta_amd_no;
	}

	public void setEta_amd_no(String eta_amd_no) {
		this.eta_amd_no = eta_amd_no;
	}

	public String getLoc_cd_to() {
		return loc_cd_to;
	}

	public void setLoc_cd_to(String loc_cd_to) {
		this.loc_cd_to = loc_cd_to;
	}

	public Date getEta_amd() {
		return eta_amd;
	}

	public void setEta_amd(Date eta_amd) {
		this.eta_amd = eta_amd;
	}

	public Date getEtd_amd() {
		return etd_amd;
	}

	public void setEtd_amd(Date etd_amd) {
		this.etd_amd = etd_amd;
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

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getEta_amd_s() {
		eta_amd_s=ModelUtil.dateTimeYYYYToString(this.eta_amd);
		return eta_amd_s;
	}

	public void setEta_amd_s(String eta_amd_s) {
		this.eta_amd_s = eta_amd_s;
		this.eta_amd=ModelUtil.stringToDateTimeYYYY(eta_amd_s);
	}

	public String getEtd_amd_s() {
		etd_amd_s=ModelUtil.dateTimeYYYYToString(this.etd_amd);
		return etd_amd_s;
	}

	public void setEtd_amd_s(String etd_amd_s) {
		this.etd_amd_s = etd_amd_s;
		this.etd_amd=ModelUtil.stringToDateTimeYYYY(etd_amd_s);
	}

	public String getDel_flag_s() {
		return del_flag_s;
	}

	public void setDel_flag_s(String del_flag_s) {
		this.del_flag_s = del_flag_s;
	}

	public ETAAmmendEBean getHdrBean() {
		return hdrBean;
	}

	public void setHdrBean(ETAAmmendEBean hdrBean) {
		this.hdrBean = hdrBean;
	}
	
	
	
}