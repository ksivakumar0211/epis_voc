package model.portOperation.transaction.surveyDamage;

import model.util.IGenericSBean;

public interface ISurveyDamageSBeanGeneric  extends IGenericSBean {

	Object showForAdd(Object obj);

	Object filteredShow(Object obj);

	Object populateIaEaNoLookUp(Object obj);

}
