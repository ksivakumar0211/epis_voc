package model.portOperation.agent.application.importExportApplication;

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
import model.portOperation.master.containerISOCode.ContainerISOCodeEBean;
import model.portOperation.master.containerLoad.ContainerLoadEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.country.CountryEBean;
import model.vessel.master.port.PortEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@IdClass(ImportExportApplicationContainerDetailPK.class)
@Table(name="PO_TD_IA_EA_CONT")
public class ImportExportApplicationContainerDetailEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;

	@Id private String ia_ea_no; 
	@Id private String ia_ea_amend_srl_no; 
	@Id private String container_srl_no; 
	
	private String container_no; 
	
	private String ctr_iso_cd; 
	@Transient private String container_iso_name;
	@Transient private String pcs_container_iso_cd;
	
	private String ctr_load_cd; 
	@Transient private String ctr_load_name; 
	@Transient private String pcs_ctr_load_cd; 
	
	private String line_no; 
	private String sub_line_no; 
	
	private String container_category;
	
	private String approved_reject_flag; 
	private String approved_reject_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date approved_reject_on; 
	@Transient private String approved_reject_on_s; 
	
	private String approved_reject_remarks; 
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private String consignee_name; 
	private String consignor_name; 
	private String hazardious_cargo; 
	private String trade_type; 
	private String cnt_len; 
	private String igm_no; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date igm_date; 
	@Transient private String igm_date_s; 
	
	private String reffer_flg;
	
	private String sb_no;
	private Date sb_date;
	@Transient private String sb_date_s; 
	
	private String org_des_country;
	@Transient private String org_des_country_name;
	
	private String org_des_port;
	@Transient private String org_des_port_name;
	
	private String qty_tons;
	private String cus_dec_id;
	
	@Temporal(TemporalType.DATE)
	private Date cus_dec_doc_dt;
	@Transient private String cus_dec_doc_dt_s;
	
//	private String bill_lading_no; 
//	private String container_code; 
//	@Transient private String container_name;
//	private String container_status; 
//	private String container_temp; 
//	private String port_of_loading; 
//	@Transient private String port_of_loading_name;
//	@Transient private String pcs_loading_port_cd;
//	private String port_of_discharge; 
//	@Transient private String port_of_discharge_name;
//	@Transient private String pcs_discharge_port_cd;
//	private String forwarding_agent_cd; 
//	@Transient private String forwarding_agent_name;
//	private String status_of_goods; 
	
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="ia_ea_no",referencedColumnName="ia_ea_no",insertable=false, updatable=false),
				 	@JoinColumn(name="ia_ea_amend_srl_no",referencedColumnName="ia_ea_amend_srl_no",insertable=false, updatable=false)
				  }
				)
	private ImportExportApplicationHeaderEBean importExportApplicationHeader;
	
/**********************************************DOD Part Blocked*******************************
	// Container Cargo Detail
		@OneToMany(mappedBy="containerDODDtl",cascade=CascadeType.ALL)
	    private List<ImportExportApplicationDODEBean> containerDOD;
*********************************************************************************************/
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ctr_load_cd", insertable = false, updatable = false)
	private ContainerLoadEBean containerLoad;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ctr_iso_cd", insertable = false, updatable = false)
	private ContainerISOCodeEBean containerISOCode;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "org_des_port", insertable = false, updatable = false)
	private PortEBean port;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "org_des_country", insertable = false, updatable = false)
	private CountryEBean country;
	
//	@NotFound(action=NotFoundAction.IGNORE)
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "port_of_loading", insertable = false, updatable = false)
//	private PortEBean loadingPortContainer;
//	
//	@NotFound(action=NotFoundAction.IGNORE)
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "port_of_discharge", insertable = false, updatable = false)
//	private PortEBean dischargePortContainer;
//	
	
	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getIa_ea_amend_srl_no() {
		return ia_ea_amend_srl_no;
	}

	public void setIa_ea_amend_srl_no(String ia_ea_amend_srl_no) {
		this.ia_ea_amend_srl_no = ia_ea_amend_srl_no;
	}

	public String getContainer_srl_no() {
		return container_srl_no;
	}

	public void setContainer_srl_no(String container_srl_no) {
		this.container_srl_no = container_srl_no;
	}

//	public String getBill_lading_no() {
//		return bill_lading_no;
//	}
//
//	public void setBill_lading_no(String bill_lading_no) {
//		this.bill_lading_no = bill_lading_no;
//	}

	public String getContainer_no() {
		return container_no;
	}

	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}

	public String getCtr_iso_cd() {
		return ctr_iso_cd;
	}

	public void setCtr_iso_cd(String ctr_iso_cd) {
		this.ctr_iso_cd = ctr_iso_cd;
	}

	public String getCtr_load_cd() {
		return ctr_load_cd;
	}

	public void setCtr_load_cd(String ctr_load_cd) {
		this.ctr_load_cd = ctr_load_cd;
	}

	public String getLine_no() {
		return line_no;
	}

	public void setLine_no(String line_no) {
		this.line_no = line_no;
	}

	public String getSub_line_no() {
		return sub_line_no;
	}

	public void setSub_line_no(String sub_line_no) {
		this.sub_line_no = sub_line_no;
	}

//	public String getContainer_code() {
//		return container_code;
//	}
//
//	public void setContainer_code(String container_code) {
//		this.container_code = container_code;
//	}
//
//	public String getContainer_status() {
//		return container_status;
//	}
//
//	public void setContainer_status(String container_status) {
//		this.container_status = container_status;
//	}
//
//	public String getContainer_temp() {
//		return container_temp;
//	}
//
//	public void setContainer_temp(String container_temp) {
//		this.container_temp = container_temp;
//	}

	public String getContainer_category() {
		return container_category;
	}

	public void setContainer_category(String container_category) {
		this.container_category = container_category;
	}

//	public String getPort_of_loading() {
//		return port_of_loading;
//	}
//
//	public void setPort_of_loading(String port_of_loading) {
//		this.port_of_loading = port_of_loading;
//	}
//
//	public String getPort_of_discharge() {
//		return port_of_discharge;
//	}
//
//	public void setPort_of_discharge(String port_of_discharge) {
//		this.port_of_discharge = port_of_discharge;
//	}
//
//	public String getForwarding_agent_cd() {
//		return forwarding_agent_cd;
//	}
//
//	public void setForwarding_agent_cd(String forwarding_agent_cd) {
//		this.forwarding_agent_cd = forwarding_agent_cd;
//	}
//
//	public String getStatus_of_goods() {
//		return status_of_goods;
//	}
//
//	public void setStatus_of_goods(String status_of_goods) {
//		this.status_of_goods = status_of_goods;
//	}

	public String getApproved_reject_flag() {
		return approved_reject_flag;
	}

	public void setApproved_reject_flag(String approved_reject_flag) {
		this.approved_reject_flag = approved_reject_flag;
	}

	public String getApproved_reject_by() {
		return approved_reject_by;
	}

	public void setApproved_reject_by(String approved_reject_by) {
		this.approved_reject_by = approved_reject_by;
	}

	public Date getApproved_reject_on() {
		return approved_reject_on;
	}

	public void setApproved_reject_on(Date approved_reject_on) {
		this.approved_reject_on = approved_reject_on;
	}

	public String getApproved_reject_on_s() {
		approved_reject_on_s=ModelUtil.dateTimeYYYYToString(this.approved_reject_on);
		return approved_reject_on_s;
	}

	public void setApproved_reject_on_s(String approved_reject_on_s) {
		this.approved_reject_on_s = approved_reject_on_s;
		this.approved_reject_on=ModelUtil.stringToDateTimeYYYY(approved_reject_on_s);
	}

	public String getApproved_reject_remarks() {
		return approved_reject_remarks;
	}

	public void setApproved_reject_remarks(String approved_reject_remarks) {
		this.approved_reject_remarks = approved_reject_remarks;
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

	public ImportExportApplicationHeaderEBean getImportExportApplicationHeader() {
		return importExportApplicationHeader;
	}

	public void setImportExportApplicationHeader(
			ImportExportApplicationHeaderEBean importExportApplicationHeader) {
		this.importExportApplicationHeader = importExportApplicationHeader;
	}
	
/********************************************************************************************************
	public List<ImportExportApplicationDODEBean> getContainerDOD() {
		return containerDOD;
	}

	public void setContainerDOD(List<ImportExportApplicationDODEBean> containerDOD) {
		this.containerDOD = containerDOD;
	}
	
	public void setContainerDODDetails(ImportExportApplicationDODEBean cont) {
		containerDOD=new ArrayList();
		this.containerDOD.add(cont);
	}
**********************************************************************************************************/
	
//	public String getPort_of_loading_name() {
//		if(this.loadingPortContainer != null)
//			return this.loadingPortContainer.getPort_nm();
//		return port_of_loading_name;
//	}
//
//	public void setPort_of_loading_name(String port_of_loading_name) {
//		this.port_of_loading_name = port_of_loading_name;
//	}
//
//	public String getPort_of_discharge_name() {
//		if(this.dischargePortContainer != null)
//			return this.dischargePortContainer.getPort_nm();
//		return port_of_discharge_name;
//	}
//
//	public void setPort_of_discharge_name(String port_of_discharge_name) {
//		this.port_of_discharge_name = port_of_discharge_name;
//	}
//
//	public String getForwarding_agent_name() {
//		return forwarding_agent_name;
//	}
//
//	public void setForwarding_agent_name(String forwarding_agent_name) {
//		this.forwarding_agent_name = forwarding_agent_name;
//	}

	public String getCtr_load_name() {
		if(this.containerLoad != null)
			return this.containerLoad.getCtr_load_desc();
		return ctr_load_name;
	}

	public void setCtr_load_name(String ctr_load_name) {
		this.ctr_load_name = ctr_load_name;
	}

//	public String getContainer_name() {
//		return container_name;
//	}
//
//	public void setContainer_name(String container_name) {
//		this.container_name = container_name;
//	}

	public ContainerISOCodeEBean getContainerISOCode() {
		return containerISOCode;
	}

	public void setContainerISOCode(ContainerISOCodeEBean containerISOCode) {
		this.containerISOCode = containerISOCode;
	}

//	public PortEBean getLoadingPortContainer() {
//		return loadingPortContainer;
//	}
//
//	public void setLoadingPortContainer(PortEBean loadingPortContainer) {
//		this.loadingPortContainer = loadingPortContainer;
//	}
//
//	public PortEBean getDischargePortContainer() {
//		return dischargePortContainer;
//	}
//
//	public void setDischargePortContainer(PortEBean dischargePortContainer) {
//		this.dischargePortContainer = dischargePortContainer;
//	}

	public ContainerLoadEBean getContainerLoad() {
		return containerLoad;
	}

	public void setContainerLoad(ContainerLoadEBean containerLoad) {
		this.containerLoad = containerLoad;
	}

	public String getPcs_ctr_load_cd() {
		if(this.containerLoad != null)
			return this.containerLoad.getPcs_ctr_load_cd();
		return pcs_ctr_load_cd;
	}

	public void setPcs_ctr_load_cd(String pcs_ctr_load_cd) {
		this.pcs_ctr_load_cd = pcs_ctr_load_cd;
	}

	public String getContainer_iso_name() {
		if(this.containerISOCode != null)
			return this.containerISOCode.getCtr_desc();
		return container_iso_name;
	}

	public void setContainer_iso_name(String container_iso_name) {
		this.container_iso_name = container_iso_name;
	}

	public String getPcs_container_iso_cd() {
		if(this.containerISOCode != null)
			return this.containerISOCode.getPcs_ctr_iso_cd();
		return pcs_container_iso_cd;
	}

	public void setPcs_container_iso_cd(String pcs_container_iso_cd) {
		this.pcs_container_iso_cd = pcs_container_iso_cd;
	}
	
//	public String getPcs_loading_port_cd() {
//		if(this.loadingPortContainer != null)
//			return this.loadingPortContainer.getPcs_port_cd();
//		return pcs_loading_port_cd;
//	}
//	public void setPcs_loading_port_cd(String pcs_loading_port_cd) {
//		this.pcs_loading_port_cd = pcs_loading_port_cd;
//	}
//	public String getPcs_discharge_port_cd() {
//		if(this.dischargePortContainer != null)
//			return this.dischargePortContainer.getPcs_port_cd();
//		return pcs_discharge_port_cd;
//	}
//	public void setPcs_discharge_port_cd(String pcs_discharge_port_cd) {
//		this.pcs_discharge_port_cd = pcs_discharge_port_cd;
//	}

	public String getConsignee_name() {
		return consignee_name;
	}

	public void setConsignee_name(String consignee_name) {
		this.consignee_name = consignee_name;
	}

	public String getConsignor_name() {
		return consignor_name;
	}

	public void setConsignor_name(String consignor_name) {
		this.consignor_name = consignor_name;
	}

	public String getHazardious_cargo() {
		return hazardious_cargo;
	}

	public void setHazardious_cargo(String hazardious_cargo) {
		this.hazardious_cargo = hazardious_cargo;
	}

	public String getTrade_type() {
		return trade_type;
	}

	public void setTrade_type(String trade_type) {
		this.trade_type = trade_type;
	}

	public String getCnt_len() {
		return cnt_len;
	}

	public void setCnt_len(String cnt_len) {
		this.cnt_len = cnt_len;
	}

	public String getIgm_no() {
		return igm_no;
	}

	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}

	public Date getIgm_date() {
		return igm_date;
	}

	public void setIgm_date(Date igm_date) {
		this.igm_date = igm_date;
	}

	public String getIgm_date_s() {
		igm_date_s=ModelUtil.dateYYYYToString(this.igm_date);
		return igm_date_s;
	}

	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date=ModelUtil.stringToDateYYYY(igm_date_s);
	}

	public String getReffer_flg() {
		return reffer_flg;
	}

	public void setReffer_flg(String reffer_flg) {
		this.reffer_flg = reffer_flg;
	}

	public String getSb_no() {
		return sb_no;
	}

	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}

	public Date getSb_date() {
		return sb_date;
	}

	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}

	public String getSb_date_s() {
		sb_date_s=ModelUtil.dateYYYYToString(this.sb_date);
		return sb_date_s;
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
		this.sb_date=ModelUtil.stringToDateYYYY(sb_date_s);
	}

	public String getOrg_des_country() {
		return org_des_country;
	}

	public void setOrg_des_country(String org_des_country) {
		this.org_des_country = org_des_country;
	}

	public String getOrg_des_country_name() {
		if(this.country != null)
			return this.country.getCountry_name();
		return org_des_country_name;
	}

	public void setOrg_des_country_name(String org_des_country_name) {
		this.org_des_country_name = org_des_country_name;
	}

	public String getOrg_des_port() {
		return org_des_port;
	}

	public void setOrg_des_port(String org_des_port) {
		this.org_des_port = org_des_port;
	}

	public String getOrg_des_port_name() {
		if(this.port != null)
			return this.port.getPort_nm();
		return org_des_port_name;
	}

	public void setOrg_des_port_name(String org_des_port_name) {
		this.org_des_port_name = org_des_port_name;
	}

	public String getQty_tons() {
		return qty_tons;
	}

	public void setQty_tons(String qty_tons) {
		this.qty_tons = qty_tons;
	}

	public String getCus_dec_id() {
		return cus_dec_id;
	}

	public void setCus_dec_id(String cus_dec_id) {
		this.cus_dec_id = cus_dec_id;
	}

	public Date getCus_dec_doc_dt() {
		return cus_dec_doc_dt;
	}

	public void setCus_dec_doc_dt(Date cus_dec_doc_dt) {
		this.cus_dec_doc_dt = cus_dec_doc_dt;
	}

	public String getCus_dec_doc_dt_s() {
		cus_dec_doc_dt_s=ModelUtil.dateYYYYToString(this.cus_dec_doc_dt);
		return cus_dec_doc_dt_s;
	}
	public void setCus_dec_doc_dt_s(String cus_dec_doc_dt_s) {
		this.cus_dec_doc_dt_s = cus_dec_doc_dt_s;
		this.cus_dec_doc_dt=ModelUtil.stringToDateYYYY(cus_dec_doc_dt_s);
	}

	public PortEBean getPort() {
		return port;
	}

	public void setPort(PortEBean port) {
		this.port = port;
	}

	public CountryEBean getCountry() {
		return country;
	}

	public void setCountry(CountryEBean country) {
		this.country = country;
	}

}
