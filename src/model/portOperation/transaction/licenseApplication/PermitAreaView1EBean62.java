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
@Table(name="PO_M_PERMIT_AREA_1vw62") 
public class PermitAreaView1EBean62 implements Serializable  {
	
	private static final long serialVersionUID = 1L;

	@Id private String permit_area_id;	
	private String permit_area;
	private String active_flag;
	
	public String getPermit_area_id() {
		return permit_area_id;
	}
	public void setPermit_area_id(String permit_area_id) {
		this.permit_area_id = permit_area_id;
	}
	public String getPermit_area() {
		return permit_area;
	}
	public void setPermit_area(String permit_area) {
		this.permit_area = permit_area;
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
	@JoinColumn(name = "permit_area_id")
	@Transient private LicenseApplicationEBean licenseEBean;

	public LicenseApplicationEBean getLicenseEBean() {
		return licenseEBean;
	}
	public void setLicenseEBean(LicenseApplicationEBean licenseEBean) {
		this.licenseEBean = licenseEBean;
	}	
	
}
