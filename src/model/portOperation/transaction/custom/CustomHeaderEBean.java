package model.portOperation.transaction.custom;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;


import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;

@Entity
@Table(name="PO_TH_CUSTOM_DOC")
public class CustomHeaderEBean implements IAuditEBean,Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String custom_doc_id;
	
	private String custom_doc_no;
	
	@Temporal(TemporalType.DATE)
	private Date custom_doc_app_dt;
	@Transient private String custom_doc_app_dt_s;
	
	private String custom_house_id;
	
	private String purpose;
	@Transient private String purposeDesc;
	
	private String vcn_no;
	
	private String  port_of_arrival;
	@Transient private String port_of_arrival_desc;
	//For Port Of Arrival (starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "port_of_arrival", insertable = false, updatable = false)
	private PortEBean portOfArrivalBean;
	//For Port Of Arrival (ends)
	
	private String last_port_called;
	@Transient private String last_port_called_desc;
	//For Last Port Called (starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "last_port_called", insertable = false, updatable = false)
	private PortEBean lastPortCalledBean;
	//For Last Port Called (ends)
	
	private String port_called_prior_lpc;
	@Transient private String port_called_prior_lpc_desc;
	//For Port called prior to Last port (starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "last_port_called", insertable = false, updatable = false)
	private PortEBean pcplastPortCalledBean;
	//For Port called prior to Last port (ends)
	
	private String custom_dec_closure;
	private String custom_dec_activity;
	
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	//Custom Cargo Detail
	@OneToMany(mappedBy="customHeader",cascade=CascadeType.ALL)
	private List<CustomCargoDetailEBean> customCargo;
		
	//Custom Container Detail
	@OneToMany(mappedBy="customHeader",cascade=CascadeType.ALL)
	private List<CustomContDetailEBean> customContainer;
	
	//Getter And Setter Methods starts.
	
	public String getCustom_doc_id() {
		return custom_doc_id;
	}

	public void setCustom_doc_id(String custom_doc_id) {
		this.custom_doc_id = custom_doc_id;
	}

	public String getCustom_doc_no() {
		return custom_doc_no;
	}

	public void setCustom_doc_no(String custom_doc_no) {
		this.custom_doc_no = custom_doc_no;
	}

	public Date getCustom_doc_app_dt() {
		return custom_doc_app_dt;
	}

	public void setCustom_doc_app_dt(Date custom_doc_app_dt) {
		this.custom_doc_app_dt = custom_doc_app_dt;
	}

	public String getCustom_doc_app_dt_s() {
		custom_doc_app_dt_s=ModelUtil.dateToString(this.custom_doc_app_dt);
		return custom_doc_app_dt_s;
	}

	public void setCustom_doc_app_dt_s(String custom_doc_app_dt_s) {
		this.custom_doc_app_dt_s = custom_doc_app_dt_s;
		this.custom_doc_app_dt=ModelUtil.stringToDate(custom_doc_app_dt_s);
	}

	public String getCustom_house_id() {
		return custom_house_id;
	}

	public void setCustom_house_id(String custom_house_id) {
		this.custom_house_id = custom_house_id;
	}

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	
	public String getPurposeDesc() {
		if(this.purpose != null)
		{
			if(this.purpose.equals("I"))
				return "Import";
			else 
				if(this.purpose.equals("E"))
					return "Export";
				else
					return "...";
		}
		
		return purposeDesc;
	}

	public void setPurposeDesc(String purposeDesc) {
		this.purposeDesc = purposeDesc;
	}

	public String getVcn_no() {
		return vcn_no;
	}

	public void setVcn_no(String vcn_no) {
		this.vcn_no = vcn_no;
	}

	public String getPort_of_arrival() {
		return port_of_arrival;
	}

	public void setPort_of_arrival(String port_of_arrival) {
		this.port_of_arrival = port_of_arrival;
	}

	public String getPort_of_arrival_desc() {
		if (this.portOfArrivalBean != null)
		{
			return this.portOfArrivalBean.getPort_nm();
		}
		return port_of_arrival_desc;
	}

	public void setPort_of_arrival_desc(String port_of_arrival_desc) {
		this.port_of_arrival_desc = port_of_arrival_desc;
	}


	public PortEBean getPortOfArrivalBean() {
		return portOfArrivalBean;
	}

	public void setPortOfArrivalBean(PortEBean portOfArrivalBean) {
		this.portOfArrivalBean = portOfArrivalBean;
	}

	public String getLast_port_called() {
		return last_port_called;
	}

	public void setLast_port_called(String last_port_called) {
		this.last_port_called = last_port_called;
	}

	public String getLast_port_called_desc() {
		if (this.lastPortCalledBean != null)
		{
			return this.lastPortCalledBean.getPort_nm();
		}
		return last_port_called_desc;
	}

	public void setLast_port_called_desc(String last_port_called_desc) {
		this.last_port_called_desc = last_port_called_desc;
	}

	public PortEBean getLastPortCalledBean() {
		return lastPortCalledBean;
	}

	public void setLastPortCalledBean(PortEBean lastPortCalledBean) {
		this.lastPortCalledBean = lastPortCalledBean;
	}

	public String getPort_called_prior_lpc() {
		return port_called_prior_lpc;
	}

	public void setPort_called_prior_lpc(String port_called_prior_lpc) {
		this.port_called_prior_lpc = port_called_prior_lpc;
	}

	public String getPort_called_prior_lpc_desc() {
		if (this.pcplastPortCalledBean != null)
		{
			return this.pcplastPortCalledBean.getPort_nm();
		}
		return port_called_prior_lpc_desc;
	}

	public void setPort_called_prior_lpc_desc(String port_called_prior_lpc_desc) {
		this.port_called_prior_lpc_desc = port_called_prior_lpc_desc;
	}

	public PortEBean getPcplastPortCalledBean() {
		return pcplastPortCalledBean;
	}

	public void setPcplastPortCalledBean(PortEBean pcplastPortCalledBean) {
		this.pcplastPortCalledBean = pcplastPortCalledBean;
	}

	public String getCustom_dec_closure() {
		return custom_dec_closure;
	}

	public void setCustom_dec_closure(String custom_dec_closure) {
		this.custom_dec_closure = custom_dec_closure;
	}

	public String getCustom_dec_activity() {
		return custom_dec_activity;
	}

	public void setCustom_dec_activity(String custom_dec_activity) {
		this.custom_dec_activity = custom_dec_activity;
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

	public List<CustomCargoDetailEBean> getCustomCargo() {
		return customCargo;
	}

	public void setCustomCargo(List<CustomCargoDetailEBean> customCargo) {
		this.customCargo = customCargo;
	}

	public List<CustomContDetailEBean> getCustomContainer() {
		return customContainer;
	}

	public void setCustomContainer(List<CustomContDetailEBean> customContainer) {
		this.customContainer = customContainer;
	}
		
	//Getter And Setter Methods ends.

}
