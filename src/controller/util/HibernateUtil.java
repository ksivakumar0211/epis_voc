package controller.util;

import java.io.Serializable;
import java.net.URLDecoder;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class HibernateUtil {

    private static final SessionFactory sessionFactory;
    public static Gson gson;
    public static Gson gsondt;
    public static DateFormat df;
    public static DateFormat dtf;
    public static DateFormat dsf;

    static {
        try {
        	
          // Create the SessionFactory from hibernate.cfg.xml
      	  sessionFactory = new org.hibernate.cfg.AnnotationConfiguration().configure("/controller/hibernate.cfg.xml")
      	  .buildSessionFactory();
      	  System.out.println("SessionFactory Created...");
      	  gson = new GsonBuilder()
      	  .setDateFormat("dd-MM-yyyy")
      	  .create();
      	  gsondt = new GsonBuilder()
      	  .setDateFormat("dd-MM-yyyy HH:mm")
      	  .create();
      	  df = new SimpleDateFormat("dd-MM-yyyy");
      	  dtf = new SimpleDateFormat("dd-MM-yyyy HH:mm");
      	  dsf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
      	  
        } catch (Throwable ex) {
        	ex.printStackTrace();
            // Make sure you log the exception, as it might be swallowed
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
    
    
    public static String savePojo(Object pojo){
  	Session session = HibernateUtil.getSessionFactory().getCurrentSession();
  	Transaction trans = session.beginTransaction();
		session.saveOrUpdate(pojo);
		trans.commit();
		return "Record Saved Successfully";  
    }
    
    public static String deletePojo(Object ob){
  		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
  		Transaction trans = session.beginTransaction();
  		session.delete(ob);
  		trans.commit();
  		return "Record Deleted Successfully";    	  
    }
    
    
    public static Object getPojoFromJson(String json, Class<?> classOfT){
		return getPojoFromJson(json, classOfT, false);
    }

    public static Object getPojoFromJson(String json, Class<?> classOfT, boolean dt){
		if(dt) 	return gsondt.fromJson(json, classOfT);
		else  	return gson.fromJson(json, classOfT);
    }
    
    
    public static String getPojoJson(Class<?> cls, Object id){
		return getPojoJson(cls, id,false);
    }

    public static String getPojoJson(Class<?> cls, Object id, boolean dt){
		if(dt)return gsondt.toJson(getPojo(cls,id));
		else return gson.toJson(getPojo(cls,id));
    }

    
    public static Serializable getPojo(Class<?> cls, Object id){
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		Transaction trans = session.beginTransaction();
		Serializable pojo = (Serializable)session.get(cls, (Serializable)id);
		trans.commit();
		return pojo;
    }
    
    public static String getPojoJsonList(String hql, Object[] params, PageConfig pageConfig){
    	
    	return getPojoJsonList(hql, params, pageConfig, false);
    }
    
    public static String getPojoJsonList(String hql, Object[] params, PageConfig pageConfig, boolean dt){
		
    	Object[] data = HibernateUtil.getPojoList(hql, params, pageConfig);
    	if(dt)return gsondt.toJson(data[0]) + "###" + data[1];
    	else return gson.toJson(data[0]) + "###" + data[1];
    }
    
    private static boolean isDate(String date){
    	if(checkDateTime(date)>0)return true;
    	else return false;
    }
    
    private static int checkDateTime(String date){
    	
    	if(date.length()==10 && date.charAt(2)=='-' && date.charAt(5)=='-')return 1;
    	if(date.length()==16 && date.charAt(2)=='-' && date.charAt(5)=='-' && date.charAt(13)==':')return 2;
    	if(date.length()==19 && date.charAt(2)=='-' && date.charAt(5)=='-' && date.charAt(13)==':')return 3;
    	return 0;
    }
    
    private static Timestamp getTimestamp(String date){
    	
			try {
				
				if(date.length()==10)return new Timestamp(df.parse(date).getTime());
				if(date.length()==16)return new Timestamp(dtf.parse(date).getTime());
				if(date.length()==19)return new Timestamp(dsf.parse(date).getTime());
				
			}catch (ParseException e) {
				e.printStackTrace();
			}
			return null;
    }

    
    public static String getDateStr(Date date){
    	return df.format(date);
    }
    
    public static boolean isParamPresent(String[] params, String search){
    	String[] searchAry = search.split(",");
    	int count = 0;
    	for(int i=0;i<searchAry.length;i++){
        	for(int j=0;j<params.length;j+=2){
        		if(params[j].endsWith(searchAry[i]))count++;
        	}
    	}
    	if(count==searchAry.length)return true;
    	else return false;
    }
    

    public static String getNativeInputList(String sql, String param){
    	Session session = HibernateUtil.getSessionFactory().getCurrentSession();
    	Transaction trans = session.beginTransaction();
    	try{
        	Query query=session.createSQLQuery(sql);
        	if(param!=null){
            	String[] pary = null;
        		if(param.indexOf("##")==-1)pary = new String[]{param};
            	else pary = param.split("##");
            	for(int i=0;i<pary.length;i++)query.setParameter("" + (i+1), pary[i]);
        	}
       	    List<?> list = query.list();
        	trans.commit();
        	return gson.toJson(list);
    	}
    	catch(Exception e){
    		trans.rollback();
    		e.printStackTrace();
    		return null;
    	}
    }
    
    
    
    public static String getInputList(String hql, String param){
    	Session session = HibernateUtil.getSessionFactory().getCurrentSession();
  	  	Transaction trans = session.beginTransaction();
    	Query query=session.createQuery(hql);
    	if(param!=null)query.setParameter("param", ""+param+"%");
   	    List<?> list = query.list();
    	trans.commit();
    	return gson.toJson(list);
    }
    
    public static String getInputList(String hql, String[] param){
    	Session session = HibernateUtil.getSessionFactory().getCurrentSession();
  	  	Transaction trans = session.beginTransaction();
    	Query query=session.createQuery(hql);
    	for(int i=0;i<param.length;i+=2)query.setParameter(param[i], "%"+param[i+1]+"%");
   	    List<?> list = query.list();
    	trans.commit();
    	return gson.toJson(list);
    }

    
    
    public static List<?> getPojoListFromRequest(String hql, HttpServletRequest request){

    	System.out.println(hql);
    	
    	Object[] params = getParamsFromQueryString(request);
    	
	  	Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		  	Transaction trans = session.beginTransaction();
	  	 Query query=session.createQuery(hql);
	  	  if(params!=null && params.length>1){
	  		  for(int i=0;i<params.length;i+=2){
	  			  if(params[i+1] instanceof Object[]){
	  				  query.setParameterList((String)params[i], (Object[])params[i+1]);
	  			  }
	  			  else{
	  				  System.out.println(params[i]+"="+params[i+1]);
	  				  if(isDate((String)params[i+1])){
	    					  try {
								query.setDate( (String)params[i], df.parse(params[i+1].toString()));
							} catch (ParseException e) {
								e.printStackTrace();
							}
	    				  }
	  				  else {
	    					  String val = params[i+1].toString();
	    					  query.setParameter( (String)params[i], val);
	  				  }
	  			  }
	  		  }
	  	  }
    	  List<?> list = query.list();
    	  trans.commit();
    	  return list;
  }
    
    
    
    public static List<?> getPojoList(String hql, Object[] params){

    	System.out.println(hql);
	  	Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		  	Transaction trans = session.beginTransaction();
	  	 Query query=session.createQuery(hql);
	  	  if(params!=null && params.length>1){
	  		  for(int i=0;i<params.length;i+=2){
	  			  if(params[i+1] instanceof Object[]){
	  				  query.setParameterList((String)params[i], (Object[])params[i+1]);
	  			  }
	  			  else{
	  				  System.out.println(params[i]+"="+params[i+1]);
	  				  if(isDate((String)params[i+1])){
	    					  try {
								query.setDate( (String)params[i], df.parse(params[i+1].toString()));
							} catch (ParseException e) {
								e.printStackTrace();
							}
	    				  }
	  				  else {
	    					  String val = params[i+1].toString();
	    					  query.setParameter( (String)params[i], val);
	  				  }
	  			  }
	  		  }
	  	  }
    	  List<?> list = query.list();
    	  trans.commit();
    	  return list;
  }
    

    public static Object[] getPojoList(String hql, Object[] params, PageConfig pageConfig){

    	  for(int i=0;i<params.length;i+=2){
    		  if(params[i].toString().startsWith("search_") && hql.indexOf(":"+params[i].toString().substring(7))>=0)
    			  params[i] = params[i].toString().substring(7);
    	  }
    			  
    	  if(params!=null){
      		  String clause = " where 1=1";
      		  for(int i=0;i<params.length;i+=2){
      			  if(params[i].toString().startsWith("search_")){
      				  if(isDate((String)params[i+1])){
      					clause += " and " + params[i].toString().substring(7) + " = :"+params[i];
      				  }
      				  else clause += " and upper(" + params[i].toString().substring(7) + ") like upper(:"+params[i] + ")";
      			  }
      		  }
      		  if(hql.indexOf("where")>0){
    			  hql = hql.substring(0, hql.indexOf("where")) + clause + " and " + hql.substring(hql.indexOf("where")+5);
    		  }
      		  else hql += clause;
      	  }
    	  
      	  
      	  if(pageConfig.getSortColumn()!=null && pageConfig.getSortColumn().length()>0){
      		  if(hql.indexOf("order by")>0){
      			  hql = hql.substring(0, hql.indexOf("order by")) + " order by " +  pageConfig.getSortColumn() + " " +  pageConfig.getSortDirection();
      		  }
      		  else  hql += " order by " +  pageConfig.getSortColumn() + " " +  pageConfig.getSortDirection();  
      	  }
      	  String hql_count = "select count(*) " + hql.substring(hql.toLowerCase().indexOf("from "), (hql+"order").toLowerCase().indexOf("order"));
      	  
      	System.out.println(hql_count);
      	System.out.println(hql);
    	
    	
    	Session session = HibernateUtil.getSessionFactory().getCurrentSession();
  	  	Transaction trans = session.beginTransaction();
    	Query query=session.createQuery(hql_count);
      	  if(params!=null && params.length>1){
      		  for(int i=0;i<params.length;i+=2){
      			  if(hql.indexOf(":"+params[i])==-1)continue;
      			  if(params[i+1] instanceof Object[]){
      				  query.setParameterList((String)params[i], (Object[])params[i+1]);
      			  }
      			  else{
      				  if(isDate((String)params[i+1])){
      					  try {
							query.setDate( (String)params[i], df.parse(params[i+1].toString()));
						} catch (ParseException e) {
							e.printStackTrace();
						}
      				  }
      				  else {
      					  String val = params[i+1].toString();
      					  if(!((String)params[i]).startsWith("ses_") && !(val.indexOf("-")==2))val = val.replace('*', '%') + "%";
      					  query.setParameter( (String)params[i], val);
      				  }
      			  }
      		  }
      	  }
      	  
      	 int totalRecords = Integer.parseInt(query.uniqueResult().toString());
      	 System.out.println("Total Records: "+totalRecords);
      	  
      	 query=session.createQuery(hql);
    	  if(params!=null && params.length>1){
    		  for(int i=0;i<params.length;i+=2){
    			  if(hql.indexOf(":"+params[i])==-1)continue;
    			  if(params[i+1] instanceof Object[]){
    				  query.setParameterList((String)params[i], (Object[])params[i+1]);
    			  }
    			  else{
      				  if(isDate((String)params[i+1])){
      					  try {
							query.setDate( (String)params[i], df.parse(params[i+1].toString()));
						} catch (ParseException e) {
							e.printStackTrace();
						}
      				  }
      				  else {
      					  String val = params[i+1].toString();
      					  if(!((String)params[i]).startsWith("ses_") && !(val.indexOf("-")==2))val = val.replace('*', '%') + "%";
      					  query.setParameter( (String)params[i], val);
      				  }
    			  }
    		  }
    	  }
    	  
    	  int start = Integer.parseInt(pageConfig.getOffset());  
      	  int limit = totalRecords; 
      	  if ( Integer.parseInt(pageConfig.getLimit()) > 0) {  
      		  limit = Math.min(0 + Integer.parseInt(pageConfig.getLimit()), limit);  
      	  }  
      	  
      	  System.out.println("Start Limit: " + start + "," + limit);
      	  
      	  query.setFirstResult(start);
      	  query.setMaxResults(limit);
      	  
      	  List<?> list = query.list();
      	  trans.commit();
      	  
      	  return new Object[]{list,totalRecords};
    }
    
  
    public static String getNativeJsonList(String sql, Object[] params, PageConfig pageConfig){
    	
    	return getNativeJsonList(sql, params, pageConfig, false);
    }
    
    public static String getNativeJsonList(String sql, Object[] params, PageConfig pageConfig, boolean dt){
		
    	Object[] data = HibernateUtil.getNativeList(sql, params, pageConfig);
    	if(dt)return gsondt.toJson(data[0]) + "###" + data[1];
    	else return gson.toJson(data[0]) + "###" + data[1];
    }
    
    public static Object[] getNativeList(String sql, Object[] params, PageConfig pageConfig){

	  	sql = sql.replaceAll("WHERE", "where");
	  	sql = sql.replaceAll("ORDER BY", "order by");
    	
	  	if(params!=null){
	  		
			  for(int i=0;i<params.length;i+=2){
					String param = (String)params[i];  
					if(param.endsWith("_rs") && sql.indexOf(":"+ param.substring(0, param.length()-3) ) >=0){
						params[i] = param.substring(0, param.length()-3);
					}
			  }
	  		
	  		  String clause = " where 1=1";
	  		  for(int i=0;i<params.length;i+=2){
	  			  	  String param = (String)params[i];
	    			  if(param.endsWith("_rs")){
	    				  if(isDate((String)params[i+1])){
	    					clause += " and " + param.substring(0, param.length()-3) + " = :"+param;
	    				  }
	    				  else {
	    					  params[i+1] = "%"+params[i+1]+"%";
	    					  clause += " and nvl(upper(" + param.substring(0, param.length()-3) + "),'X') like upper(:"+ param + ")";
	    				  }
	    			  }
	    		}
	    		if(sql.indexOf("where")>0){
	    			  sql = sql.substring(0, sql.indexOf("where")) + clause + " and " + sql.substring(sql.indexOf("where")+5);
	    		}
	    		else sql += clause;
	  	}
	    if(pageConfig.getSortColumn()!=null && pageConfig.getSortColumn().length()>0){
	    		  if(sql.indexOf("order by")>0){
	    			  sql = sql.substring(0, sql.indexOf("order by")) + " order by " +  pageConfig.getSortColumn() + " " +  pageConfig.getSortDirection();
	    		  }
	    		  else  sql += " order by " +  pageConfig.getSortColumn() + " " +  pageConfig.getSortDirection();  
	    }
	    String sql_count = "select count(*) " + sql.substring(sql.toLowerCase().indexOf("from "), (sql+"order").toLowerCase().indexOf("order"));
	    	  
	    System.out.println(sql_count);
		System.out.println(sql);
  	
	    Session session = HibernateUtil.getSessionFactory().getCurrentSession();
	  	Transaction trans = session.beginTransaction();
	  	try{
	  		Query query = session.createSQLQuery(sql_count);
		  	
	    	if(params!=null && params.length>1){
	    		  for(int i=0;i<params.length;i+=2){
	    			  if(sql.indexOf(":"+params[i])==-1)continue;
	    			  if(params[i+1] instanceof Object[]){
	    				  query.setParameterList((String)params[i], (Object[])params[i+1]);
	    			  }
	    			  else{
	    				  if(isDate((String)params[i+1])){
								query.setTimestamp( (String)params[i], getTimestamp(params[i+1].toString()));
	    				  }
	    				  else {
	    					  query.setParameter( (String)params[i], params[i+1].toString());
	    				  }
	    			  }
	    		  }
	    	}
	    	 
	    	int totalRecords = Integer.parseInt(query.uniqueResult().toString());
	    	System.out.println("Total Records: "+totalRecords);
	    	  
	    	query=session.createSQLQuery(sql);
		  	  if(params!=null && params.length>1){
		  		  for(int i=0;i<params.length;i+=2){
		  			  if(sql.indexOf(":"+params[i])==-1)continue;
		  			  if(params[i+1] instanceof Object[]){
		  				  query.setParameterList((String)params[i], (Object[])params[i+1]);
		  			  }
		  			  else{
		    				  if(isDate((String)params[i+1])){
		    					  try {
									query.setDate( (String)params[i], df.parse(params[i+1].toString()));
								} catch (ParseException e) {
									e.printStackTrace();
								}
		    				  }
		    				  else {
		    					  String val = params[i+1].toString();
		    					  if(!((String)params[i]).startsWith("ses_") && !(val.indexOf("-")==2))val = val.replace('*', '%') + "%";
		    					  query.setParameter( (String)params[i], val);
		    				  }
		  			  }
		  		  }
		  	}
		  	  
		  	int start = Integer.parseInt(pageConfig.getOffset());  
		    int limit = totalRecords; 
		    if ( Integer.parseInt(pageConfig.getLimit()) > 0) {  
		    		  limit = Math.min(0 + Integer.parseInt(pageConfig.getLimit()), limit);  
	    	}  
	    	  
	    	System.out.println("Start Limit: " + start + "," + limit);
	    	  
	    	query.setFirstResult(start);
	    	query.setMaxResults(limit);
	    	  
	    	List<?> list = query.list();
	    	trans.commit();
	    	  
	    	return new Object[]{list,totalRecords};
	  		
	  	}catch(Exception e){
	  		e.printStackTrace();
	  		trans.rollback();
	  		return null;
	  	}
	  	
  }
      
    
    
    public static void executeProcedure(String proc, String[] params){
    	// executeProcedure("SYNC_TABLE(:t1,:t2)", new String[]{"t1","APPLICANT_TEST","t2","APPLICANT"});
    	Session session = HibernateUtil.getSessionFactory().getCurrentSession();
  	  	Transaction trans = session.beginTransaction();
    	Query query = session.createSQLQuery("CALL " + proc);
    	if(params!=null)for(int i=0;i<params.length;i+=2)query.setParameter(params[i], params[i+1]);
    	query.executeUpdate();
    	trans.commit();
    }
    
    
    public static int executeSQL(String sql, String[] params){
    	Session session = HibernateUtil.getSessionFactory().getCurrentSession();
  	  	Transaction trans = session.beginTransaction();
    	Query query = session.createSQLQuery(sql);
    	if(params!=null)for(int i=0;i<params.length;i+=2)query.setParameter(params[i], params[i+1]);
    	int rtn = query.executeUpdate();
    	trans.commit();
    	return rtn;
    }
    
    public static Object getObjectFromQueryString(HttpServletRequest request, Gson gs, Class<?> cls){
    	String[] ary = HibernateUtil.getParamsFromQueryString(request);
    	for(int i=0;i<ary.length;i+=2){
    		String data = ary[i+1];
    		if(checkDateTime(data)==1)ary[i+1] = data + " 00:00";
    	}
    	String str = gs.toJson( HibernateUtil.getParamMap(ary) );
    	return gs.fromJson(str, cls);
    }
    
	
    
    public static Map<String,String> getParamMap(String[] params){
    	HashMap<String,String> map = new HashMap<String,String>();
    	if(params==null || params.length<2)return map;
    	for(int i=0;i<params.length;i+=2)if(params[i+1].length()>=0)map.put(params[i], params[i+1]);
    	return map;
    }
  
    
    
 
    
    
    
    public static String[] getParamsFromQueryString(HttpServletRequest request){
    	String param = request.getParameter("Params");
    	if(param==null)return null;
    	
    	System.out.println(param);
    	
    	String[] pary = param.split("&");
    	String[] params = new String[pary.length*2];
    	int cnt = 0;
    	for(String p: pary){
    		String[] pa = p.split("=");
    		params[cnt++] = pa[0];
    		try {
				params[cnt] = URLDecoder.decode(pa[1], "UTF-8");
			} catch (Exception e) {
				params[cnt] = "";
			}
    		cnt++;
    	}
    	return params;
    }
    
    
    
    public static String getPojoJsonList(String hql, HttpServletRequest request){
    	
    	return getPojoJsonList(hql, request, false);
    }
    
    
    public static String getPojoJsonList(String hql, HttpServletRequest request, boolean dt){
		
    	Object[] data = HibernateUtil.getPojoList(hql, request);
    	
    	if(dt)return"{\"total\":"+data[1]+",\"rows\":"+ gsondt.toJson(data[0])+"}";
    	else return"{\"total\":"+data[1]+",\"rows\":"+ gson.toJson(data[0])+"}";
    }    
    
    
    public static Object[] getPojoList(String hql, HttpServletRequest request){
    	
      String[] params = getParamsFromQueryString(request);
      PageConfig pageConfig = new PageConfig(request);
      
  	  if(params!=null){
  		  
  		  	for(int i=0;i<params.length;i+=2){
  	  		  if(params[i].toString().startsWith("search_") && hql.indexOf(":"+params[i].toString().substring(7))>=0)
  	  			  params[i] = params[i].toString().substring(7);
  		  	}

    		  String clause = " where 1=1";
    		  for(int i=0;i<params.length;i+=2){
    			  if(params[i].toString().startsWith("search_") && params[i+1]!=""){
    				  if(checkDateTime(params[i+1])==1)clause += " and " + params[i].toString().substring(7) + " = to_date(:"+params[i]+",'dd-mm-rrrr')";
    				  else if (checkDateTime(params[i+1])==1)clause += " and " + params[i].toString().substring(7) + " to_date(:"+params[i]+",'dd-mm-rrrr hh24:mi')";
    				  else clause += " and upper(" + params[i].toString().substring(7) + ") like upper(:"+params[i] + ")";
    			  }
    		  }
    		  if(hql.indexOf("where")>0){
  			  hql = hql.substring(0, hql.indexOf("where")) + clause + " and " + hql.substring(hql.indexOf("where")+5);
  		  }
    		  else hql += clause;
  	  }
  	  
    	  
	  if(pageConfig.getSortColumn()!=null && pageConfig.getSortColumn().length()>0){
    		  if(hql.indexOf("order by")>0){
    			  hql = hql.substring(0, hql.indexOf("order by")) + " order by " +  pageConfig.getSortColumn() + " " +  pageConfig.getSortDirection();
    		  }
    		  else  hql += " order by " +  pageConfig.getSortColumn() + " " +  pageConfig.getSortDirection();  
   	  }
    	  
   	  String hql_count = "select count(*) " + hql.substring(hql.toLowerCase().indexOf("from "), (hql+"order").toLowerCase().indexOf("order"));
   	  //String hql_count = "select count(*) from (" + hql+ ")";
    	  
   	  System.out.println(hql_count);
   	  System.out.println(hql);
  	
  	
  	  Session session = HibernateUtil.getSessionFactory().getCurrentSession();
	  Transaction trans = session.beginTransaction();
	  Query query= null;int totalRecords = 0;
	  
	  if(pageConfig.getOffset().equals("0")){
		  query=session.createQuery(hql_count);
	  	  if(params!=null && params.length>1){
	    		  for(int i=0;i<params.length;i+=2){
	    			  if(hql.indexOf(":"+params[i])==-1)continue;
					  if(isDate((String)params[i+1])){
						  try {
							query.setDate( (String)params[i], df.parse(params[i+1].toString()));
						} catch (ParseException e) {
							e.printStackTrace();
						}
					  }
					  else {
						  String val = params[i+1].toString();
						  if(!((String)params[i]).startsWith("ses_") && !(val.indexOf("-")==2))val = val.replace('*', '%') + "%";
						  query.setParameter( (String)params[i], val);
					  }
	    		  }
	  	  }
	    	  
	  	  totalRecords = Integer.parseInt(query.uniqueResult().toString());
	  	  request.getSession().setAttribute("Total_Records", new Integer(totalRecords));
	  }
	  else totalRecords = (Integer)request.getSession().getAttribute("Total_Records");
  	  
  	  System.out.println("Total Records: "+totalRecords);
    	  
  	  query=session.createQuery(hql);
  	  if(params!=null && params.length>1){
  		  for(int i=0;i<params.length;i+=2){
  			  if(hql.indexOf(":"+params[i])==-1)continue;
			  if(isDate((String)params[i+1])){
				  try {
					query.setDate( (String)params[i], df.parse(params[i+1].toString()));
				} catch (ParseException e) {
					e.printStackTrace();
				}
			  }
			  else {
				  String val = params[i+1].toString();
				  if(!((String)params[i]).startsWith("ses_") && !(val.indexOf("-")==2))val = val.replace('*', '%') + "%";
				  query.setParameter( (String)params[i], val);
			  }
  		  }
  	  }
  	  
  	  int start = Integer.parseInt(pageConfig.getOffset());  
    	  int limit = totalRecords; 
    	  if ( Integer.parseInt(pageConfig.getLimit()) > 0) {  
    		  limit = Math.min(0 + Integer.parseInt(pageConfig.getLimit()), limit);  
    	  }  
    	  
    	  System.out.println("Start Limit: " + start + "," + limit);
    	  
    	  query.setFirstResult(start);
    	  query.setMaxResults(limit);
    	  
    	  List<?> list = query.list();
    	  trans.commit();
    	  
    	  return new Object[]{list,totalRecords};
  }
  
    
    
    
    
    
    public static String getComboList(String hql, String param){
    	Session session = HibernateUtil.getSessionFactory().getCurrentSession();
  	  	Transaction trans = session.beginTransaction();
    	Query query=session.createQuery(hql);
    	if(param!=null)query.setParameter("param", ""+param+"%");
   	    List<?> list = query.list();
    	trans.commit();
    	List<KeyValue> nlist = new ArrayList<KeyValue>();
    	for(int i=0;i<list.size();i++){
    		nlist.add(new KeyValue((Object[])list.get(i)));
    	}
    	return gson.toJson(nlist);
    }


    
	public static String getLOV(String sql, String headings){
		return getLOV(sql,headings,null);
    }

    @SuppressWarnings("unchecked")
	public static String getLOV(String sql, String headings, String[] params){
    	
    	System.out.println(sql);
    	Session session = HibernateUtil.getSessionFactory().getCurrentSession();
  	  	Transaction trans = session.beginTransaction();
    	Query query=null;
    	if(sql.indexOf("Bean")>0)query = session.createQuery(sql);
    	else query = session.createSQLQuery(sql);
    	
    	if(params!=null){
    		for(int i=0;i<params.length;i++){
    			query.setParameter(""+(i+1), params[i]);
    		}
    	}
    	
   	    List<Object[]> list = query.list();
   	    System.out.println("List Size: "+list.size());
   	    StringBuffer sbuf = new StringBuffer();
   	    for(Object[] data:list){
   	    	for(int i=0;i<data.length;i++){
   	    		sbuf.append(",,");
   	    		sbuf.append(data[i]);
   	    	}
   	    }
    	trans.commit();
		sbuf.delete(0, 2);
		sbuf.insert(0, "####");
		sbuf.insert(0, headings);
		//System.out.println(sbuf);
		return sbuf.toString();
    }
    
 
	public static String getAutoCompleteLOVNative(String sql, String[] params){
		
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		Transaction trans = session.beginTransaction();
		Query query =  session.createSQLQuery(sql);
		if(params!=null){
			for(int i=0;i<params.length;i+=2)query.setParameter(params[i], params[i+1]);
		}
		@SuppressWarnings("unchecked")
		ArrayList<Object[]> holder= (ArrayList<Object[]>) query.list();
		
		StringBuffer sb = new StringBuffer();
		for(int i=0;i<holder.size();i++){
			if(i>0)sb.append(",");
			sb.append("{\"label\": \"data\", \"values\": \"");
			Object[] obary = holder.get(i);
			for(int j=0;j<obary.length;j++){
				if(j>0)sb.append("###");
				sb.append(obary[j]);
			}
			sb.append("\"}");
		}
		trans.commit();
		return sb.toString();
	}
	
	@SuppressWarnings("unchecked")
	public static String insertTable(String tableName, Map<String,String> params){

		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		Transaction trans = session.beginTransaction();
		Query queryTbl =  session.createSQLQuery("SELECT LOWER(UT.COLUMN_NAME),UT.DATA_TYPE FROM USER_TAB_COLUMNS UT WHERE TABLE_NAME = '"+tableName+"'");
		List<Object[]> listTbl = queryTbl.list();
		StringBuffer sqlCols = new StringBuffer();
		StringBuffer sqlVals = new StringBuffer();
		for(int i=0;i<listTbl.size();i++){
			Object[] colInfo = listTbl.get(i);
			if(params.containsKey( (String)colInfo[0]) ){
				sqlCols.append(","+colInfo[0]);	
				sqlVals.append(",:"+colInfo[0]);	
			}
		}
		sqlCols.deleteCharAt(0);sqlVals.deleteCharAt(0);
		String insSQL = "insert into " + tableName + "(" + sqlCols + ") values (" + sqlVals + ")";
		Query queryIns =  session.createSQLQuery(insSQL);
		System.out.println("queryIns : "+queryIns);
		for(String key : params.keySet()){
			if(insSQL.indexOf(":"+key)>0){
				String value = params.get(key);
				System.out.println(key+":"+value);
				if(checkDateTime(value)>0)queryIns.setParameter(key, getTimestamp(value));
				else queryIns.setParameter(key, value);
			}
		}
		int recs = queryIns.executeUpdate();
		trans.commit();
		return "Records Inserted: " + recs;
	}
	    
	@SuppressWarnings("unchecked")
	public static String updateTable(String tableName, Map<String,String> params){

		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		Transaction trans = session.beginTransaction();
		
		String sqlTbl =
		"SELECT LOWER(A.COLUMN_NAME), A.DATA_TYPE, NVL(X.CONSTRAINT_TYPE,'N') "+
		"FROM USER_TAB_COLUMNS A,(SELECT B.COLUMN_NAME,B.TABLE_NAME,B.CONSTRAINT_NAME,C.CONSTRAINT_TYPE "+
		"FROM USER_CONS_COLUMNS B,USER_CONSTRAINTS C "+
		"WHERE B.CONSTRAINT_NAME = C.CONSTRAINT_NAME "+
		"AND C.TABLE_NAME = B.TABLE_NAME "+
		") X "+
		"WHERE A.TABLE_NAME =  X.TABLE_NAME (+)AND A.COLUMN_NAME = X.COLUMN_NAME(+) "+
		"AND A.TABLE_NAME = '"+tableName+"'";
		
		Query queryTbl =  session.createSQLQuery(sqlTbl);
		List<Object[]> listTbl = queryTbl.list();
		
		StringBuffer sqlUpd = new StringBuffer();
		
		StringBuffer pks = new StringBuffer();
		
		HashSet<String> fields = new HashSet<String>();
		
		for(int i=0;i<listTbl.size();i++){
			Object[] colInfo = listTbl.get(i);
			if(params.containsKey( (String)colInfo[0])){
				fields.add((String)colInfo[0]);
				if(!colInfo[2].equals("P"))sqlUpd.append(","+colInfo[0]+"=:"+colInfo[0]);
				else pks.append("and " + colInfo[0]+"=:"+colInfo[0]);
			}
		}
		sqlUpd.deleteCharAt(0);
		
		String sqlUpdate = "update " + tableName + " set " + sqlUpd + " where 1=1 " + pks;
		
		System.out.println(sqlUpdate);
		
		Query queryUpdate =  session.createSQLQuery(sqlUpdate);
		
		//***
		/*String insSQL = "insert into " + tableName + "(" + sqlCols + ") values (" + sqlVals + ")";
		Query queryIns =  session.createSQLQuery(insSQL);
		System.out.println("queryIns : "+queryIns);
		for(String key : params.keySet()){
			if(insSQL.indexOf(":"+key)>0){
				String value = params.get(key);
				System.out.println(key+":"+value);
				if(checkDateTime(value)>0)queryIns.setParameter(key, getTimestamp(value));
				else queryIns.setParameter(key, value);
			}
		}*/

		//****
		for(String key : fields){
			if(sqlUpdate.indexOf(":"+key)>0){
				String value = params.get(key);
				System.out.println(key+":"+value);
				if(checkDateTime(value)>0)queryUpdate.setParameter(key, getTimestamp(value));
				else queryUpdate.setParameter(key, value);
			}
		}
		
		int recs = queryUpdate.executeUpdate();
		trans.commit();
		return "Records Updated: " + recs;
	}
    
	//Added By Nivedita (starts)
	public static ArrayList getPojoListNew(String sql){
		System.out.println(sql);
	  	Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		  	Transaction trans = session.beginTransaction();
		  	ArrayList list  = new ArrayList();
		try{
    	 // Query query=session.createQuery(sql);
    	  Query query=session.createSQLQuery(sql);
    	  list = (ArrayList) query.list();
    	  trans.commit();
		}catch(Exception e){
			e.printStackTrace();
			trans.rollback();
		}
		  return list;
  }
  //Added By Nivedita (ends)

}