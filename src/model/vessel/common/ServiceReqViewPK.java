package model.vessel.common;

import java.io.Serializable;


public class ServiceReqViewPK implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private String vcn,service_type,sub_service_type;



	public ServiceReqViewPK() {super();}

	public ServiceReqViewPK(String vcn,String service_type,String sub_service_type) {
		super();
		this.vcn = vcn;
		this.service_type = service_type;
		this.sub_service_type = sub_service_type;
	}

	
	
	
	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getService_type() {
		return service_type;
	}

	public void setService_type(String service_type) {
		this.service_type = service_type;
	}

	public String getSub_service_type() {
		return sub_service_type;
	}

	public void setSub_service_type(String sub_service_type) {
		this.sub_service_type = sub_service_type;
	}

	public int hashCode() {
        return (int) vcn.hashCode() + service_type.hashCode() + sub_service_type.hashCode();
    }
	
    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof ServiceReqViewPK)) return false;
        ServiceReqViewPK pk = (ServiceReqViewPK) obj;
        return pk.vcn.equals(vcn) && pk.service_type.equals(service_type) && pk.sub_service_type.equals(sub_service_type);
    }


}


