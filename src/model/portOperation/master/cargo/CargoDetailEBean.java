package model.portOperation.master.cargo;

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
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import model.util.IAuditEBean;
import model.vessel.master.uom.UOMEBean;


@Entity
@IdClass(CargoDetailPk.class)
@Table(name="VS_MD_CARGOMST")
public class CargoDetailEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String  cargo_cd;
	@Transient private String  cargo_name;
	
	@Id private String  cargo_uom;
	@Transient private String  cargo_uom_name;
	
	private String  conv_factor;
	
	private String  created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date  created_on;
	
	private String  modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date  modified_on;
	
	@ManyToOne
	@JoinColumn(name="cargo_cd",referencedColumnName="cargo_cd",insertable=false, updatable=false)
	private CargoEBean cargo;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "cargo_uom", referencedColumnName = "uom_cd",insertable=false, updatable=false)
    @ManyToOne
	private UOMEBean uom;

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getCargo_uom() {
		return cargo_uom;
	}

	public void setCargo_uom(String cargo_uom) {
		this.cargo_uom = cargo_uom;
	}

	public String getConv_factor() {
		return conv_factor;
	}

	public void setConv_factor(String conv_factor) {
		this.conv_factor = conv_factor;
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

	public String getCargo_name() {
		if(this.cargo != null)
			return this.cargo.getCargo_cd_desc();
		return cargo_name;
	}

	public void setCargo_name(String cargo_name) {
		this.cargo_name = cargo_name;
	}

	public String getCargo_uom_name() {
		if(this.uom != null)
			return this.uom.getUom_desc();
		return cargo_uom_name;
	}

	public void setCargo_uom_name(String cargo_uom_name) {
		this.cargo_uom_name = cargo_uom_name;
	}

	public CargoEBean getCargo() {
		return cargo;
	}

	public void setCargo(CargoEBean cargo) {
		this.cargo = cargo;
	}

	public UOMEBean getUom() {
		return uom;
	}

	public void setUom(UOMEBean uom) {
		this.uom = uom;
	}
	
}
