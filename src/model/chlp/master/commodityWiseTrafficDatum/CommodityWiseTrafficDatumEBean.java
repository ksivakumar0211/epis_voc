package model.chlp.master.commodityWiseTrafficDatum;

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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;

@Entity
@Table(name="CHLP_M_CARGO_TRAFFIC_DATUM")
public class CommodityWiseTrafficDatumEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String commodity_id; 			////PK Field.
	
	private String cargo_cd;
	@Transient 
	private String cargoDesc;		
	
	private String operation_type;
	@Transient
	private String operationTypeDesc;
	
	private String datum;
	private String act_deact_flag;
	@Transient
	private String actDeactFlagDesc;
	
	private String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String slab1,slab2,slab3;		//new Transient field added on 12.06.2013.
	
	///// Drop-down list.
	public String getActDeactFlagDesc() {
		if(this.act_deact_flag != null)
		{
			if(this.act_deact_flag.equals("N"))
				return "Yes";
			else 
				if(this.act_deact_flag.equals("Y"))
					return "No";
				else
					return "...";
		}		
		return actDeactFlagDesc;
	}
	public void setActDeactFlagDesc(String actDeactFlagDesc) {
		this.actDeactFlagDesc = actDeactFlagDesc;
	}
	
	public String getOperationTypeDesc() {
		if(this.operation_type != null)
		{
			if(this.operation_type.equals("S"))
				return "Sling";
			else 
				if(this.operation_type.equals("G"))
					return "Grab";
				else 
					if(this.operation_type.equals("B"))
						return "Bulk";
				else
					return "...";
		}		
		return operationTypeDesc;
	}
	public void setOperationTypeDesc(String operationTypeDesc) {
		this.operationTypeDesc = operationTypeDesc;
	}
	
	
	///// One-to-one mapping & the Get-set for the Transient fields.	
	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)	
	@JoinColumn(name = "cargo_cd", referencedColumnName="cargo_cd",insertable = false, updatable = false)
	private CargoEBean cargoEBean;
	
	public CargoEBean getCargoEBean() {
		return cargoEBean;
	}
	public void setCargoEBean(CargoEBean cargoEBean) {
		this.cargoEBean = cargoEBean;
	}
	public String getCargoDesc() {
		if (this.cargoEBean != null)
		{
			return this.cargoEBean.getCargo_cd_desc();
		}
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}
	
			
	
	// Getter-Setter methods for DB fields.
	public String getCommodity_id() {
		return commodity_id;
	}
	public void setCommodity_id(String commodity_id) {
		this.commodity_id = commodity_id;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getOperation_type() {
		return operation_type;
	}
	public void setOperation_type(String operation_type) {
		this.operation_type = operation_type;
	}
	public String getDatum() {
		return datum;
	}
	public void setDatum(String datum) {
		this.datum = datum;
	}
	public String getAct_deact_flag() {
		return act_deact_flag;
	}
	public void setAct_deact_flag(String act_deact_flag) {
		this.act_deact_flag = act_deact_flag;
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
	public String getSlab1() {
		return slab1;
	}
	public void setSlab1(String slab1) {
		this.slab1 = slab1;
	}
	public String getSlab2() {
		return slab2;
	}
	public void setSlab2(String slab2) {
		this.slab2 = slab2;
	}
	public String getSlab3() {
		return slab3;
	}
	public void setSlab3(String slab3) {
		this.slab3 = slab3;
	}
	
	

}
