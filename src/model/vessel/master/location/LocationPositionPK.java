package model.vessel.master.location;

import java.io.Serializable;


public class LocationPositionPK implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private String location_cd;
    private String position_cd;
    private String department_cd;



	public LocationPositionPK() {super();}

	public LocationPositionPK(String location_cd, String position_cd, String department_cd) {
		super();
		this.location_cd = location_cd;
		this.position_cd = position_cd;
		this.department_cd = department_cd;
	}

	
	
	public String getLocation_cd() {
		return location_cd;
	}

	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}

	public String getPosition_cd() {
		return position_cd;
	}

	public void setPosition_cd(String position_cd) {
		this.position_cd = position_cd;
	}
	
	public String getDepartment_cd() {
		return department_cd;
	}

	public void setDepartment_cd(String department_cd) {
		this.department_cd = department_cd;
	}

	public int hashCode() {
        return (int) location_cd.hashCode() + position_cd.hashCode() + department_cd.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof LocationPositionPK)) return false;
        LocationPositionPK pk = (LocationPositionPK) obj;
        return pk.location_cd.equals(location_cd) && pk.position_cd.equals(position_cd) && pk.department_cd.equals(department_cd);
    }


}


