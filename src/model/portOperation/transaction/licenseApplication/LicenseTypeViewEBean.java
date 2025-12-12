package model.portOperation.transaction.licenseApplication;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;


@Entity
@Table(name="LICENSE_TYPE_ID_VW")
public class LicenseTypeViewEBean implements Serializable  {
	
private static final long serialVersionUID = 1L;		
	
	@Id private String license_type_id; 
	private String license_type;
	private String active_flag;
	
	public String getLicense_type_id() {
		return license_type_id;
	}
	public void setLicense_type_id(String license_type_id) {
		this.license_type_id = license_type_id;
	}
	public String getLicense_type() {
		return license_type;
	}
	public void setLicense_type(String license_type) {
		this.license_type = license_type;
	}			
	
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	
	//Added.
			@Transient
			private String actDesc;
			
			public String getActDesc() {
				if(this.active_flag != null)
				{
					if(this.active_flag.equals("Y"))
						return "Yes";	
					else 
						if(this.active_flag.equals("N"))
							return "No";
						else
							return "...";
				}
				return actDesc;
			}
		
			public void setActDesc(String actDesc) {
				this.actDesc = actDesc;
			}
		//End
			
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "license_type_id")
	@Transient private LicenseApplicationEBean licenseEBean;

	public LicenseApplicationEBean getLicenseEBean() {
		return licenseEBean;
	}
	public void setLicenseEBean(LicenseApplicationEBean licenseEBean) {
		this.licenseEBean = licenseEBean;
	}	

}
