package model.portOperation.application.beApplication;

import java.io.Serializable;

public class BEApplicationContainerPK implements Serializable{
	
private static final long serialVersionUID = 1L;
	
	private String chpoi09_document_number;
	private String chpoi09_amendment_number;
	private String chpoi09_cont_srl_no;
	
	public BEApplicationContainerPK()		//No argument constructor 
	{
		super();						//invokes the constructor of the parent class.
	}
	
	public BEApplicationContainerPK(String cdn, String can, String ccsn) //Two argument constructor
	{
		super();
		this.chpoi09_document_number = cdn;
		this.chpoi09_amendment_number = can;
		this.chpoi09_cont_srl_no = ccsn;
		
	}
	
	public int hashCode()
	{
		return (int) chpoi09_document_number.hashCode() +  chpoi09_amendment_number.hashCode() + chpoi09_cont_srl_no.hashCode();
	}
	
	public boolean equals(Object obj)
	{
		if (obj == null)return false;
		if (obj == this)return true;
		if (!(obj instanceof BEApplicationContainerPK)) return false;
		
		BEApplicationContainerPK pk = (BEApplicationContainerPK) obj;
        return pk.chpoi09_document_number.equals(chpoi09_document_number) && pk.chpoi09_amendment_number.equals(chpoi09_amendment_number) && pk.chpoi09_cont_srl_no.equals(chpoi09_cont_srl_no);
	}


}
