package model.portOperation.application.bermanApplication;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationContainerDetailPK;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationDODEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.portOperation.application.dailyTransactionSummary.VesProCalINVEBean;
import model.util.IAuditEBean;
import model.vessel.master.country.CountryEBean;
import model.vessel.master.port.PortEBean;

@Entity
@IdClass(CargoSummeryDetailsDtlPK.class)
@Table(name = "VS_TD_BERMAN_CAR_PCS")
public class CargoSummeryDetailsDtlEBean implements Serializable, IAuditEBean {
	private static final long serialVersionUID = 1L;
	@Id
	private String car_sum_number; // PK
	@Id
	private String berman_document_number; // PK
	@Id
	private String berman_ammendment_number; // PK
	

	private String vcn;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vcn", insertable = false, updatable = false,referencedColumnName="calinv_vcn")
	private VesProCalINVEBean VesProCalINV_cargo;
	
	private String call_sign;
	private String imo_no;
	private String voyage_no;
	private String imp_exp_trns_flg;
	private String cargo_desc;
	private String tot_car_tonn;
	private String agent_cd;
	@Transient private String pcs_party_cd6;
	@Transient private String party_name6;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", insertable = false, updatable = false)	
	private AgentRegistrationEBean agent6;
	
	private String origin_country_cd;
	@Transient private String pcs_country_cd_cargo;
	@Transient private String country_name_cargo;	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "origin_country_cd", insertable = false, updatable = false)	
	private CountryEBean country;
	
	private String trans_port_cd;
	@Transient private String pcs_port_cd_trans;
	@Transient private String port_nm_trans;	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "trans_port_cd", insertable = false, updatable = false)	
	private PortEBean portBean_trans;
	
	private String cargo_dest;
	@Transient private String pcs_port_cd_cargo;
	@Transient private String port_nm_cargo;	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_dest", insertable = false, updatable = false)	
	private PortEBean portBean_cargo;
	
	private String cargo_type;
	@Transient
	private String descript_cargo;

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_type", insertable = false, updatable = false, referencedColumnName="field_code")
	private PoTabDet7085ViewEbean PoTabDet7085View_cargo;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vcn", insertable = false, updatable = false,referencedColumnName="calinv_vcn")
	private VesProCalINVEBean VesProCalINV;
	
	private String record_type;
	
	@Transient
	private String impExpTrnsFlgDesc;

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

	// Cargo Detail DOD
	@OneToMany(mappedBy = "cargoSummeryDetails", cascade = CascadeType.ALL)
	private List<BermanApplicationDODEBean> cargoDOD;

	/* Getter Setters for the header tabs start */

	public List<BermanApplicationDODEBean> getCargoDOD() {
		return cargoDOD;
	}

	public void setCargoDOD(List<BermanApplicationDODEBean> cargoDOD) {
		this.cargoDOD = cargoDOD;
	}

	public BermanApplicationHdrEBean getBermanApplicationHdr() {
		return bermanApplicationHdr;
	}

	public void setBermanApplicationHdr(
			BermanApplicationHdrEBean bermanApplicationHdr) {
		this.bermanApplicationHdr = bermanApplicationHdr;
	}

	public String getBerman_document_number() {
		return berman_document_number;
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

	public String getCar_sum_number() {
		return car_sum_number;
	}

	public void setCar_sum_number(String car_sum_number) {
		this.car_sum_number = car_sum_number;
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

	public String getCargo_desc() {
		return cargo_desc;
	}

	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}

	public String getTot_car_tonn() {
		return tot_car_tonn;
	}

	public void setTot_car_tonn(String tot_car_tonn) {
		this.tot_car_tonn = tot_car_tonn;
	}

	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}

	public String getOrigin_country_cd() {
		return origin_country_cd;
	}

	public void setOrigin_country_cd(String origin_country_cd) {
		this.origin_country_cd = origin_country_cd;
	}

	public String getTrans_port_cd() {
		return trans_port_cd;
	}

	public void setTrans_port_cd(String trans_port_cd) {
		this.trans_port_cd = trans_port_cd;
	}

	public String getCargo_dest() {
		return cargo_dest;
	}

	public void setCargo_dest(String cargo_dest) {
		this.cargo_dest = cargo_dest;
	}

	public String getCargo_type() {
		return cargo_type;
	}

	public void setCargo_type(String cargo_type) {
		this.cargo_type = cargo_type;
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
	
	public String getPcs_party_cd6() {
		if(this.agent6 != null)
			return this.agent6.getPcs_party_cd();
		return pcs_party_cd6;
	}

	public void setPcs_party_cd6(String pcs_party_cd6) {
		this.pcs_party_cd6 = pcs_party_cd6;
	}

	public String getParty_name6() {
		if(this.agent6 != null)
			return this.agent6.getAgent_nm();
		return party_name6;
	}

	public void setParty_name6(String party_name6) {
		this.party_name6 = party_name6;
	}

	public AgentRegistrationEBean getAgent6() {
		return agent6;
	}

	public void setAgent6(AgentRegistrationEBean agent6) {
		this.agent6 = agent6;
	}

	public String getPcs_port_cd_trans() {
		if(this.portBean_trans != null)
			return this.portBean_trans.getPcs_port_cd();
		return pcs_port_cd_trans;
	}

	public void setPcs_port_cd_trans(String pcs_port_cd_trans) {
		this.pcs_port_cd_trans = pcs_port_cd_trans;
	}

	public String getPort_nm_trans() {
		if(this.portBean_trans != null)
			return this.portBean_trans.getPort_nm();
		return port_nm_trans;
	}

	public void setPort_nm_trans(String port_nm_trans) {
		this.port_nm_trans = port_nm_trans;
	}

	public PortEBean getPortBean_trans() {
		return portBean_trans;
	}

	public void setPortBean_trans(PortEBean portBean_trans) {
		this.portBean_trans = portBean_trans;
	}

	public String getPcs_port_cd_cargo() {
		if(this.portBean_cargo != null)
			return this.portBean_cargo.getPcs_port_cd();
		return pcs_port_cd_cargo;
	}

	public void setPcs_port_cd_cargo(String pcs_port_cd_cargo) {
		this.pcs_port_cd_cargo = pcs_port_cd_cargo;
	}

	public String getPort_nm_cargo() {
		if(this.portBean_cargo != null)
			return this.portBean_cargo.getPort_nm();
		return port_nm_cargo;
	}

	public void setPort_nm_cargo(String port_nm_cargo) {
		this.port_nm_cargo = port_nm_cargo;
	}

	public PortEBean getPortBean_cargo() {
		return portBean_cargo;
	}

	public void setPortBean_cargo(PortEBean portBean_cargo) {
		this.portBean_cargo = portBean_cargo;
	}

	public String getPcs_country_cd_cargo() {
		if(this.country != null)
			return this.country.getPcs_country_cd();
		return pcs_country_cd_cargo;
	}

	public void setPcs_country_cd_cargo(String pcs_country_cd_cargo) {
		this.pcs_country_cd_cargo = pcs_country_cd_cargo;
	}

	public String getCountry_name_cargo() {
		if(this.country != null)
			return this.country.getCountry_name();
		return country_name_cargo;
	}

	public void setCountry_name_cargo(String country_name_cargo) {
		this.country_name_cargo = country_name_cargo;
	}

	public CountryEBean getCountry() {
		return country;
	}

	public void setCountry(CountryEBean country) {
		this.country = country;
	}
	
	public String getDescript_cargo() {
		if (this.PoTabDet7085View_cargo != null)
			return this.PoTabDet7085View_cargo.getDescript();
		return descript_cargo;
	}

	public void setDescript_cargo(String descript_cargo) {
		this.descript_cargo = descript_cargo;
	}

	public PoTabDet7085ViewEbean getPoTabDet7085View_cargo() {
		return PoTabDet7085View_cargo;
	}

	public void setPoTabDet7085View_cargo(
			PoTabDet7085ViewEbean poTabDet7085View_cargo) {
		PoTabDet7085View_cargo = poTabDet7085View_cargo;
	}

	public VesProCalINVEBean getVesProCalINV_cargo() {
		return VesProCalINV_cargo;
	}

	public void setVesProCalINV_cargo(VesProCalINVEBean vesProCalINV_cargo) {
		VesProCalINV_cargo = vesProCalINV_cargo;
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
