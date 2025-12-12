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
@Table(name="MODE_OF_OPERATION_vw61")
public class OperationModeViewEBean61 implements Serializable {
	
	private static final long serialVersionUID = 1L;		
	
	@Id private String mode_of_operation_id;
	private String mode_of_operation;
	private String active_flag;
	
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public String getMode_of_operation_id() {
		return mode_of_operation_id;
	}
	public void setMode_of_operation_id(String mode_of_operation_id) {
		this.mode_of_operation_id = mode_of_operation_id;
	}
	public String getMode_of_operation() {
		return mode_of_operation;
	}
	public void setMode_of_operation(String mode_of_operation) {
		this.mode_of_operation = mode_of_operation;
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
	@JoinColumn(name = "mode_of_operation_id")
	@Transient private LicenseApplicationEBean licenseEBean;

	public LicenseApplicationEBean getLicenseEBean() {
		return licenseEBean;
	}
	public void setLicenseEBean(LicenseApplicationEBean licenseEBean) {
		this.licenseEBean = licenseEBean;
	}	
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "mode_of_operation_id")
//	@Transient private LicenseShowViewEBean licenseShowEBean;
//
//	public LicenseShowViewEBean getLicenseShowEBean() {
//		return licenseShowEBean;
//	}
//	public void setLicenseShowEBean(LicenseShowViewEBean licenseShowEBean) {
//		this.licenseShowEBean = licenseShowEBean;
//	}
	
	

}
