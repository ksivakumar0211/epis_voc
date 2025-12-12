package model.rsm.transaction.dgNonApproval;

import java.io.Serializable;

public class DGNonApprovalEBeanPK  implements Serializable{
	
	private String imdg_un_no;
	private String vcn;
	
	public String getImdg_un_no() {
		return imdg_un_no;
	}

	public void setImdg_un_no(String imdg_un_no) {
		this.imdg_un_no = imdg_un_no;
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

	public DGNonApprovalEBeanPK() {
		super();
	}
	
	public DGNonApprovalEBeanPK(String vcn, String imdg_code_or_page_no, String  imdg_un_no) {
		this.imdg_un_no = imdg_un_no;
		this.vcn = vcn;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}
		if ( ! (o instanceof DGNonApprovalEBeanPK)) {
			return false;
		}
		DGNonApprovalEBeanPK other = (DGNonApprovalEBeanPK) o;
		return ((this.imdg_un_no == other.imdg_un_no) && (this.vcn == other.vcn));
	}

}
