/*********************************************************************
*
* File Name:				CHLPCargoManningScaleDetailEBean.java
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

//import model.chlp.master.designation.CHLPDesignationEBean;
import model.chlp.master.designation.CHLPDesignationVWEBean;
import model.util.IAuditEBean;

@Entity
@IdClass(CHLPCargoManningScaleDetailPK.class)
@Table(name="CHLP_MD_CARGO_MAN_SCAL_DTLS")
public class CHLPCargoManningScaleDetailEBean implements IAuditEBean,
		Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8042105747348827165L;
	
	@Id private String manning_scale_id, designation_id, board_shore_tag;  /* Composite PK */

	@Transient
	private String designation_name;
	
	private String min_strength;
	private String max_strength;
	//private String gang_no_wise_strength;
	private String act_deact_flag;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	@Transient
	private String actDeactFlagDesc;	
	
	@Transient
	private String boardShoreTagDesc;
	
	private String formula;
	private String emp_strength;
	private String per;
	private String description;
	
	@Transient
	private String formulaDesc;	
	
	@Transient
	private String descType;		

	/* *****************************************
	 * Header Part 
	 * *****************************************/		
	@ManyToOne
	@JoinColumns({@JoinColumn(name="manning_scale_id",referencedColumnName="manning_scale_id",insertable=false, updatable=false)})
	private CHLPCargoManningScaleHeaderEBean manScaleHeader;
	
	/* *****************************************
	 * Header Part 
	 * *****************************************/		

//	@ManyToOne
//	@JoinColumns({@JoinColumn(name="designation_id",referencedColumnName="designation_id",insertable=false, updatable=false)})
//    private CHLPDesignationEBean  desigantionEBean;

	//LOV for VCN
	@ManyToOne
	@JoinColumns({@JoinColumn(name="designation_id",referencedColumnName="designation_id",insertable=false, updatable=false)})
	private CHLPDesignationVWEBean designationVWEBean;
	
	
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
	 * @return the designation_id
	 */
	public String getDesignation_id() {
		return designation_id;
	}

	/**
	 * @param designation_id the designation_id to set
	 */
	public void setDesignation_id(String designation_id) {
		this.designation_id = designation_id;
	}

	/**
	 * @return the board_shore_tag
	 */
	public String getBoard_shore_tag() {
		return board_shore_tag;
	}

	/**
	 * @param board_shore_tag the board_shore_tag to set
	 */
	public void setBoard_shore_tag(String board_shore_tag) {
		this.board_shore_tag = board_shore_tag;
	}

	/**
	 * @return the designation_name
	 */
	public String getDesignation_name() {
		if(this.designationVWEBean != null)
		return this.designationVWEBean.getDesignation_name();
		else		
		return designation_name;
	}

	/**
	 * @param designation_name the designation_name to set
	 */
	public void setDesignation_name(String designation_name) {
		this.designation_name = designation_name;
	}

	/**
	 * @return the min_strength
	 */
	public String getMin_strength() {
		return min_strength;
	}

	/**
	 * @param min_strength the min_strength to set
	 */
	public void setMin_strength(String min_strength) {
		this.min_strength = min_strength;
	}

	/**
	 * @return the max_strength
	 */
	public String getMax_strength() {
		return max_strength;
	}

	/**
	 * @param max_strength the max_strength to set
	 */
	public void setMax_strength(String max_strength) {
		this.max_strength = max_strength;
	}

	/**
	 * @return the gang_no_wise_strength
	 */
//	public String getGang_no_wise_strength() {
//		return gang_no_wise_strength;
//	}

	/**
	 * @param gang_no_wise_strength the gang_no_wise_strength to set
	 */
//	public void setGang_no_wise_strength(String gang_no_wise_strength) {
//		this.gang_no_wise_strength = gang_no_wise_strength;
//	}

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

	/**
	 * @return the boardShoreTagDesc
	 */
	public String getBoardShoreTagDesc() {
		
		if(this.board_shore_tag != null)
		{
			if(this.board_shore_tag.equals("N"))
				return "On Board";
			else 
				if(this.board_shore_tag.equals("S"))
					return "On Shore";
				else
					return "...";
		}
		
		return boardShoreTagDesc;
	}

	/**
	 * @param boardShoreTagDesc the boardShoreTagDesc to set
	 */
	public void setBoardShoreTagDesc(String boardShoreTagDesc) {
		this.boardShoreTagDesc = boardShoreTagDesc;
	}

	/**
	 * @return the manScaleHeader
	 */
	public CHLPCargoManningScaleHeaderEBean getManScaleHeader() {
		return manScaleHeader;
	}

	/**
	 * @param manScaleHeader the manScaleHeader to set
	 */
	public void setManScaleHeader(CHLPCargoManningScaleHeaderEBean manScaleHeader) {
		this.manScaleHeader = manScaleHeader;
	}

	/**
	 * @return the desigantionEBean
	 */
//	public CHLPDesignationEBean getDesigantionEBean() {
//		return desigantionEBean;
//	}

	/**
	 * @param desigantionEBean the desigantionEBean to set
	 */
//	public void setDesigantionEBean(CHLPDesignationEBean desigantionEBean) {
//		this.desigantionEBean = desigantionEBean;
//	}
	
	/**
	 * @return the designationVWEBean
	 */
	public CHLPDesignationVWEBean getDesignationVWEBean() {
		return designationVWEBean;
	}

	/**
	 * @param designationVWEBean the designationVWEBean to set
	 */
	public void setDesignationVWEBean(CHLPDesignationVWEBean designationVWEBean) {
		this.designationVWEBean = designationVWEBean;
	}

	/**
	 * @return the formula
	 */
	public String getFormula() {
		return formula;
	}

	/**
	 * @param formula the formula to set
	 */
	public void setFormula(String formula) {
		this.formula = formula;
	}

	/**
	 * @return the formulaDesc
	 */
	public String getFormulaDesc() {	
		if(this.formula != null)
		{
			if(this.formula.equals("Y"))
				return "Yes";
			else 
				if(this.formula.equals("N"))
					return "No";
				else
					return "...";
		}		
		return formulaDesc;
	}

	/**
	 * @param formulaDesc the formulaDesc to set
	 */
	public void setFormulaDesc(String formulaDesc) {
		this.formulaDesc = formulaDesc;
	}

	/**
	 * @return the descType
	 */
	public String getDescType() {
		if(this.description != null)
		{
			if(this.description.equals("V"))
				return "VESSEL";
			else 
				if(this.description.equals("I"))
					return "INDENT";
				else 
					if(this.description.equals("G"))
						return "GANG";
					else 
						if(this.description.equals("N"))
							return "NO NEED";						
				else
					return "...";
		}		
		return descType;
	}

	/**
	 * @param descType the descType to set
	 */
	public void setDescType(String descType) {
		this.descType = descType;
	}

	/**
	 * @return the emp_strength
	 */
	public String getEmp_strength() {
		return emp_strength;
	}

	/**
	 * @param emp_strength the emp_strength to set
	 */
	public void setEmp_strength(String emp_strength) {
		this.emp_strength = emp_strength;
	}

	/**
	 * @return the per
	 */
	public String getPer() {
		return per;
	}

	/**
	 * @param per the per to set
	 */
	public void setPer(String per) {
		this.per = per;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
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

}
