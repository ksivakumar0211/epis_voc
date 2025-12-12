package model.containerOperations.util;

import java.util.ArrayList;
import javax.persistence.Query;
import javax.persistence.EntityManager;

public class FilteredSql {
	
	public static Object filteredShow(String[] columnsName, String[] columnsValue, String eBeanName, EntityManager em) {

		StringBuffer sqlBuffer = new StringBuffer();
		//
		sqlBuffer.append("SELECT u FROM " + eBeanName + " u "); 
		
		int size = columnsValue.length;
		int identifier = 0;
		boolean first = false;
		for(int i = 0; i < size; i++){
			if(columnsValue[i].trim().length() > 0){
				if(!first){
					identifier++;
					sqlBuffer.append(" WHERE u." + columnsName[i] + " LIKE ?" + identifier); 
					first = true;
				}else{
					identifier++;
					sqlBuffer.append(" AND u." + columnsName[i] + " LIKE ?" + identifier); 
				}
			}
		}

		String sql = sqlBuffer.toString();
		Query query = em.createQuery(sql);
		
		identifier = 0;
		for(int i = 0; i < size; i++){
			if(columnsValue[i].trim().length() > 0){
				identifier++;
				query.setParameter(identifier, "%" + columnsValue[i].trim() + "%");
			}
		}
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

}
