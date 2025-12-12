package model.portOperation.transaction.licenseApplication;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeHdrEBean;

@Entity
@Table(name="LICENSE_CATEGORY_VW")
public class LicenseCategoryViewEBean implements Serializable  {
	
	private static final long serialVersionUID = 1L;		
	
	@Id private String license_category_cd; 
	private String license_category;
	private String active_flag;
	
	public String getLicense_category_cd() {
		return license_category_cd;
	}
	public void setLicense_category_cd(String license_category_cd) {
		this.license_category_cd = license_category_cd;
	}
	public String getLicense_category() {
		return license_category;
	}
	public void setLicense_category(String license_category) {
		this.license_category = license_category;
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
	@JoinColumn(name = "license_category_cd")
	@Transient private LicenseApplicationEBean licenseEBean;

	public LicenseApplicationEBean getLicenseEBean() {
		return licenseEBean;
	}
	public void setLicenseEBean(LicenseApplicationEBean licenseEBean) {
		this.licenseEBean = licenseEBean;
	}	

}
