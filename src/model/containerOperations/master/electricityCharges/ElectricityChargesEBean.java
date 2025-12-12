package model.containerOperations.master.electricityCharges;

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

@Table(name="CT_M_SOR41_ELECTRICITY_CHARGES")
public class ElectricityChargesEBean implements IAuditEBean, Serializable {
	@Id
	private String electricity_id;
	

	private String ct_length_in_foot;
	private String loading_status;
	private String hours;
	private String rate;
	private String currency;
	private String gl_value;
	
	public String getGl_value() {
		return gl_value;
	}

	public void setGl_value(String gl_value) {
		this.gl_value = gl_value;
	}

	@Transient
	private String loadingStatusList;
	
	public String getElectricity_id() {
		return electricity_id;
	}

	public void setElectricity_id(String electricity_id) {
		this.electricity_id = electricity_id;
	}

	public String getCt_length_in_foot() {
		return ct_length_in_foot;
	}

	public void setCt_length_in_foot(String ct_length_in_foot) {
		this.ct_length_in_foot = ct_length_in_foot;
	}

	public String getLoading_status() {
		return loading_status;
	}

	public void setLoading_status(String loading_status) {
		this.loading_status = loading_status;
	}

	public String getHours() {
		return hours;
	}

	public void setHours(String hours) {
		this.hours = hours;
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

	public ElectricityChargesEBean() {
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

	public String getLoadingStatusList() {
		
		if(loading_status!=null)
		{
			if(loading_status.equals("E"))
				loadingStatusList="Empty";
			else
				if(loading_status.equals("F"))
				{
					loadingStatusList="Full";	
					
				}
		}
		
		return loadingStatusList;
	}

	public void setLoadingStatusList(String loadingStatusList) {
		this.loadingStatusList = loadingStatusList;
	}
	

}
