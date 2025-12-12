package model.containerOperations.master.wharfageCharges;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;

@Entity

@Table(name="CT_M_SOR36_WHARFAGE_CHARGES")
public class WharfageChargesEBean implements IAuditEBean, Serializable {
	@Id
	private String wharfage_id;

	private String zone;
	
	private String ct_length_in_foot ;

	private String rate;
	private String currency ;
	
	private String loading_status;
	private String origin ;
	
	private String gl_value;
	
	public String getGl_value() {
		return gl_value;
	}

	public void setGl_value(String gl_value) {
		this.gl_value = gl_value;
	}
	
	public String getWharfage_id() {
		return wharfage_id;
	}

	public void setWharfage_id(String wharfage_id) {
		this.wharfage_id = wharfage_id;
	}

	public String getZone() {
		return zone;
	}

	public void setZone(String zone) {
		this.zone = zone;
	}
	public String getCt_length_in_foot() {
		return ct_length_in_foot;
	}

	public void setCt_length_in_foot(String ct_length_in_foot) {
		this.ct_length_in_foot = ct_length_in_foot;
	}

	public String getRate() {
		return rate;
	}

	public void setRate(String rate) {
		this.rate = rate;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getLoading_status() {
		return loading_status;
	}

	public void setLoading_status(String loading_status) {
		this.loading_status = loading_status;
	}

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	

	private String del_flag;
	
	@Transient
	private String delFlagDesc;

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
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

	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private static final long serialVersionUID = 1L;

	public WharfageChargesEBean() {
		super();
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
		 
	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	
	public Date getModified_on() {
		return modified_on;
	}

	@Override
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}


	@Override
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	//Non-Db fields
	
	@Transient private String loadingStatusList;

	public String getLoadingStatusList() {
		if(this.loading_status != null)
		{
			if(this.loading_status.equals("E"))
				return "Empty";
			else 
				if(this.loading_status.equals("F"))
					return "Full";
				else
					return "...";
		}	
		return loadingStatusList;
	}

	public void setLoadingStatusList(String loadingStatusList) {
		this.loadingStatusList = loadingStatusList;
	}
	
	
}
