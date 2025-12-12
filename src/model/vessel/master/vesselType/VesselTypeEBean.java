package model.vessel.master.vesselType;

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


import model.portOperation.application.bermanApplication.BermanApplicationHdrEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.portOperation.transaction.igmManifestation.IGMManifestationHeaderEBean;

import model.agent.master.vesselProfile.VesselProfileEBean;

import model.util.IAuditEBean;
import model.vessel.master.berthingPriority.BerthingPriorityEBean;
import model.vessel.master.termsCondition.TermsConditionEBean;
import model.vessel.transaction.berthPlanning.BerthPlanningHdrEBean;

@Entity
@Table(name="VS_M_VESSELTYPE")
public class VesselTypeEBean implements IAuditEBean, Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String vsl_type_cd; 
	private String vsl_type_name; 
	private String del_flag; 
	
	
	/* Added By Sumoy */
	
	private String man_vs_type_cd; 
	private String ipa_vs_type_cd; 
	
	/* Added By Sumoy */

	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	
	private String man_code;
	private String cmb_srl_no;
	private String pcs_vsl_type_cd; 
	
	@Transient private String delFlagDesc;
	
	// Priyanka Starts:mapping for Berthing Priority:vesselType LOV //
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "vsl_type_cd")
	@Transient private BerthingPriorityEBean berthingPriEBean;
	
	// Priyanka Ends:mapping for Berthing Priority:vesselType LOV //
	
	// Priyanka Starts:mapping for Berth Planning:vesselNo LOV //
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "vsl_type_cd")
		@Transient private BerthPlanningHdrEBean berthPlanningHdrEBean;
		
	// Priyanka Ends:mapping for Berth Planning:vesselNo LOV //
	

	

	//Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "vsl_type_cd")
	@Transient private VesselProfileEBean vesselType;
	
	//Ayan End
	
	//Added By Nivedita(starts)
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "vsl_type_cd")
	@Transient private IGMHeaderEBean igmVessel;
	//Added By Nivedita(starts)
	
	//Added By Nivedita(starts)
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "vsl_type_cd")
	@Transient private IGMManifestationHeaderEBean igmManifestationVessel;
	//Added By Nivedita(starts)
	

	/***********Suvashis End Mapping for TermsConditionEBean LOV show-edit****************/
	@OneToOne
	@JoinColumn(name="vsl_type_cd")
    @Transient
	private TermsConditionEBean termsConditionEBean;
		
	public TermsConditionEBean getTermsConditionEBean() {
		return termsConditionEBean;
	}

	public void setTermsConditionEBean(TermsConditionEBean termsConditionEBean) {
		this.termsConditionEBean = termsConditionEBean;
	}

	/***********Suvashis End Mapping for TermsConditionEBean LOV show-edit****************/

	public String getVsl_type_cd() {
		return vsl_type_cd;
	}
	public void setVsl_type_cd(String vsl_type_cd) {
		this.vsl_type_cd = vsl_type_cd;
	}
	public String getVsl_type_name() {
		return vsl_type_name;
	}
	public void setVsl_type_name(String vsl_type_name) {
		this.vsl_type_name = vsl_type_name;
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
	public String getMan_code() {
		return man_code;
	}
	public void setMan_code(String man_code) {
		this.man_code = man_code;
	}
	public String getCmb_srl_no() {
		return cmb_srl_no;
	}
	public void setCmb_srl_no(String cmb_srl_no) {
		this.cmb_srl_no = cmb_srl_no;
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
	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public BerthingPriorityEBean getBerthingPriEBean() {
		return berthingPriEBean;
	}
	public void setBerthingPriEBean(BerthingPriorityEBean berthingPriEBean) {
		this.berthingPriEBean = berthingPriEBean;
	}
	public VesselProfileEBean getVesselType() {
		return vesselType;
	}
	public void setVesselType(VesselProfileEBean vesselType) {
		this.vesselType = vesselType;
	}
	public String getPcs_vsl_type_cd() {
		return pcs_vsl_type_cd;
	}
	public void setPcs_vsl_type_cd(String pcs_vsl_type_cd) {
		this.pcs_vsl_type_cd = pcs_vsl_type_cd;
	}
	
	//Ranjan Start
	
			@OneToOne(cascade = CascadeType.ALL)
			@JoinColumn(name = "vsl_type_cd")
			@Transient private BermanApplicationHdrEBean bermanApplication;
			
			public BermanApplicationHdrEBean getBermanApplication() {
				return bermanApplication;
			}
			public void setBermanApplication(BermanApplicationHdrEBean bermanApplication) {
				this.bermanApplication = bermanApplication;
			}
			//Ranjan End
			
			public IGMHeaderEBean getIgmVessel() {
				return igmVessel;
			}
			public void setIgmVessel(IGMHeaderEBean igmVessel) {
				this.igmVessel = igmVessel;
			}
			public IGMManifestationHeaderEBean getIgmManifestationVessel() {
				return igmManifestationVessel;
			}
			public void setIgmManifestationVessel(
					IGMManifestationHeaderEBean igmManifestationVessel) {
				this.igmManifestationVessel = igmManifestationVessel;
			}
			public BerthPlanningHdrEBean getBerthPlanningHdrEBean() {
				return berthPlanningHdrEBean;
			}
			public void setBerthPlanningHdrEBean(BerthPlanningHdrEBean berthPlanningHdrEBean) {
				this.berthPlanningHdrEBean = berthPlanningHdrEBean;
			}

			
			/* Added By Sumoy */
			
			public String getMan_vs_type_cd() {
				return man_vs_type_cd;
			}

			public void setMan_vs_type_cd(String man_vs_type_cd) {
				this.man_vs_type_cd = man_vs_type_cd;
			}

			public String getIpa_vs_type_cd() {
				return ipa_vs_type_cd;
			}

			public void setIpa_vs_type_cd(String ipa_vs_type_cd) {
				this.ipa_vs_type_cd = ipa_vs_type_cd;
			}
			
			/* Added By Sumoy */

	
			
}
