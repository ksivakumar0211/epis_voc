package model.rsm.transaction.iftdgnConsignment;

import java.io.Serializable;

public class IFTDGNConsignmentEBeanPK implements Serializable {
	
	private String vcn;
	private String ca_code;

	public String getCa_code() {
		return ca_code;
	}

	public void setCa_code(String ca_code) {
		this.ca_code = ca_code;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	private static final long serialVersionUID = 1L;

	public IFTDGNConsignmentEBeanPK() {
		super();
	}
	
	public IFTDGNConsignmentEBeanPK(String vcn, String ca_code) {
		this.vcn = vcn;
		this.ca_code = ca_code;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}
		if ( ! (o instanceof IFTDGNConsignmentEBeanPK)) {
			return false;
		}
		IFTDGNConsignmentEBeanPK other = (IFTDGNConsignmentEBeanPK) o;
		return (this.vcn == other.vcn)&& (this.ca_code == other.ca_code);
	}

	

}

