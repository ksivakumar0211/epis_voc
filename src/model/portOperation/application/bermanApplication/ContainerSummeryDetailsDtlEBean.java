package model.portOperation.application.bermanApplication;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.application.dailyTransactionSummary.VesProCalINVEBean;
import model.util.IAuditEBean;
import model.vessel.master.country.CountryEBean;
import model.vessel.master.port.PortEBean;

@Entity
@IdClass(ContainerSummeryDetailsDtlPK.class)
@Table(name = "VS_TD_BERMAN_CONT_PCS")
public class ContainerSummeryDetailsDtlEBean implements IAuditEBean,
		Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	private String cont_number; // PK
	@Id
	private String berman_document_number; // PK
	@Id
	private String berman_ammendment_number; // PK
	
	private String vcn;
	private String call_sign;
	private String imo_no;
	private String voyage_no;
	private String imp_exp_trns_flg;
	private String tot_cont_tonn;
	private String cont_agent_cd;
	@Transient private String pcs_party_cd7;
	@Transient private String party_name7;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cont_agent_cd", insertable = false, updatable = false)	
	private AgentRegistrationEBean agent7;
	
	private String country_of_origin;
	@Transient private String pcs_country_cd_cont;
	@Transient private String country_name_cont;	
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "country_of_origin", insertable = false, updatable = false)	
	private CountryEBean country;
	
	private String transhipment_port;
	@Transient private String pcs_port_cd_tranship;
	@Transient private String port_nm_tranship;	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "transhipment_port", insertable = false, updatable = false)	
	private PortEBean portBean_tranship;
	
	private String cont_destination;
	@Transient private String pcs_port_cd_cont;
	@Transient private String port_nm_cont;	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cont_destination", insertable = false, updatable = false)	
	private PortEBean portBean_cont;
	
	
	private String cargo_type;
	@Transient
	private String descript_cont;

	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_type", insertable = false, updatable = false, referencedColumnName="field_code")
	private PoTabDet7085ViewEbean PoTabDet7085View_cont;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vcn", insertable = false, updatable = false,referencedColumnName="calinv_vcn")
	private VesProCalINVEBean VesProCalINV;
	
	private String no_of_tues;
	private String no_of_20ft_load;
	private String no_of_40ft_load;
	private String no_of_oth_load_cont;
	private String no_of_20ft_emt;
	private String no_of_40ft_emt;
	private String record_type;
	@Transient
	private String impExpTrnsFlgDesc;
	public String getNo_of_oth_emt_cont() {
		return no_of_oth_emt_cont;
	}

	public void setNo_of_oth_emt_cont(String no_of_oth_emt_cont) {
		this.no_of_oth_emt_cont = no_of_oth_emt_cont;
	}

	private String no_of_oth_emt_cont;
	 

	public String getRecord_type() {
		return record_type;
	}

	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}

	@ManyToOne
	@JoinColumns({
			@JoinColumn(name = "berman_document_number", referencedColumnName = "berman_document_number", insertable = false, updatable = false),
			@JoinColumn(name = "berman_ammendment_number", referencedColumnName = "berman_ammendment_number", insertable = false, updatable = false) })
	private BermanApplicationHdrEBean bermanApplicationHdr;

	/* Getter Setters for the header tabs start */

	public String getBerman_document_number() {
		return berman_document_number;
	}

	public BermanApplicationHdrEBean getBermanApplicationHdr() {
		return bermanApplicationHdr;
	}

	public void setBermanApplicationHdr(
			BermanApplicationHdrEBean bermanApplicationHdr) {
		this.bermanApplicationHdr = bermanApplicationHdr;
	}

	public void setBerman_document_number(String berman_document_number) {
		this.berman_document_number = berman_document_number;
	}

	public String getBerman_ammendment_number() {
		return berman_ammendment_number;
	}

	public void setBerman_ammendment_number(String berman_ammendment_number) {
		this.berman_ammendment_number = berman_ammendment_number;
	}

	public String getCont_number() {
		return cont_number;
	}

	public void setCont_number(String cont_number) {
		this.cont_number = cont_number;
	}

	

	public String getVcn() {
		if(this.VesProCalINV != null)
			return this.VesProCalINV.getCalinv_vcn();
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getCall_sign() {
		if(this.VesProCalINV != null)
			return this.VesProCalINV.getCall_sign();
		return call_sign;
	}

	public void setCall_sign(String call_sign) {
		this.call_sign = call_sign;
	}

	public String getImo_no() {
		if(this.VesProCalINV != null)
			return this.VesProCalINV.getImo_number();
		return imo_no;
	}

	public void setImo_no(String imo_no) {		
		this.imo_no = imo_no;
	}

	public String getVoyage_no() {
		if(this.VesProCalINV != null)
			return this.VesProCalINV.getVoyage_number();
		return voyage_no;
	}

	public void setVoyage_no(String voyage_no) {
		this.voyage_no = voyage_no;
	}

	public String getImp_exp_trns_flg() {
		return imp_exp_trns_flg;
	}

	public void setImp_exp_trns_flg(String imp_exp_trns_flg) {
		this.imp_exp_trns_flg = imp_exp_trns_flg;
	}

	public String getTot_cont_tonn() {
		return tot_cont_tonn;
	}

	public void setTot_cont_tonn(String tot_cont_tonn) {
		this.tot_cont_tonn = tot_cont_tonn;
	}

	public String getCont_agent_cd() {
		return cont_agent_cd;
	}

	public void setCont_agent_cd(String cont_agent_cd) {
		this.cont_agent_cd = cont_agent_cd;
	}

	public String getCountry_of_origin() {
		return country_of_origin;
	}

	public void setCountry_of_origin(String country_of_origin) {
		this.country_of_origin = country_of_origin;
	}

	public String getTranshipment_port() {
		return transhipment_port;
	}

	public void setTranshipment_port(String transhipment_port) {
		this.transhipment_port = transhipment_port;
	}

	public String getCont_destination() {
		return cont_destination;
	}

	public void setCont_destination(String cont_destination) {
		this.cont_destination = cont_destination;
	}

	public String getCargo_type() {
		return cargo_type;
	}

	public void setCargo_type(String cargo_type) {
		this.cargo_type = cargo_type;
	}

	public String getNo_of_tues() {
		return no_of_tues;
	}

	public void setNo_of_tues(String no_of_tues) {
		this.no_of_tues = no_of_tues;
	}

	public String getNo_of_20ft_load() {
		return no_of_20ft_load;
	}

	public void setNo_of_20ft_load(String no_of_20ft_load) {
		this.no_of_20ft_load = no_of_20ft_load;
	}

	public String getNo_of_40ft_load() {
		return no_of_40ft_load;
	}

	public void setNo_of_40ft_load(String no_of_40ft_load) {
		this.no_of_40ft_load = no_of_40ft_load;
	}

	public String getNo_of_oth_load_cont() {
		return no_of_oth_load_cont;
	}

	public void setNo_of_oth_load_cont(String no_of_oth_load_cont) {
		this.no_of_oth_load_cont = no_of_oth_load_cont;
	}

	public String getNo_of_20ft_emt() {
		return no_of_20ft_emt;
	}

	public void setNo_of_20ft_emt(String no_of_20ft_emt) {
		this.no_of_20ft_emt = no_of_20ft_emt;
	}

	public String getNo_of_40ft_emt() {
		return no_of_40ft_emt;
	}

	public void setNo_of_40ft_emt(String no_of_40ft_emt) {
		this.no_of_40ft_emt = no_of_40ft_emt;
	}

	/* Getter Setters for the header tabs end */

	

	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	

	// Methods for IAuditBean

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public Date getModified_on() {
		return modified_on;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getPcs_party_cd7() {
		if(this.agent7 != null)
			return this.agent7.getPcs_party_cd();
		return pcs_party_cd7;
	}

	public void setPcs_party_cd7(String pcs_party_cd7) {
		this.pcs_party_cd7 = pcs_party_cd7;
	}

	public String getParty_name7() {
		if(this.agent7 != null)
			return this.agent7.getAgent_nm();
		return party_name7;
	}

	public void setParty_name7(String party_name7) {
		this.party_name7 = party_name7;
	}

	public AgentRegistrationEBean getAgent7() {
		return agent7;
	}

	public void setAgent7(AgentRegistrationEBean agent7) {
		this.agent7 = agent7;
	}

	public String getPcs_port_cd_tranship() {
		if(this.portBean_tranship != null)
			return this.portBean_tranship.getPcs_port_cd();
		return pcs_port_cd_tranship;
	}

	public void setPcs_port_cd_tranship(String pcs_port_cd_tranship) {
		this.pcs_port_cd_tranship = pcs_port_cd_tranship;
	}

	public String getPort_nm_tranship() {
		if(this.portBean_tranship != null)
			return this.portBean_tranship.getPort_nm();
		return port_nm_tranship;
	}

	public void setPort_nm_tranship(String port_nm_tranship) {
		this.port_nm_tranship = port_nm_tranship;
	}

	public PortEBean getPortBean_tranship() {
		return portBean_tranship;
	}

	public void setPortBean_tranship(PortEBean portBean_tranship) {
		this.portBean_tranship = portBean_tranship;
	}

	public String getPcs_port_cd_cont() {
		if(this.portBean_cont != null)
			return this.portBean_cont.getPcs_port_cd();
		return pcs_port_cd_cont;
	}

	public void setPcs_port_cd_cont(String pcs_port_cd_cont) {
		this.pcs_port_cd_cont = pcs_port_cd_cont;
	}

	public String getPort_nm_cont() {
		if(this.portBean_cont != null)
			return this.portBean_cont.getPort_nm();
		return port_nm_cont;
	}

	public void setPort_nm_cont(String port_nm_cont) {
		this.port_nm_cont = port_nm_cont;
	}

	public PortEBean getPortBean_cont() {
		return portBean_cont;
	}

	public void setPortBean_cont(PortEBean portBean_cont) {
		this.portBean_cont = portBean_cont;
	}
	
	public String getPcs_country_cd_cont() {
		if(this.country != null)
			return this.country.getPcs_country_cd();
		return pcs_country_cd_cont;
	}

	public void setPcs_country_cd_cont(String pcs_country_cd_cont) {
		this.pcs_country_cd_cont = pcs_country_cd_cont;
	}

	public String getCountry_name_cont() {
		if(this.country != null)
			return this.country.getCountry_name();
		return country_name_cont;
	}

	public void setCountry_name_cont(String country_name_cont) {
		this.country_name_cont = country_name_cont;
	}

	public CountryEBean getCountry() {
		return country;
	}

	public void setCountry(CountryEBean country) {
		this.country = country;
	}
	
	public String getDescript_cont() {
		if (this.PoTabDet7085View_cont != null)
			return this.PoTabDet7085View_cont.getDescript();
		return descript_cont;
	}

	public void setDescript_cont(String descript_cont) {
		this.descript_cont = descript_cont;
	}

	public PoTabDet7085ViewEbean getPoTabDet7085View_cont() {
		return PoTabDet7085View_cont;
	}

	public void setPoTabDet7085View_cont(
			PoTabDet7085ViewEbean poTabDet7085View_cont) {
		PoTabDet7085View_cont = poTabDet7085View_cont;
	}

	public VesProCalINVEBean getVesProCalINV() {
		return VesProCalINV;
	}

	public void setVesProCalINV(VesProCalINVEBean vesProCalINV) {
		VesProCalINV = vesProCalINV;
	}
	public String getImpExpTrnsFlgDesc() {
		if (this.imp_exp_trns_flg != null) {
			if (this.imp_exp_trns_flg.equals("I"))
				return "Import";
			else if (this.imp_exp_trns_flg.equals("E"))
				return "Export";
			else if (this.imp_exp_trns_flg.equals("T"))
				return "Transshipment";
			else if (this.imp_exp_trns_flg.equals("S"))
				return "Same Bottom";
			else
				return "...";
		}
		return impExpTrnsFlgDesc;
	}

	public void setImpExpTrnsFlgDesc(String impExpTrnsFlgDesc) {
		this.impExpTrnsFlgDesc = impExpTrnsFlgDesc;
	}
	

}
