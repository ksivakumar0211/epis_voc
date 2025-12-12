package model.containerOperations.transaction.ggaFile;



import model.util.IGenericSBean;

public interface IGgaFileSBeanGeneric  extends IGenericSBean{
	
	public Object generateFile(Object ob[]);
	public Object filteredShow(Object ob);
	public Object getLatestGgaCreationDate(Object ob);
}
