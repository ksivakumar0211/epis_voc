/*********************************************************************
*
* File Name:				CountryEBean.java
* Date of Creation:		    20-APR-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.vessel.master.country;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.vesselProfile.VesselProfileEBean;
import model.cargoOperation.transaction.manualEntryReqcac.ManEntryReqcacEBean;
import model.cargoOperation.transaction.wharfageChargesCargo.WharfageChargesCargoEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationContainerDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationConventionalDetailEBean;
import model.portOperation.application.beApplication.BEApplicationHdrEBean;
import model.portOperation.application.bermanApplication.CargoSummeryDetailsDtlEBean;
import model.portOperation.application.bermanApplication.ContainerSummeryDetailsDtlEBean;
import model.util.IAuditEBean;

@Entity
@Table(name="VS_M_COUNTRY") 
public class CountryEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String country_cd; // PK
	
	private String man_country_cd;
	private String country_name;
	private String del_flag;
	
	/* Added By Sumoy */
	
	private String ipa_country_cd ;
	
	/* Added By Sumoy */
	
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String pcs_country_cd;
	
	//This variable add for the DB synchronization by Suryashis
	private String cmb_srl_no;

	
	@Transient
	private String delFlagDesc;
	
	//Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "country_cd")
	@Transient private VesselProfileEBean nationalityBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "country_cd")
	@Transient private ImportExportApplicationContainerDetailEBean cont;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "country_cd")
	@Transient private ImportExportApplicationConventionalDetailEBean conv;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "country_cd")
	@Transient private WharfageChargesCargoEBean wharf;
	
	//Ayan End
	/** Prosenjit one-to-one mapping start for ManEntryReqcacEBean **/
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "country_cd")
	@Transient private ManEntryReqcacEBean countryForManReqcac;
	
	/** Prosenjit one-to-one mapping end for ManEntryReqcacEBean **/
	
	//Suryashis Starts//
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "country_cd")
	@Transient private BEApplicationHdrEBean beAppEBean;
	
	//Suryashis Starts//
	
	
	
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

	public String getCountry_cd() {
		return country_cd;
	}

	public void setCountry_cd(String country_cd) {
		this.country_cd = country_cd;
	}

	public String getMan_country_cd() {
		return man_country_cd;
	}

	public void setMan_country_cd(String man_country_cd) {
		this.man_country_cd = man_country_cd;
	}

	public String getCountry_name() {
		return country_name;
	}

	public void setCountry_name(String country_name) {
		this.country_name = country_name;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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

	public String getPcs_country_cd() {
		return pcs_country_cd;
	}

	public void setPcs_country_cd(String pcs_country_cd) {
		this.pcs_country_cd = pcs_country_cd;
	}

	public VesselProfileEBean getNationalityBean() {
		return nationalityBean;
	}

	public void setNationalityBean(VesselProfileEBean nationalityBean) {
		this.nationalityBean = nationalityBean;
	}

	public BEApplicationHdrEBean getBeAppEBean() {
		return beAppEBean;
	}

	public void setBeAppEBean(BEApplicationHdrEBean beAppEBean) {
		this.beAppEBean = beAppEBean;
	}

	public String getCmb_srl_no() {
		return cmb_srl_no;
	}

	public void setCmb_srl_no(String cmb_srl_no) {
		this.cmb_srl_no = cmb_srl_no;
	}
	
	
	//Ranjan start

	

	

		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "country_cd")
		@Transient private CargoSummeryDetailsDtlEBean cargoSummeryDetailsDtl;

		
		

		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "country_cd")
		@Transient private ContainerSummeryDetailsDtlEBean containerSummeryDetailsDtl;
		
		public CargoSummeryDetailsDtlEBean getCargoSummeryDetailsDtl() {
			return cargoSummeryDetailsDtl;
		}

		public void setCargoSummeryDetailsDtl(
				CargoSummeryDetailsDtlEBean cargoSummeryDetailsDtl) {
			this.cargoSummeryDetailsDtl = cargoSummeryDetailsDtl;
		}

		public ContainerSummeryDetailsDtlEBean getContainerSummeryDetailsDtl() {
			return containerSummeryDetailsDtl;
		}

		public void setContainerSummeryDetailsDtl(
				ContainerSummeryDetailsDtlEBean containerSummeryDetailsDtl) {
			this.containerSummeryDetailsDtl = containerSummeryDetailsDtl;
		}

		public ImportExportApplicationContainerDetailEBean getCont() {
			return cont;
		}

		public void setCont(ImportExportApplicationContainerDetailEBean cont) {
			this.cont = cont;
		}

		public ImportExportApplicationConventionalDetailEBean getConv() {
			return conv;
		}

		public void setConv(ImportExportApplicationConventionalDetailEBean conv) {
			this.conv = conv;
		}

		public WharfageChargesCargoEBean getWharf() {
			return wharf;
		}

		public void setWharf(WharfageChargesCargoEBean wharf) {
			this.wharf = wharf;
		}

		public ManEntryReqcacEBean getCountryForManReqcac() {
			return countryForManReqcac;
		}

		public void setCountryForManReqcac(ManEntryReqcacEBean countryForManReqcac) {
			this.countryForManReqcac = countryForManReqcac;
		}

		
		/* Added By Sumoy */
		
		public String getIpa_country_cd() {
			return ipa_country_cd;
		}

		public void setIpa_country_cd(String ipa_country_cd) {
			this.ipa_country_cd = ipa_country_cd;
		}
 
		/* Added By Sumoy */
		
		//Ranjan end
	
	
	
}
