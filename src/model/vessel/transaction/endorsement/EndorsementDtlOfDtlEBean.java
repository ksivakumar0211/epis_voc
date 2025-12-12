package model.vessel.transaction.endorsement;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.pilot.PilotEBean;
import model.vessel.master.port.PortEBean;
import model.vessel.transaction.servicePlan.TugEBean;


@Entity
@IdClass(EndorsementDtlOfDtlPK.class)
@Table(name = "VS_TDOFD_SERVICE_ACTUAL")
public class EndorsementDtlOfDtlEBean implements Serializable,IAuditEBean {
    private static final long serialVersionUID = 1L;
   
   
    @Id
    private String calinv_vcn;
    @Id
    private String actual_serv_id;
    @Id
    private String actual_serv_amendment_no;
    @Id
    private String serv_actual_sl;
 
    
    
    private String   pilot_cd, qty, tug_barge_vessel_no, uom_cd;
    
    @Transient
    private String pilot_name;
    
    @Transient
    private  String sl_no;
    @Transient
    private String isModified;
    @Transient
    private String tug_nm;
    
    @Transient
    private String tug_barge_type;
    
    @Transient
    private String isDeletable;
    
   
    String created_by;
  	@Temporal(TemporalType.TIMESTAMP)
  	private Date created_on;
  	String modified_by;
  	@Temporal(TemporalType.TIMESTAMP)
  	private Date modified_on;
  	
  	
  	
  	
  	
  	@ManyToOne
	@JoinColumns(
		{
		 @JoinColumn(name="calinv_vcn",referencedColumnName="calinv_vcn",insertable=false, updatable=false),
		 @JoinColumn(name="actual_serv_id",referencedColumnName="actual_serv_id",insertable=false, updatable=false),
		 @JoinColumn(name="actual_serv_amendment_no",referencedColumnName="actual_serv_amendment_no",insertable=false, updatable=false)
		}
	)
	private EndorsementDtailEBean endorsementDtailEBean;
  	
  	
  	
  	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "pilot_cd",referencedColumnName="pilot_cd", insertable = false, updatable = false)
	private PilotEBean pilotEBean;
  	
  	
	
  	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "tug_barge_vessel_no",referencedColumnName="tug_cd", insertable = false, updatable = false)
	private TugEBean tugEBean;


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

	public String getCalinv_vcn() {
		return calinv_vcn;
	}

	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}

	

	public String getActual_serv_id() {
		return actual_serv_id;
	}

	public void setActual_serv_id(String actual_serv_id) {
		this.actual_serv_id = actual_serv_id;
	}

	public String getActual_serv_amendment_no() {
		return actual_serv_amendment_no;
	}

	public void setActual_serv_amendment_no(String actual_serv_amendment_no) {
		this.actual_serv_amendment_no = actual_serv_amendment_no;
	}

	public String getServ_actual_sl() {
		return serv_actual_sl;
	}

	public void setServ_actual_sl(String serv_actual_sl) {
		this.serv_actual_sl = serv_actual_sl;
	}

	public TugEBean getTugEBean() {
		return tugEBean;
	}

	public void setTugEBean(TugEBean tugEBean) {
		this.tugEBean = tugEBean;
	}

	public String getPilot_cd() {
		return pilot_cd;
	}

	public void setPilot_cd(String pilot_cd) {
		this.pilot_cd = pilot_cd;
	}

	public String getQty() {
		return qty;
	}

	public void setQty(String qty) {
		this.qty = qty;
	}

	public String getTug_barge_vessel_no() {
		return tug_barge_vessel_no;
	}

	public void setTug_barge_vessel_no(String tug_barge_vessel_no) {
		this.tug_barge_vessel_no = tug_barge_vessel_no;
	}

	public String getUom_cd() {
		return uom_cd;
	}

	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}

	
	public EndorsementDtailEBean getEndorsementDtailEBean() {
		return endorsementDtailEBean;
	}

	public void setEndorsementDtailEBean(EndorsementDtailEBean endorsementDtailEBean) {
		this.endorsementDtailEBean = endorsementDtailEBean;
	}

	public String getPilot_name() {
		
		if (this.pilotEBean != null)
		{
			return this.pilotEBean.getPilot_nm();
		}
		
		return pilot_name;
	}

	public void setPilot_name(String pilot_name) {
		this.pilot_name = pilot_name;
	}

	public PilotEBean getPilotEBean() {
		return pilotEBean;
	}

	public void setPilotEBean(PilotEBean pilotEBean) {
		this.pilotEBean = pilotEBean;
	}

	public String getSl_no() {
		return sl_no;
	}

	public void setSl_no(String sl_no) {
		this.sl_no = sl_no;
	}

	public String getIsModified() {
		return isModified;
	}

	public void setIsModified(String isModified) {
		this.isModified = isModified;
	}

	

	public void setTug_nm(String tug_nm) {
		this.tug_nm = tug_nm;
	}

	
	public String getTug_barge_type() {
		return tug_barge_type;
	}

	public void setTug_barge_type(String tug_barge_type) {
		this.tug_barge_type = tug_barge_type;
	}

	public String getIsDeletable() {
		return isDeletable;
	}

	public void setIsDeletable(String isDeletable) {
		this.isDeletable = isDeletable;
	}

	
	public String getTug_nm() {
		
		
		if (this.tugEBean != null)
		{
			return this.tugEBean.getTug_nm();
		}
		
		return tug_nm;
	}

	

	
	
	

}
