package model.vessel.transaction.lighterageOperation;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.pilot.PilotEBean;
import model.vessel.transaction.servicePlan.ServicePlanHdrEBean;

@Entity
@IdClass(LighterageOperationDetailPK.class)
@Table(name="VS_TD_SERVICE_LIGHTERAGE")
public class LighterageOperationDetailEBean  implements IAuditEBean,Serializable{

	
	private static final long serialVersionUID = 1L;
	@Id
	private String vessel_no;
	@Id
	private String sl_no;
	@Temporal(TemporalType.TIMESTAMP) 
	private Date operation_date;
	@Transient
	private String operation_date_s;
	private String pilot_cd;
	@Transient
	private String pilot_name;
	private String barge_vessel_no;
	@Transient
	private String barge_vessel_name;
	private String cargo_cd;
	@Transient
	private String cargo_desc;
	private String cargo_tonnage;
	private String del_flag;
	private String remarks;
	
		
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP) 
	private Date created_on;//Date
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP) 
	private Date modified_on;//Date
	
  	@ManyToOne
	@JoinColumn(name = "vessel_no", insertable = false, updatable = false)
	private LighterageOperationHeaderEBean lighterageOperationHeaderEBean;
  	
  	
  	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="cargo_cd",insertable=false,updatable=false)
	private CargoEBean cargoEBean;//cargo cd desc
  	
  	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="pilot_cd",insertable=false,updatable=false)
	private PilotEBean pilotEBean;//pilot_nm
  	
  	  	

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

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getSl_no() {
		return sl_no;
	}

	public void setSl_no(String sl_no) {
		this.sl_no = sl_no;
	}

	public Date getOperation_date() {
		return operation_date;
	}

	public void setOperation_date(Date operation_date) {
		this.operation_date = operation_date;
	}

	public String getOperation_date_s() {
		operation_date_s=ModelUtil.dateTimeYYYYToString(this.operation_date);
		return operation_date_s;
		
	}

	public void setOperation_date_s(String operation_date_s) {
		this.operation_date_s = operation_date_s;
		this.operation_date=ModelUtil.stringToDateTimeYYYY(operation_date_s);
	}

	public String getPilot_cd() {
		return pilot_cd;
	}

	public void setPilot_cd(String pilot_cd) {
		this.pilot_cd = pilot_cd;
	}

	public String getBarge_vessel_no() {
		return barge_vessel_no;
	}

	public void setBarge_vessel_no(String barge_vessel_no) {
		this.barge_vessel_no = barge_vessel_no;
	}

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getCargo_tonnage() {
		return cargo_tonnage;
	}

	public void setCargo_tonnage(String cargo_tonnage) {
		this.cargo_tonnage = cargo_tonnage;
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

	public String getPilot_name() {
		if(pilotEBean!=null)
			this.pilot_name=pilotEBean.getPilot_nm();
		
		return pilot_name;
	}

	public void setPilot_name(String pilot_name) {
		this.pilot_name = pilot_name;
	}

	public String getBarge_vessel_name() {
		return barge_vessel_name;
	}

	public void setBarge_vessel_name(String barge_vessel_name) {
		this.barge_vessel_name = barge_vessel_name;
	}

	public String getCargo_desc() {
		if(cargoEBean!=null)
			this.cargo_desc=cargoEBean.getCargo_cd_desc();
		return cargo_desc;
	}

	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}

	public LighterageOperationHeaderEBean getLighterageOperationHeaderEBean() {
		return lighterageOperationHeaderEBean;
	}

	public void setLighterageOperationHeaderEBean(
			LighterageOperationHeaderEBean lighterageOperationHeaderEBean) {
		this.lighterageOperationHeaderEBean = lighterageOperationHeaderEBean;
	}

	public CargoEBean getCargoEBean() {
		return cargoEBean;
	}

	public void setCargoEBean(CargoEBean cargoEBean) {
		this.cargoEBean = cargoEBean;
	}

	public PilotEBean getPilotEBean() {
		return pilotEBean;
	}

	public void setPilotEBean(PilotEBean pilotEBean) {
		this.pilotEBean = pilotEBean;
	}


	
	
	
}

