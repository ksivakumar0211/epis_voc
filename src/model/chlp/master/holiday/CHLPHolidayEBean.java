/*********************************************************************
*
* File Name:				CHLPHolidayEBean.java
* Date of Creation:		    11-MAY-2012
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

package model.chlp.master.holiday;

import java.io.File;
import java.io.Serializable;
import java.util.Date;

import model.util.IAuditEBean;
import model.util.ModelUtil;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;


@Entity
@Table(name="chlp_m_yearly_holiday_list")
public class CHLPHolidayEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = -7550041431204824100L;
	
	@Id
	private String holiday_id;//PK
	private String holiday_name;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date holiday_date;
	
	private String holiday_type;
	
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String act_deact_flag;
	
	private String holiday_desc;
	
	@Transient
	private String actDeactFlagDesc;
	@Transient
	private String holidayTypeDesc;
	@Transient
	String holiday_date_s;	
	
	// XML FILE UPLOAD
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	// XML FILE UPLOAD
	
	/**
	 * @return the holiday_id
	 */
	public String getHoliday_id() {
		return holiday_id;
	}
	/**
	 * @param holiday_id the holiday_id to set
	 */
	public void setHoliday_id(String holiday_id) {
		this.holiday_id = holiday_id;
	}
	/**
	 * @return the holiday_name
	 */
	public String getHoliday_name() {
		return holiday_name;
	}
	/**
	 * @param holiday_name the holiday_name to set
	 */
	public void setHoliday_name(String holiday_name) {
		this.holiday_name = holiday_name;
	}
	/**
	 * @return the holiday_date
	 */
	public Date getHoliday_date() {
		return holiday_date;
	}
	/**
	 * @param holiday_date the holiday_date to set
	 */
	public void setHoliday_date(Date holiday_date) {
		this.holiday_date = holiday_date;
	}
	
	public String getHoliday_date_s() {
		return ModelUtil.dateYYYYToString(this.holiday_date);
	}
	public void setHoliday_date_s(String holiday_date_s) {
		this.holiday_date=ModelUtil.stringToDateYYYY(holiday_date_s);
		this.holiday_date_s = holiday_date_s;
	}
	
	/**
	 * @return the holiday_type
	 */
	public String getHoliday_type() {
		return holiday_type;
	}
	/**
	 * @param holiday_type the holiday_type to set
	 */
	public void setHoliday_type(String holiday_type) {
		this.holiday_type = holiday_type;
	}
	
	/**
	 * @return the holidayTypeDesc
	 */
	public String getHolidayTypeDesc() {
		if(this.holiday_type != null)
		{
			if(this.holiday_type.equals("N"))
				return "National";
			else 
				if(this.holiday_type.equals("F"))
					return "Festival";
				else 
					if(this.holiday_type.equals("C"))
						return "Closed";			
				else
					return "...";
		}
		
		return holidayTypeDesc;
	}
	/**
	 * @param holidayTypeDesc the holidayTypeDesc to set
	 */
	public void setHolidayTypeDesc(String holidayTypeDesc) {
		this.holidayTypeDesc = holidayTypeDesc;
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
	public String getHoliday_desc() {
		return holiday_desc;
	}
	public void setHoliday_desc(String holiday_desc) {
		this.holiday_desc = holiday_desc;
	}	 
}
