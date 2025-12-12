package model.chlp.master.trafficAvgBasic;

import java.io.File;
import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="CHLP_M_TRAFFIC_AVG_BASIC")
public class TrafficAvgBasicEBean implements IAuditEBean,Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Temporal(TemporalType.DATE)
	@Id private Date changedate;
	@Transient private String changedate_s;
	
	private String basic1;
	private String basic2;
	private String basic3;
	private String basic4;
	private String basic5;
	private String basic6;
	private String basic7;
	private String basic8;
	private String basic9;
	private String basic10;
	
	private String del_flag;
	@Transient
	private String delFlagDesc;
	
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;

	public Date getChangedate() {
		return changedate;
	}

	public void setChangedate(Date changedate) {
		this.changedate = changedate;
	}

	public String getChangedate_s() {
		changedate_s=ModelUtil.dateYYYYToString(this.changedate);
		return changedate_s;
	}

	public void setChangedate_s(String changedate_s) {
		this.changedate_s = changedate_s;
		this.changedate=ModelUtil.stringToDateYYYY(changedate_s);
	}

	public String getBasic1() {
		return basic1;
	}

	public void setBasic1(String basic1) {
		this.basic1 = basic1;
	}

	public String getBasic2() {
		return basic2;
	}

	public void setBasic2(String basic2) {
		this.basic2 = basic2;
	}

	public String getBasic3() {
		return basic3;
	}

	public void setBasic3(String basic3) {
		this.basic3 = basic3;
	}

	public String getBasic4() {
		return basic4;
	}

	public void setBasic4(String basic4) {
		this.basic4 = basic4;
	}

	public String getBasic5() {
		return basic5;
	}

	public void setBasic5(String basic5) {
		this.basic5 = basic5;
	}

	public String getBasic6() {
		return basic6;
	}

	public void setBasic6(String basic6) {
		this.basic6 = basic6;
	}

	public String getBasic7() {
		return basic7;
	}

	public void setBasic7(String basic7) {
		this.basic7 = basic7;
	}

	public String getBasic8() {
		return basic8;
	}

	public void setBasic8(String basic8) {
		this.basic8 = basic8;
	}

	public String getBasic9() {
		return basic9;
	}

	public void setBasic9(String basic9) {
		this.basic9 = basic9;
	}

	public String getBasic10() {
		return basic10;
	}

	public void setBasic10(String basic10) {
		this.basic10 = basic10;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("N"))
				return "Yes";
			else 
				if(this.del_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}	

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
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
	
	

}
