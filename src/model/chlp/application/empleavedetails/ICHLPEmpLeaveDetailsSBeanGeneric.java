package model.chlp.application.empleavedetails;

import model.util.IGenericSBean;

public abstract interface ICHLPEmpLeaveDetailsSBeanGeneric extends IGenericSBean
{
  public abstract Object showForAdd(Object paramObject);
  public abstract Object populateEmpNumberLookup();
  public abstract Object populateLeaveDescLookup();
  public abstract Object filteredShow(Object ob);
}