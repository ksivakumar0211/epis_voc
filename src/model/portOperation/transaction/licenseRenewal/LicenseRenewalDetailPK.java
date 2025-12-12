package model.portOperation.transaction.licenseRenewal;

import java.io.Serializable;


public class LicenseRenewalDetailPK  implements Serializable{
	
	private static final long serialVersionUID = 1L;
	String license_renewal_number,license_document_number, license_amendment_number;
	
	public LicenseRenewalDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public LicenseRenewalDetailPK(String license_renewal_number,String license_document_number, String license_amendment_number) 
	{
		super();
		this.license_renewal_number = license_renewal_number;	
		this.license_document_number = license_document_number;		
		this.license_amendment_number = license_amendment_number;
	}
	
	public int hashCode() {
        return (int) license_renewal_number.hashCode() + license_document_number.hashCode() + license_amendment_number.hashCode() ;
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof LicenseRenewalDetailPK)) return false;
        LicenseRenewalDetailPK pk = (LicenseRenewalDetailPK) obj;
        return pk.license_renewal_number.equals(license_renewal_number) && pk.license_document_number.equals(license_document_number) && pk.license_amendment_number.equals(license_amendment_number) ;        		
    }
    
    
	public String getLicense_renewal_number() {
		return license_renewal_number;
	}
	public void setLicense_renewal_number(String license_renewal_number) {
		this.license_renewal_number = license_renewal_number;
	}
	public String getLicense_document_number() {
		return license_document_number;
	}
	public void setLicense_document_number(String license_document_number) {
		this.license_document_number = license_document_number;
	}
	public String getLicense_amendment_number() {
		return license_amendment_number;
	}
	public void setLicense_amendment_number(String license_amendment_number) {
		this.license_amendment_number = license_amendment_number;
	}

}
