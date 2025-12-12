/*********************************************************************
*
* File Name:				CHLPCargoOperationEBean.java
* Date of Creation:		    23-AUG-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/
package model.chlp.master.cargooperation;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
//import javax.persistence.FetchType;
import javax.persistence.Id;
//import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
//import javax.persistence.OneToOne;
import javax.persistence.CascadeType;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

//import org.hibernate.annotations.NotFound;
//import org.hibernate.annotations.NotFoundAction;

import model.chlp.master.advanceLevy.AdvanceLevyEBean;
import model.chlp.master.cargomanscale.CHLPCargoManningScaleHeaderEBean;
import model.chlp.transaction.advanceLevyCharge.AdvanceLevyChargeEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;

@Entity
//@IdClass(CHLPCargoOperationPK.class)
@Table(name="CHLP_M_CARGO_OP_TYPE")
public class CHLPCargoOperationEBean implements IAuditEBean, Serializable {
		
	/**
	 * 
	 */
	private static final long serialVersionUID = 4955514268663638330L;
	
	@Id  private String operation_cd; /* PK */
	
	private String cargo_cd;
	private String operation_desc;
	private String act_deact_flag;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String dust_ind;

	@Transient
	private String actDeactFlagDesc;
	
//	@NotFound(action = NotFoundAction.IGNORE)
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "cargo_cd", referencedColumnName="cargo_cd",insertable = false, updatable = false)
	@ManyToOne
	@JoinColumns({@JoinColumn(name="cargo_cd",referencedColumnName="cargo_cd",insertable=false, updatable=false)})	
	private CargoEBean cargoEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "operation_cd")
	@Transient private CHLPCargoManningScaleHeaderEBean manHeaderEBean;	
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "operation_cd")
	@Transient private AdvanceLevyEBean advLevy;	
	
	/* Achintya Start - 28092012 
	 * Reason: For (1:1) Mapping with AdvanceLevyChargeEBean */
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "operation_cd")
	@Transient private AdvanceLevyChargeEBean advanceLevyChargeEBean;
	/* Achintya End - 28092012 */
	
	@Transient private String cargoDesc;
	
	/**
	 * @return the cargo_cd
	 */
	public String getCargo_cd() {
		return cargo_cd;
	}

	/**
	 * @param cargo_cd the cargo_cd to set
	 */
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}	
	
	/**
	 * @return the cargoDesc
	 */
	public String getCargoDesc() {
		if(this.cargoEBean != null)
		return this.cargoEBean.getCargo_cd_desc();
		else
		return cargoDesc;
	}

	/**
	 * @param cargoDesc the cargoDesc to set
	 */
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}

	/**
	 * @return the operation_cd
	 */
	public String getOperation_cd() {
		return operation_cd;
	}

	/**
	 * @param operation_cd the operation_cd to set
	 */
	public void setOperation_cd(String operation_cd) {
		this.operation_cd = operation_cd;
	}

	/**
	 * @return the operation_desc
	 */
	public String getOperation_desc() {
		return operation_desc;
	}

	/**
	 * @param operation_desc the operation_desc to set
	 */
	public void setOperation_desc(String operation_desc) {
		this.operation_desc = operation_desc;
	}

	/**
	 * @return the act_deact_flag
	 */
	public String getAct_deact_flag() {
		return act_deact_flag;
	}

	/**
	 * @param act_deact_flag the act_deact_flag to set
	 */
	public void setAct_deact_flag(String act_deact_flag) {
		this.act_deact_flag = act_deact_flag;
	}

	/**
	 * @return the actDeactFlagDesc
	 */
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

	/**
	 * @param actDeactFlagDesc the actDeactFlagDesc to set
	 */
	public void setActDeactFlagDesc(String actDeactFlagDesc) {
		this.actDeactFlagDesc = actDeactFlagDesc;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getCreated_by()
	 */
	@Override
	public String getCreated_by() {
		// TODO Auto-generated method stub
		return created_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setCreated_by(java.lang.String)
	 */
	@Override
	public void setCreated_by(String created_by) {
		// TODO Auto-generated method stub
		this.created_by = created_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getModified_by()
	 */
	@Override
	public String getModified_by() {
		// TODO Auto-generated method stub
		return modified_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setModified_by(java.lang.String)
	 */
	@Override
	public void setModified_by(String modified_by) {
		// TODO Auto-generated method stub
		this.modified_by = modified_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getCreated_on()
	 */
	@Override
	public Date getCreated_on() {
		// TODO Auto-generated method stub
		return created_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setCreated_on(java.util.Date)
	 */
	@Override
	public void setCreated_on(Date created_on) {
		// TODO Auto-generated method stub
		this.created_on = created_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getModified_on()
	 */
	@Override
	public Date getModified_on() {
		// TODO Auto-generated method stub
		return modified_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setModified_on(java.util.Date)
	 */
	@Override
	public void setModified_on(Date modified_on) {
		// TODO Auto-generated method stub
		this.modified_on = modified_on;
	}

	public String getDust_ind() {
		return dust_ind;
	}

	public void setDust_ind(String dust_ind) {
		this.dust_ind = dust_ind;
	}

	/**
	 * @return the cargoEBean
	 */
	public CargoEBean getCargoEBean() {
		return cargoEBean;
	}

	/**
	 * @param cargoEBean the cargoEBean to set
	 */
	public void setCargoEBean(CargoEBean cargoEBean) {
		this.cargoEBean = cargoEBean;
	}

	/**
	 * @return the manHeaderEBean
	 */
	public CHLPCargoManningScaleHeaderEBean getManHeaderEBean() {
		return manHeaderEBean;
	}

	/**
	 * @param manHeaderEBean the manHeaderEBean to set
	 */
	public void setManHeaderEBean(CHLPCargoManningScaleHeaderEBean manHeaderEBean) {
		this.manHeaderEBean = manHeaderEBean;
	}

	public AdvanceLevyEBean getAdvLevy() {
		return advLevy;
	}

	public void setAdvLevy(AdvanceLevyEBean advLevy) {
		this.advLevy = advLevy;
	}

	public AdvanceLevyChargeEBean getAdvanceLevyChargeEBean() {
		return advanceLevyChargeEBean;
	}

	public void setAdvanceLevyChargeEBean(
			AdvanceLevyChargeEBean advanceLevyChargeEBean) {
		this.advanceLevyChargeEBean = advanceLevyChargeEBean;
	}

	
}
