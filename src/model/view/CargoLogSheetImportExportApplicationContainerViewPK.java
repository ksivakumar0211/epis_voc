package model.view;

import java.io.Serializable;

public class CargoLogSheetImportExportApplicationContainerViewPK implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String ia_ea_no; 
	private String container_srl_no;
	public CargoLogSheetImportExportApplicationContainerViewPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CargoLogSheetImportExportApplicationContainerViewPK(String ia_ea_no,
			String container_srl_no) {
		super();
		this.ia_ea_no = ia_ea_no;
		this.container_srl_no = container_srl_no;
	}
	@Override
	public int hashCode() {
		 return (int) ia_ea_no.hashCode() + container_srl_no.hashCode() ;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof CargoLogSheetImportExportApplicationContainerViewPK)) return false;
        CargoLogSheetImportExportApplicationContainerViewPK pk = (CargoLogSheetImportExportApplicationContainerViewPK) obj;
        
        return pk.ia_ea_no.equals(ia_ea_no) && pk.container_srl_no.equals(container_srl_no);
	}
	
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getContainer_srl_no() {
		return container_srl_no;
	}
	public void setContainer_srl_no(String container_srl_no) {
		this.container_srl_no = container_srl_no;
	}

}
