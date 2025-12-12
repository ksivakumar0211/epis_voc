package model.portOperation.transaction.cargoAdmission;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_T_CARGO_ADMISION_TR")
public class CargoAdmissionEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String cargo_admision_doc_no; 
	
	private String ea_appl_no; 
	private String admission_qty; 
	private String uom; 
	private String package_cd; 
	private String position_id; 
	private String zone_id;
	private String sb_no;
	private String item_no;
	private String cargo_cd;
	private String from_loc;
	
	@Temporal(TemporalType.DATE)
	private Date ea_date;
	@Transient private String ea_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date admission_date;
	@Transient private String admission_date_s; 
	
	@Temporal(TemporalType.DATE)
	private Date sb_dt;
	@Transient private String sb_dt_s;
	
	private String status_flag; 
	@Transient private String statusFlagDesc; 
	
	private String activity_flag; 
	@Transient private String activityFlagDesc; 
	
	private String closure_flag; 
	@Transient private String closureFlagDesc; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String modified_by;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "position_id", insertable = false, updatable = false)
	private StorePositionVw133EBean storePosVw133EBean;
	
	@Transient private String positionDesc;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumns(
			  {
			 	@JoinColumn(name="ea_appl_no",referencedColumnName="ia_ea_no",insertable=false, updatable=false),
			 	@JoinColumn(name="item_no",referencedColumnName="item_no",insertable=false, updatable=false)
			  }
			)
	private IaEaVw131EBean iaEaVw131EBean;
	
	@Transient private String cargoDesc;
	
	@Transient private String uomDesc;
	
	@Transient private String packageDesc;
	
	public String getCargo_admision_doc_no() {
		return cargo_admision_doc_no;
	}
	public void setCargo_admision_doc_no(String cargo_admision_doc_no) {
		this.cargo_admision_doc_no = cargo_admision_doc_no;
	}
	public String getEa_appl_no() {
		return ea_appl_no;
	}
	public void setEa_appl_no(String ea_appl_no) {
		this.ea_appl_no = ea_appl_no;
	}
	public String getAdmission_qty() {
		return admission_qty;
	}
	public void setAdmission_qty(String admission_qty) {
		this.admission_qty = admission_qty;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getPackage_cd() {
		return package_cd;
	}
	public void setPackage_cd(String package_cd) {
		this.package_cd = package_cd;
	}
	public String getPosition_id() {
		return position_id;
	}
	public void setPosition_id(String position_id) {
		this.position_id = position_id;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public Date getEa_date() {
		return ea_date;
	}
	public void setEa_date(Date ea_date) {
		this.ea_date = ea_date;
	}
	public String getEa_date_s() {
		ea_date_s=ModelUtil.dateToString(this.ea_date);
		return ea_date_s;
	}
	public void setEa_date_s(String ea_date_s) {
		this.ea_date_s = ea_date_s;
		this.ea_date=ModelUtil.stringToDate(ea_date_s);
	}
	
	
	public String getFrom_loc() {
		return from_loc;
	}
	public void setFrom_loc(String from_loc) {
		this.from_loc = from_loc;
	}
	public Date getAdmission_date() {
		return admission_date;
	}
	public void setAdmission_date(Date admission_date) {
		this.admission_date = admission_date;
	}
	public String getAdmission_date_s() {
		admission_date_s=ModelUtil.dateToString(this.admission_date);
		return admission_date_s;
	}
	public void setAdmission_date_s(String admission_date_s) {
		this.admission_date_s = admission_date_s;
		this.admission_date=ModelUtil.stringToDate(admission_date_s);
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getStatusFlagDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("S"))
				return "Submit";
					else
						return "...";
		}
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	public String getActivity_flag() {
		return activity_flag;
	}
	public void setActivity_flag(String activity_flag) {
		this.activity_flag = activity_flag;
	}
	public String getActivityFlagDesc() {
		return activityFlagDesc;
	}
	public void setActivityFlagDesc(String activityFlagDesc) {
		this.activityFlagDesc = activityFlagDesc;
	}
	public String getClosure_flag() {
		return closure_flag;
	}
	public void setClosure_flag(String closure_flag) {
		this.closure_flag = closure_flag;
	}
	public String getClosureFlagDesc() {
		return closureFlagDesc;
	}
	public void setClosureFlagDesc(String closureFlagDesc) {
		this.closureFlagDesc = closureFlagDesc;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public String getUomDesc() {
		if (this.iaEaVw131EBean != null)
		{
			return this.iaEaVw131EBean.getUom_desc();
		}
		return uomDesc;
	}
	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}
	public String getPackageDesc() {
		if (this.iaEaVw131EBean != null)
		{
			return this.iaEaVw131EBean.getPackage_desc();
		}
		return packageDesc;
	}
	public void setPackageDesc(String packageDesc) {
		this.packageDesc = packageDesc;
	}
	public StorePositionVw133EBean getStorePosVw133EBean() {
		return storePosVw133EBean;
	}
	public void setStorePosVw133EBean(StorePositionVw133EBean storePosVw133EBean) {
		this.storePosVw133EBean = storePosVw133EBean;
	}
	public String getPositionDesc() {
		if (this.storePosVw133EBean != null)
		{
			return this.storePosVw133EBean.getWarehouse_desc();
		}
		return positionDesc;
	}
	public void setPositionDesc(String positionDesc) {
		this.positionDesc = positionDesc;
	}
	public String getSb_no() {
		return sb_no;
	}
	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}
	public Date getSb_dt() {
		return sb_dt;
	}
	public void setSb_dt(Date sb_dt) {
		this.sb_dt = sb_dt;
	}
	public String getSb_dt_s() {
		sb_dt_s=ModelUtil.dateToString(this.sb_dt);
		return sb_dt_s;
	}
	public void setSb_dt_s(String sb_dt_s) {
		this.sb_dt_s = sb_dt_s;
		this.sb_dt=ModelUtil.stringToDate(sb_dt_s);
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public IaEaVw131EBean getIaEaVw131EBean() {
		return iaEaVw131EBean;
	}
	public void setIaEaVw131EBean(IaEaVw131EBean iaEaVw131EBean) {
		this.iaEaVw131EBean = iaEaVw131EBean;
	}
	public String getCargoDesc() {
		if (this.iaEaVw131EBean != null)
		{
			return this.iaEaVw131EBean.getDescription_of_goods();
		}
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}
	
	
	
	
	
	

}
