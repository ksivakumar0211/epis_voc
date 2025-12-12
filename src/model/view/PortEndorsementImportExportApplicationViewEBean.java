package model.view;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.portEndorsement.PortEndorsementHeaderEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_IA_EA_VW194")
public class PortEndorsementImportExportApplicationViewEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String ia_ea_no; 
	private String vcn; 
	private String party_cd; 
	private String party; 
	
	private Date application_date;
	@Transient private String application_date_s;
	
	

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "ia_ea_no")
	@Transient private PortEndorsementHeaderEBean endorsement;
	
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getParty() {
		return party;
	}
	public void setParty(String party) {
		this.party = party;
	}
	public Date getApplication_date() {
		return application_date;
	}
	public void setApplication_date(Date application_date) {
		this.application_date = application_date;
	}
	public String getApplication_date_s() {
		this.application_date_s=ModelUtil.dateTimeYYYYToString(this.application_date);	
		return application_date_s;
	}

	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
		this.application_date = ModelUtil.stringToDateTimeYYYY(application_date_s);	
	}
	public PortEndorsementHeaderEBean getEndorsement() {
		return endorsement;
	}
	public void setEndorsement(PortEndorsementHeaderEBean endorsement) {
		this.endorsement = endorsement;
	}
}
