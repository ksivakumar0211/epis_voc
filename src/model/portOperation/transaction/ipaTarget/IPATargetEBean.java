package model.portOperation.transaction.ipaTarget;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.util.IAuditEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;


@Entity
@Table(name="PO_T_MIN_TARG")
public class IPATargetEBean  implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;		

	@Id private String target_id; 			
	
	/* Commented by Soumita as these fields exists no more */
	
	/*private String target_year; 
	
	@Temporal(TemporalType.DATE)
	private Date target_frm_dt;
	//	FOR NON - DB Field
	@Transient String target_frm_dt_s;
	
	@Temporal(TemporalType.DATE)
	private Date target_to_dt;
	//	FOR NON - DB Field
	@Transient String target_to_dt_s;
	
	
	private String principle_comm_id; 
	private String cargo_cd; 	
	private String quantity;*/ 
	
	/* Commenting Ends */
	
	/* Added by Soumita---new fields in DB */
	private String target_year;
	private String target_month_id;
	private String target_month;
	private String cargo_type_cd;
	private String quantity;
	/* Adding Ends- Soumita */
	
	private String created_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_type_cd", insertable = false, updatable = false)
	private POScargoTypeEBean posCargoTypeEBean;
	
	/****************Date Field - String TypeCast**************************/
	
	/* Commented by Soumita as these fields exists no more */
	
	/*public String getTarget_frm_dt_s() {
		return ModelUtil.dateYYYYToString(this.target_frm_dt);		
	}

	public void setTarget_frm_dt_s(String target_frm_dt_s) {
		this.target_frm_dt=ModelUtil.stringToDateYYYY(target_frm_dt_s);	
		this.target_frm_dt_s = target_frm_dt_s;
	}
	
	public String getTarget_to_dt_s() {
		return ModelUtil.dateYYYYToString(this.target_to_dt);		
	}

	public void setTarget_to_dt_s(String target_to_dt_s) {
		this.target_to_dt=ModelUtil.stringToDateYYYY(target_to_dt_s);	
		this.target_to_dt_s = target_to_dt_s;
	}*/
	/* Commenting Ends */
	/****************Date Field - String TypeCast**************************/
	
	
	//Getter and Setter Methods
	public String getTarget_id() {
		return target_id;
	}
	public void setTarget_id(String target_id) {
		this.target_id = target_id;
	}
	
	/* Commented by Soumita as these fields exists no more */
	
	/*public String getTarget_year() {
		return target_year;
	}
	public void setTarget_year(String target_year) {
		this.target_year = target_year;
	}
	public Date getTarget_frm_dt() {
		return target_frm_dt;
	}
	public void setTarget_frm_dt(Date target_frm_dt) {
		this.target_frm_dt = target_frm_dt;
	}
	
	public Date getTarget_to_dt() {
		return target_to_dt;
	}
	public void setTarget_to_dt(Date target_to_dt) {
		this.target_to_dt = target_to_dt;
	}
	
	public String getPrinciple_comm_id() {
		return principle_comm_id;
	}
	public void setPrinciple_comm_id(String principle_comm_id) {
		this.principle_comm_id = principle_comm_id;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}*/

	/* Commenting Ends */

	/* Getter-Setter of new DB fields added by Soumita */
	
	public String getTarget_year() {
		return target_year;
	}
	public void setTarget_year(String target_year) {
		this.target_year = target_year;
	}
	public String getTarget_month_id() {
		return target_month_id;
	}
	public void setTarget_month_id(String target_month_id) {
		this.target_month_id = target_month_id;
	}
	public String getTarget_month() {
		return target_month;
	}
	public void setTarget_month(String target_month) {
		this.target_month = target_month;
	}
	public String getCargo_type_cd() {
		return cargo_type_cd;
	}
	public void setCargo_type_cd(String cargo_type_cd) {
		this.cargo_type_cd = cargo_type_cd;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	/* Soumita Adding Ends */
	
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
	
	@Transient
	private String targetMonthDesc;

	public String getTargetMonthDesc() {
		return targetMonthDesc;
	}
	public void setTargetMonthDesc(String targetMonthDesc) {
		this.targetMonthDesc = targetMonthDesc;
	}
	
	
	@Transient
	private String cargoTypeDesc;

	public String getCargoTypeDesc() {
		if (this.posCargoTypeEBean != null)
		{
			return this.posCargoTypeEBean.getCargo_type_desc();
		}
		return cargoTypeDesc;
	}
	public void setCargoTypeDesc(String cargoTypeDesc) {
		this.cargoTypeDesc = cargoTypeDesc;
	}
	public POScargoTypeEBean getPosCargoTypeEBean() {
		return posCargoTypeEBean;
	}
	public void setPosCargoTypeEBean(POScargoTypeEBean posCargoTypeEBean) {
		this.posCargoTypeEBean = posCargoTypeEBean;
	}
	
	

}
