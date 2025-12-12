package model.containerOperations.transaction.psaSical;

import java.io.Serializable;

public class AdvancedSicalContEBeanPK implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private String container_no;
	
	private String vcn;
	
	

	public AdvancedSicalContEBeanPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public AdvancedSicalContEBeanPK(String container_no,
			String vcn) {
		super();
		this.container_no = container_no;
		this.vcn = vcn;
	}
	
	@Override
	public int hashCode() {
		 return (int) container_no.hashCode() + vcn.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof AdvancedSicalContEBeanPK)) return false;
        AdvancedSicalContEBeanPK pk = (AdvancedSicalContEBeanPK) obj;
        
        return pk.container_no.equals(container_no) && pk.vcn.equals(vcn);
	}

	public String getContainer_no() {
		return container_no;
	}

	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	
	
}
