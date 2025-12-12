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
@Table(name="PO_T_PARTY_1VW59") 
public class PartyView1EBean59 implements Serializable  {
	
	private static final long serialVersionUID = 1L;

	@Id private String party_cd;	
	private String agent_nm;
	private String active_flag;
	
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getAgent_nm() {
		return agent_nm;
	}
	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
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
	@JoinColumn(name = "party_cd")
	@Transient private LicenseApplicationEBean licenseEBean;

	public LicenseApplicationEBean getLicenseEBean() {
		return licenseEBean;
	}
	public void setLicenseEBean(LicenseApplicationEBean licenseEBean) {
		this.licenseEBean = licenseEBean;
	}	
	
}
