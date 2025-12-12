/*********************************************************************
*
* File Name:				CHLPCommodityDatumEBean.java
* Date of Creation:		    28-JUN-2012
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
package model.chlp.master.datum;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.chlp.application.agentIndent.CHLPAgentIndentHeaderEBean;
import model.chlp.master.cargomanscale.CHLPCargoManningScaleHeaderEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;

@Entity
//@IdClass(CHLPCommodityDatumPK.class)
@Table(name="CHLP_M_CARGO_MANSCALE_DATUM")
public class CHLPCommodityDatumEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2976703581576280621L;
	
	@Id private String commodity_id;  /* PK */
	
	private String cargo_cd;
	private String name_of_commodity;
	private String datum;
	private String act_deact_flag;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

//	@ManyToOne
//	@JoinColumns({@JoinColumn(name="manning_scale_id",referencedColumnName="manning_scale_id",insertable=false, updatable=false)})
//	private CHLPCargoManningScaleHeaderEBean manScaleHeader;

	@NotFound(action = NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)	
	@JoinColumn(name = "cargo_cd", referencedColumnName="cargo_cd",insertable = false, updatable = false)
	private CargoEBean cargoEBean;
	
	@Transient
	private String actDeactFlagDesc;

	@Transient private String cargo_cd_desc;	
	
	// Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="commodity_id",referencedColumnName="commodity_id")
	@Transient private CHLPAgentIndentHeaderEBean agentIndentHeader;
	
	//Ayan Start
	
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
	 * @return the cargo_cd_desc
	 */
	public String getCargo_cd_desc() {
		if(this.cargoEBean != null)
			return this.cargoEBean.getCargo_cd_desc();			
		return cargo_cd_desc;
	}

	/**
	 * @param cargo_cd_desc the cargo_cd_desc to set
	 */
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}

	/**
	 * @return the commodity_id
	 */
	public String getCommodity_id() {
		return commodity_id;
	}

	/**
	 * @param commodity_id the commodity_id to set
	 */
	public void setCommodity_id(String commodity_id) {
		this.commodity_id = commodity_id;
	}

	/**
	 * @return the name_of_commodity
	 */
	public String getName_of_commodity() {
		return name_of_commodity;
	}

	/**
	 * @param name_of_commodity the name_of_commodity to set
	 */
	public void setName_of_commodity(String name_of_commodity) {
		this.name_of_commodity = name_of_commodity;
	}

	/**
	 * @return the datum
	 */
	public String getDatum() {
		return datum;
	}

	/**
	 * @param datum the datum to set
	 */
	public void setDatum(String datum) {
		this.datum = datum;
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

	public CHLPAgentIndentHeaderEBean getAgentIndentHeader() {
		return agentIndentHeader;
	}

	public void setAgentIndentHeader(CHLPAgentIndentHeaderEBean agentIndentHeader) {
		this.agentIndentHeader = agentIndentHeader;
	}

}
