/*********************************************************************
*
* File Name:				CHLPDesignationEBean.java
* Date of Creation:		    24-APR-2012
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
package model.chlp.master.designation;

import java.io.File;
import java.io.Serializable;
import java.util.Date;

import model.chlp.transaction.berthWiseGangAllotment.BerthWiseGangAllotmetRoleEBean;
import model.chlp.transaction.incentive.IncentiveEBean;
import model.portOperation.transaction.trafficIncentiveGeneration.TrafficIncentiveGenerationStEBean;
import model.util.IAuditEBean;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity
@Table(name="chlp_m_designation") 
public class CHLPDesignationEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6706644821590840437L;
	@Id private String designation_id; // PK
	
	private String designation_name;
	private String act_deact_flag;

	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String short_desg;

	@Transient
	private String actDeactFlagDesc;
	
	// Ayan Start
	
	// XML FILE UPLOAD
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	// XML FILE UPLOAD
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "designation_id")
	@Transient private BerthWiseGangAllotmetRoleEBean designationForActual;
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "designation_id")
//	@Transient private BerthWiseGangAllotmetRoleEBean designationForCurrent;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "designation_id")
	@Transient private IncentiveEBean actual;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "designation_id")
	@Transient private IncentiveEBean operation;
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "designation_id")
//	@Transient private TrafficIncentiveGenerationStEBean incentive;
	
	// Ayan End
	
	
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
	 * @return the designation_name
	 */
	public String getDesignation_name() {
		return designation_name;
	}

	/**
	 * @param designation_name the designation_name to set
	 */
	public void setDesignation_name(String designation_name) {
		this.designation_name = designation_name;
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
		return created_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setCreated_by(java.lang.String)
	 */
	@Override
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getModified_by()
	 */
	@Override
	public String getModified_by() {
		return modified_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setModified_by(java.lang.String)
	 */
	@Override
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getCreated_on()
	 */
	@Override
	public Date getCreated_on() {
		return created_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setCreated_on(java.util.Date)
	 */
	@Override
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getModified_on()
	 */
	@Override
	public Date getModified_on() {
		return modified_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setModified_on(java.util.Date)
	 */
	@Override
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	/**
	 * @return the short_desg
	 */
	public String getShort_desg() {
		return short_desg;
	}

	/**
	 * @param short_desg the short_desg to set
	 */
	public void setShort_desg(String short_desg) {
		this.short_desg = short_desg;
	}

//	public BerthWiseGangAllotmetRoleEBean getDesignationForCurrent() {
//		return designationForCurrent;
//	}
//
//	public void setDesignationForCurrent(
//			BerthWiseGangAllotmetRoleEBean designationForCurrent) {
//		this.designationForCurrent = designationForCurrent;
//	}

	public BerthWiseGangAllotmetRoleEBean getDesignationForActual() {
		return designationForActual;
	}

	public void setDesignationForActual(
			BerthWiseGangAllotmetRoleEBean designationForActual) {
		this.designationForActual = designationForActual;
	}

	public String getXmlPath_msg() {
		return xmlPath_msg;
	}

	public void setXmlPath_msg(String xmlPath_msg) {
		this.xmlPath_msg = xmlPath_msg;
	}

	public File getXmlPath() {
		return xmlPath;
	}

	public void setXmlPath(File xmlPath) {
		this.xmlPath = xmlPath;
	}

	public String getXmlPathContentType() {
		return xmlPathContentType;
	}

	public void setXmlPathContentType(String xmlPathContentType) {
		this.xmlPathContentType = xmlPathContentType;
	}

	public String getXmlPathFileName() {
		return xmlPathFileName;
	}

	public void setXmlPathFileName(String xmlPathFileName) {
		this.xmlPathFileName = xmlPathFileName;
	}

	public String getXmlPath_file() {
		return xmlPath_file;
	}

	public void setXmlPath_file(String xmlPath_file) {
		this.xmlPath_file = xmlPath_file;
	}

	public IncentiveEBean getActual() {
		return actual;
	}

	public void setActual(IncentiveEBean actual) {
		this.actual = actual;
	}

	public IncentiveEBean getOperation() {
		return operation;
	}

	public void setOperation(IncentiveEBean operation) {
		this.operation = operation;
	}

//	public TrafficIncentiveGenerationStEBean getIncentive() {
//		return incentive;
//	}
//
//	public void setIncentive(TrafficIncentiveGenerationStEBean incentive) {
//		this.incentive = incentive;
//	}

	

}
