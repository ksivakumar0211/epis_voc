/*********************************************************************
*
* File Name:				CHLPCargoManningScaleHeaderEBean.java
* Date of Creation:		    16-MAY-2012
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
package model.chlp.master.cargomanscale;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.FilterJoinTable;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.chlp.master.cargooperation.CHLPCargoOperationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;
import model.view.CHLPCombDesigViewEBean;

@Entity
@Table(name="CHLP_MH_CARGO_MAN_SCAL_DTLS")
public class CHLPCargoManningScaleHeaderEBean implements IAuditEBean,
		Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5110264600482474549L;
	
	@Id  private String manning_scale_id;//PK
	
	private String manning_cargo_type;
//	private String datum;
	private String reliever;
	private String operation_cd;
	private String act_deact_flag;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	@Transient
	private String actDeactFlagDesc;
	
	@Transient private String operationDesc;	

	/* *****************************************
	 * Detail Part 
	 * *****************************************/	
	@OneToMany(mappedBy="manScaleHeader",cascade=CascadeType.ALL)
	private List<CHLPCargoManningScaleDetailEBean> manScaleDetail;
	
	/* *****************************************
	 * Detail Part 
	 * *****************************************/

	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)	
	@JoinColumn(name = "manning_cargo_type", insertable = false, updatable = false)
	private CargoEBean cargoEBean;

	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)	
	@JoinColumn(name = "operation_cd", referencedColumnName="operation_cd",insertable = false, updatable = false)
	private CHLPCargoOperationEBean operationEBean;
	
//	@NotFound(action = NotFoundAction.IGNORE)
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "reliever", referencedColumnName="sl_no",insertable = false, updatable = false)
//	private CHLPCombDesigViewEBean comboDesigEBean;
	
	@Transient private String cargoDesc;
	
	/**
	 * @return the manning_scale_id
	 */
	public String getManning_scale_id() {
		return manning_scale_id;
	}

	/**
	 * @param manning_scale_id the manning_scale_id to set
	 */
	public void setManning_scale_id(String manning_scale_id) {
		this.manning_scale_id = manning_scale_id;
	}

	/**
	 * @return the manning_cargo_type
	 */
	public String getManning_cargo_type() {
		return manning_cargo_type;
	}

	/**
	 * @param manning_cargo_type the manning_cargo_type to set
	 */
	public void setManning_cargo_type(String manning_cargo_type) {
		this.manning_cargo_type = manning_cargo_type;
	}

	/**
	 * @return the datum
	 */
//	public String getDatum() {
//		return datum;
//	}

	/**
	 * @param datum the datum to set
	 */
//	public void setDatum(String datum) {
//		this.datum = datum;
//	}

	/**
	 * @return the act_deact_flag
	 */
	public String getAct_deact_flag() {
		return act_deact_flag;
	}

	/**
	 * @return the reliever
	 */
	public String getReliever() {
		return reliever;
	}

	/**
	 * @param reliever the reliever to set
	 */
	public void setReliever(String reliever) {
		this.reliever = reliever;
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
	 * @return the operationDesc
	 */
	public String getOperationDesc() {
		if(this.operationEBean != null)
		return this.operationEBean.getOperation_desc();
		else
		return operationDesc;
	}

	/**
	 * @param operationDesc the operationDesc to set
	 */
	public void setOperationDesc(String operationDesc) {
		this.operationDesc = operationDesc;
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

	/**
	 * @return the manScaleDetail
	 */
	public List<CHLPCargoManningScaleDetailEBean> getManScaleDetail() {
		return manScaleDetail;
	}

	/**
	 * @param manScaleDetail the manScaleDetail to set
	 */
	public void setManScaleDetail(
			List<CHLPCargoManningScaleDetailEBean> manScaleDetail) {
		this.manScaleDetail = manScaleDetail;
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
	 * @return the operationEBean
	 */
	public CHLPCargoOperationEBean getOperationEBean() {
		return operationEBean;
	}

	/**
	 * @param operationEBean the operationEBean to set
	 */
	public void setOperationEBean(CHLPCargoOperationEBean operationEBean) {
		this.operationEBean = operationEBean;
	}

	/**
	 * @return the comboDesigEBean
	 */
//	public CHLPCombDesigViewEBean getComboDesigEBean() {
//		return comboDesigEBean;
//	}
//
//	/**
//	 * @param comboDesigEBean the comboDesigEBean to set
//	 */
//	public void setComboDesigEBean(CHLPCombDesigViewEBean comboDesigEBean) {
//		this.comboDesigEBean = comboDesigEBean;
//	}
	
}
