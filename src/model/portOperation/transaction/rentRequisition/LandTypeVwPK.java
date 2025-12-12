package model.portOperation.transaction.rentRequisition;

import java.io.Serializable;

public class LandTypeVwPK  implements Serializable {


	private static final long serialVersionUID = 1L;

	private String location_cd;
	private String rent_basis_cd;
	
	
	public LandTypeVwPK() {super();}

	public LandTypeVwPK(String location_cd, String rent_basis_cd) {
		super();
		this.location_cd = location_cd;
		this.rent_basis_cd = rent_basis_cd;
	}

	public int hashCode() {
        return (int) location_cd.hashCode() + rent_basis_cd.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof LandTypeVwPK)) return false;
        LandTypeVwPK pk = (LandTypeVwPK) obj;
        return pk.location_cd.equals(location_cd) && pk.rent_basis_cd.equals(rent_basis_cd);
    }

	public String getLocation_cd() {
		return location_cd;
	}

	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}

	public String getRent_basis_cd() {
		return rent_basis_cd;
	}

	public void setRent_basis_cd(String rent_basis_cd) {
		this.rent_basis_cd = rent_basis_cd;
	}

}


