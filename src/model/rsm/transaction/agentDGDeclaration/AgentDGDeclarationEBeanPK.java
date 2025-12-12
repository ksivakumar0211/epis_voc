package model.rsm.transaction.agentDGDeclaration;

import java.io.Serializable;

public class AgentDGDeclarationEBeanPK implements Serializable {
	
	public String getImdg_un_no() {
		return imdg_un_no;
	}

	public void setImdg_un_no(String imdg_un_no) {
		this.imdg_un_no = imdg_un_no;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	private String imdg_un_no;
	
	private String vcn;

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	private static final long serialVersionUID = 1L;

	public AgentDGDeclarationEBeanPK() {
		super();
	}
	
	public AgentDGDeclarationEBeanPK(String vcn, String  imdg_un_no) {
		this.imdg_un_no = imdg_un_no;
		this.vcn = vcn;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}
		if ( ! (o instanceof AgentDGDeclarationEBeanPK)) {
			return false;
		}
		AgentDGDeclarationEBeanPK other = (AgentDGDeclarationEBeanPK) o;
		return ((this.imdg_un_no == other.imdg_un_no) && (this.vcn == other.vcn));
	}

	

}
