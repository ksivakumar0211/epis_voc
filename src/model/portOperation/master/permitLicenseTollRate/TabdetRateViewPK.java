package model.portOperation.master.permitLicenseTollRate;

import java.io.Serializable;



public class TabdetRateViewPK  implements Serializable {

	private static final long serialVersionUID = 1L;

	private String field_code;
    private String tabtype;

    
    public TabdetRateViewPK() {super();}

	public TabdetRateViewPK(String field_code, String tabtype) {
		super();
		this.field_code = field_code;
		this.tabtype = tabtype;
		
	}
	
	public int hashCode() {
        return (int) field_code.hashCode() + tabtype.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof TabdetRateViewPK)) return false;
        TabdetRateViewPK pk = (TabdetRateViewPK) obj;
        return pk.field_code.equals(field_code) && pk.tabtype.equals(tabtype);
    }

	public String getField_code() {
		return field_code;
	}

	public void setField_code(String field_code) {
		this.field_code = field_code;
	}

	public String getTabtype() {
		return tabtype;
	}

	public void setTabtype(String tabtype) {
		this.tabtype = tabtype;
	}

}
