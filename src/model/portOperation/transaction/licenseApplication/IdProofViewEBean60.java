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
@Table(name="ID_PROOF_VW60")
public class IdProofViewEBean60 implements Serializable {
	
	private static final long serialVersionUID = 1L;		
	
	@Id private String id_proof_cd;
	private String id_proof;
	private String active_flag;
	
	public String getId_proof_cd() {
		return id_proof_cd;
	}
	public void setId_proof_cd(String id_proof_cd) {
		this.id_proof_cd = id_proof_cd;
	}
	public String getId_proof() {
		return id_proof;
	}
	public void setId_proof(String id_proof) {
		this.id_proof = id_proof;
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
	@JoinColumn(name = "id_proof_cd")
	@Transient private LicenseApplicationEBean licenseEBean;

	public LicenseApplicationEBean getLicenseEBean() {
		return licenseEBean;
	}
	public void setLicenseEBean(LicenseApplicationEBean licenseEBean) {
		this.licenseEBean = licenseEBean;
	}	
	
}
