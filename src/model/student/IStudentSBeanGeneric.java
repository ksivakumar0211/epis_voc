package model.student;

import model.util.IGenericSBean;

public interface IStudentSBeanGeneric  extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Object editSave(Object obj);
	public Object getDeptList(Object obj);
	public Object deleteSubject(Object obj);
	public Object filteredShow(Object obj);
	
	//public Object showDetailList(Object obj);
	//public Object addDependent(Object obj);
	//public Object addSkil(Object obj);
	//public Object showDependent(Object obj);
	//public Object showSkil(Object obj);
	//public Object getDependentByPK(Object obj);
	//public Object getSkilByPK(Object obj);
	//Object editDependent(Object obj);
	//Object editSkil(Object obj);
	//Object deleteSkil(Object obj);

}
