package controller.model.agent.master.registration;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PO_MH_AGENT") 
public class AgentRegistrationBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private String party_cd;
	
	private String agent_cd, cmb_srl_no, man_agent_code, man_party_code, sap_party_code, agent_nm, street_no, place, city, district, postal_code, country_cd, tel_no1, tel_no2, tel_no3, fax_no1, fax_no2, mobile1, mobile2, mail_id, cont_person_nm, agent_status, company_reg_no, pan_no, tan_no, del_flag, created_by, modified_by, pcs_party_cd, agent_category, service_tax_reg_no, short_abbr;
	
	private Date created_on, modified_on;

	public String getParty_cd() {
		return party_cd;
	}

	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}

	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}

	public String getCmb_srl_no() {
		return cmb_srl_no;
	}

	public void setCmb_srl_no(String cmb_srl_no) {
		this.cmb_srl_no = cmb_srl_no;
	}

	public String getMan_agent_code() {
		return man_agent_code;
	}

	public void setMan_agent_code(String man_agent_code) {
		this.man_agent_code = man_agent_code;
	}

	public String getMan_party_code() {
		return man_party_code;
	}

	public void setMan_party_code(String man_party_code) {
		this.man_party_code = man_party_code;
	}

	public String getSap_party_code() {
		return sap_party_code;
	}

	public void setSap_party_code(String sap_party_code) {
		this.sap_party_code = sap_party_code;
	}

	public String getAgent_nm() {
		return agent_nm;
	}

	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}

	public String getStreet_no() {
		return street_no;
	}

	public void setStreet_no(String street_no) {
		this.street_no = street_no;
	}

	public String getPlace() {
		return place;
	}

	public void setPlace(String place) {
		this.place = place;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getPostal_code() {
		return postal_code;
	}

	public void setPostal_code(String postal_code) {
		this.postal_code = postal_code;
	}

	public String getCountry_cd() {
		return country_cd;
	}

	public void setCountry_cd(String country_cd) {
		this.country_cd = country_cd;
	}

	public String getTel_no1() {
		return tel_no1;
	}

	public void setTel_no1(String tel_no1) {
		this.tel_no1 = tel_no1;
	}

	public String getTel_no2() {
		return tel_no2;
	}

	public void setTel_no2(String tel_no2) {
		this.tel_no2 = tel_no2;
	}

	public String getTel_no3() {
		return tel_no3;
	}

	public void setTel_no3(String tel_no3) {
		this.tel_no3 = tel_no3;
	}

	public String getFax_no1() {
		return fax_no1;
	}

	public void setFax_no1(String fax_no1) {
		this.fax_no1 = fax_no1;
	}

	public String getFax_no2() {
		return fax_no2;
	}

	public void setFax_no2(String fax_no2) {
		this.fax_no2 = fax_no2;
	}

	public String getMobile1() {
		return mobile1;
	}

	public void setMobile1(String mobile1) {
		this.mobile1 = mobile1;
	}

	public String getMobile2() {
		return mobile2;
	}

	public void setMobile2(String mobile2) {
		this.mobile2 = mobile2;
	}

	public String getMail_id() {
		return mail_id;
	}

	public void setMail_id(String mail_id) {
		this.mail_id = mail_id;
	}

	public String getCont_person_nm() {
		return cont_person_nm;
	}

	public void setCont_person_nm(String cont_person_nm) {
		this.cont_person_nm = cont_person_nm;
	}

	public String getAgent_status() {
		return agent_status;
	}

	public void setAgent_status(String agent_status) {
		this.agent_status = agent_status;
	}

	public String getCompany_reg_no() {
		return company_reg_no;
	}

	public void setCompany_reg_no(String company_reg_no) {
		this.company_reg_no = company_reg_no;
	}

	public String getPan_no() {
		return pan_no;
	}

	public void setPan_no(String pan_no) {
		this.pan_no = pan_no;
	}

	public String getTan_no() {
		return tan_no;
	}

	public void setTan_no(String tan_no) {
		this.tan_no = tan_no;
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

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public String getPcs_party_cd() {
		return pcs_party_cd;
	}

	public void setPcs_party_cd(String pcs_party_cd) {
		this.pcs_party_cd = pcs_party_cd;
	}

	public String getAgent_category() {
		return agent_category;
	}

	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}

	public String getService_tax_reg_no() {
		return service_tax_reg_no;
	}

	public void setService_tax_reg_no(String service_tax_reg_no) {
		this.service_tax_reg_no = service_tax_reg_no;
	}

	public String getShort_abbr() {
		return short_abbr;
	}

	public void setShort_abbr(String short_abbr) {
		this.short_abbr = short_abbr;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public Date getModified_on() {
		return modified_on;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	
	
	
	
}
