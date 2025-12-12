package model.view;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.demForUnclaimedCargo.DemForUnclaimedCargoHdrEBean;


@Entity
@Table(name="PO_TH_UNCLAIM_BILL_APPL_NO_VW")
public class DemForUnclaimedCargoViewEBean {

	private static final long serialVersionUID = 1L;
	private String appl_name;
	@Transient private String appl_name_desc; 
	@Id private String appl_no;
	
	private String appl_type; 
	@Transient private String appl_type_desc;
	
	private String vcn; 
	private String vessel_no;
	private String vessel_name;
	private String agent_customer_id;
	private String party_name;
	private String zone_id; 
	private String zone_desc;
	

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "appl_no")
	@Transient private DemForUnclaimedCargoHdrEBean demHeaderEBean;

	public String getAppl_name() {
		return appl_name;
	}

	public void setAppl_name(String appl_name) {
		this.appl_name = appl_name;
	}

	public String getAppl_name_desc() {

		if(this.appl_name != null)
		{
			if(this.appl_name.equals("IA_EA"))
				return "Import/Export Application";
			if(this.appl_name.equals("REQCOC"))
				return "Wharfage Charges";
		}
		return appl_name_desc;
	
	}

	public void setAppl_name_desc(String appl_name_desc) {
		this.appl_name_desc = appl_name_desc;
	}

	public String getAppl_no() {
		return appl_no;
	}

	public void setAppl_no(String appl_no) {
		this.appl_no = appl_no;
	}

	public String getAppl_type() {
		return appl_type;
	}

	public void setAppl_type(String appl_type) {
		this.appl_type = appl_type;
	}

	public String getAppl_type_desc() {

		if(this.appl_type != null)
		{
			if(this.appl_type.equals("I"))
				return "Import";
			if(this.appl_type.equals("E"))
				return "Export";
			if(this.appl_type.equals("T"))
				return "Transhipment";
		}
		return appl_type_desc;
	
	}

	public void setAppl_type_desc(String appl_type_desc) {
		this.appl_type_desc = appl_type_desc;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getAgent_customer_id() {
		return agent_customer_id;
	}

	public void setAgent_customer_id(String agent_customer_id) {
		this.agent_customer_id = agent_customer_id;
	}

	public String getParty_name() {
		return party_name;
	}

	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getZone_desc() {
		return zone_desc;
	}

	public void setZone_desc(String zone_desc) {
		this.zone_desc = zone_desc;
	}

	public DemForUnclaimedCargoHdrEBean getDemHeaderEBean() {
		return demHeaderEBean;
	}

	public void setDemHeaderEBean(DemForUnclaimedCargoHdrEBean demHeaderEBean) {
		this.demHeaderEBean = demHeaderEBean;
	}	
	
}
