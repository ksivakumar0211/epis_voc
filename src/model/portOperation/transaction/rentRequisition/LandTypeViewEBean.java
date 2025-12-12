package model.portOperation.transaction.rentRequisition;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@IdClass(LandTypeVwPK.class)
@Table(name="PO_RENT_REQ_LANDTYPE_VW")
public class LandTypeViewEBean implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id private String location_cd;
	@Id private String rent_basis_cd;
	
	private String landtype;
	private String location_name;
	private String active_flag;
	@Transient private String activeFlagDesc;
	private String uom_cd; 
	private String uom;
	//Added by Soumita on 31.03.2013 as instructed by Subhabrata da //
	private String rent_basis;
	// Soumita : Adding Ends //
	
	//Added by Soumita on 19.06.2013 as instructed by Subhabrata da //
		private String zone_id;
	// Soumita : Adding Ends //
	
	//Added by Nivedita on 01.07.2013 as instructed by Subhabrata da //
		private String base_rate;
	// Nivedita : Adding Ends //	
		
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumns(
			  {
			 	@JoinColumn(name="location_cd",referencedColumnName="location_code",insertable=false, updatable=false),
			 	@JoinColumn(name="rent_basis_cd",referencedColumnName="rent_basis",insertable=false, updatable=false)
			  }
			)
	@Transient private RentRequisitionEBean rentRequisitionEBean;
	
	
	public String getLocation_cd() {
		return location_cd;
	}
	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}
	public String getLandtype() {
		return landtype;
	}
	public void setLandtype(String landtype) {
		this.landtype = landtype;
	}
	public String getLocation_name() {
		return location_name;
	}
	public void setLocation_name(String location_name) {
		this.location_name = location_name;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public String getActiveFlagDesc() {
		if (this.active_flag != null) {
			if (this.active_flag.equals("Y"))
				return "Yes";
			else if (this.active_flag.equals("N"))
				return "No";
			else
				return "...";
		}
		return activeFlagDesc;
	}
	public void setActiveFlagDesc(String activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}
	public String getUom_cd() {
		return uom_cd;
	}
	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public RentRequisitionEBean getRentRequisitionEBean() {
		return rentRequisitionEBean;
	}
	public void setRentRequisitionEBean(RentRequisitionEBean rentRequisitionEBean) {
		this.rentRequisitionEBean = rentRequisitionEBean;
	}
	public String getRent_basis_cd() {
		return rent_basis_cd;
	}
	public void setRent_basis_cd(String rent_basis_cd) {
		this.rent_basis_cd = rent_basis_cd;
	}
	public String getRent_basis() {
		return rent_basis;
	}
	public void setRent_basis(String rent_basis) {
		this.rent_basis = rent_basis;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getBase_rate() {
		return base_rate;
	}
	public void setBase_rate(String base_rate) {
		this.base_rate = base_rate;
	}
	
	
}
