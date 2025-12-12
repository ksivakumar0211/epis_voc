package model.util.schedular;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

import java.util.Map;
import org.hibernate.JDBCException;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.StaleObjectStateException;
import org.hibernate.Transaction;
import org.hibernate.transform.Transformers;

public class CommonModelUtil 
{
  public static boolean SERVER_STATUS;
  
  private Session session = null;

  public static Hashtable props = null;

  private static List errList = null;
  private static ScheduleEngine scheduleEngine= null;
  
  private static List sqlList;
  
  public static String SQLString = null;

  public CommonModelUtil()
  {
    if(props==null)
    {
      sqlList = new ArrayList();
      props = new Hashtable();
      List list = this.getSQLList("SELECT PKEY,PVAL FROM GN_M_SYSTEMPARAMS");
      for(int i=0;i<list.size();i++)
      {
        Object[] ob = (Object[])list.get(i);
        props.put(ob[0],ob[1]);
      }
      SERVER_STATUS=false; 
      //EPISLogger.setLogger((String)props.get("com.logPath"),(String)props.get("com.logMaxFileSize"),(String)props.get("com.logMaxBackupIndex"));
      errList = this.getSQLList("SELECT SUBSTR(M.KEY,16) FROM GN_M_MESSAGES M WHERE M.KEY LIKE 'sql.error.code.%'");
    }
    

  }


  
  
  public Object repalceBeanData(Object ob, String stxt, String rtxt)
  {
    try
    {
      Object obn = ob.getClass().newInstance();
      Method[] methods = ob.getClass().getMethods();
      for(int i=0;i<methods.length;i++)
      {
        if(methods[i].getName().startsWith("set"))
        {
          String mthdTxt = methods[i].getName().substring(3);
          Method mthd = ob.getClass().getMethod("get"+mthdTxt,( Class<?>[])null);
          Object obj = mthd.invoke(ob,(Object[])null);
          if(obj!=null && obj instanceof String)obj = obj.toString().replaceAll(stxt,rtxt);
          Object[] param = {obj};
          methods[i].invoke(obn,param);
        }
      }
      return obn;
    }
    catch (Exception e)
    {
      e.printStackTrace();
      return null;
    }
  }

  /** Sending Mail *********************************************************/
  
/*  public void sendMail(String to, String from, String subject, String body, String contentType, String attachedFileAddress, String sql)
  {
    
    //RunSendMail mail = new RunSendMail((String)props.get("com.smtpServerIP"),to,from,subject,body,contentType,attachedFileAddress,sql);
   // new Thread(mail).start();
  }
*/  
/*  public void sendMail(String uid,String modid,String mailid,Object ob, String attachedFileAddress, String sql)
  {
    Hashtable h = getMailSubBody(uid,modid,mailid,ob);
    String from = (String)props.get("com.fromEmailID");
    String to = (String)h.get("email");
    if(to==null)return;
    String subject = (String)h.get("subject");
    String body = (String)h.get("body");
    String contentType = "text/plain";
    if(body.toUpperCase().indexOf("<BR>")>=0)contentType="text/html";
   // RunSendMail mail = new RunSendMail((String)props.get("com.smtpServerIP"),to,from,subject,body,contentType,attachedFileAddress,sql);
    new Thread(mail).start();
  }
*/  
  public Hashtable getMailSubBody(String uid,String modid,String mailid,Object ob)
  {
    Hashtable data = null;
    
    if(ob==null)ob = new Hashtable();
    
    if(ob instanceof Hashtable)data = (Hashtable)ob;
    else data = getBeanHash(ob);

    String sql = 
    "SELECT U.USER_ID,U.USER_NM,U.EMAIL_ID,DECODE(U.LANG,'English',M.ENGLISH_SUB,'Malay',M.ENGLISH_SUB) SUB,DECODE(U.LANG,'English',M.ENGLISH,'Malay',M.MALAY) BODY FROM GN_M_MAILBODY M,SA_M_USER U "+
    "WHERE U.ID='"+uid+"' AND M.MODULE_ID='"+modid+"' AND M.MAIL_ID='"+mailid+"'";
    
    List list = getSQLList(sql);
    if(list.size()==0)return null;
    
    Object[] oba = (Object[])list.get(0);
    
    data.put("User_id",(String)oba[0]);
    data.put("User_nm",(String)oba[1]);
    String mail = (String)oba[2];
    String subj = (String)oba[3];    
    String body = (String)oba[4];
    
    
    Enumeration keys = data.keys();
    while(keys.hasMoreElements())
    {
      String key = (String)keys.nextElement();
      Object val = data.get(key);
      if(val!=null)
      {
        subj = subj.replaceAll("\\{"+key.toLowerCase()+"\\}",val.toString());  
        body = body.replaceAll("\\{"+key.toLowerCase()+"\\}",val.toString());  
      }
    }
    
    Hashtable hrtn = new Hashtable();
    if(mail!=null)hrtn.put("email",mail);
    hrtn.put("subject",subj);
    hrtn.put("body",body);
    
    return hrtn;
    
  }


  /** Handling File Data *****************************************/
  
  public boolean writeFileData(byte[] data, String fpath, String fname)
  {
     fname = fname.replaceAll("/","-");
     try
     {
       if(!(data==null))
        {
           String path = (String)props.get("com.uploadPath")+fpath;
           File filedir = new File(path);
           filedir.mkdirs();
           FileOutputStream fos = new FileOutputStream(path+"/"+fname);
           fos.write(data);
           fos.close();
           return true;
        }
        return false;
     }
     catch (Exception e)
     {
        e.printStackTrace();
        return false;       
     }
  }

  public byte[] readFileData(String fpath, String fname)
  {
    fname = fname.replaceAll("/","-");

    String path = (String)props.get("com.uploadPath")+fpath;
    File file = new File(path+"/"+fname);
    if(!file.exists())return null;
    try
    {
      FileInputStream is = new FileInputStream(file);
      byte[] bytes = new byte[(int)file.length()];
      is.read(bytes);is.close();
      return bytes;
    }
    catch (Exception e)
    {
      e.printStackTrace();
      return null;
    }
  }

  public boolean delFileData(String fpath, String fname)
  {
     fname = fname.replaceAll("/","-");
     try
     {
           String path = (String)props.get("com.uploadPath")+fpath;
           File file = new File(path+"/"+fname);
           return file.delete();
     }
     catch (Exception e)
     {
        e.printStackTrace();
        return false;       
     }
  }


  /** Reading Bean In A Hashtable **********************************************/
  
  public Hashtable getBeanHash(Object ob)
  {
    Hashtable h = new Hashtable();
    Method[] methods = ob.getClass().getMethods();
    for(int i=0;i<methods.length;i++)
    {
      if(methods[i].getName().startsWith("set"))
      {
        String mthdTxt = methods[i].getName().substring(3);
        try
        {
          Method mthd = ob.getClass().getMethod("get"+mthdTxt,( Class<?>[])null);
          Object obj = mthd.invoke(ob,(Object[])null);
          if(obj!=null)h.put(mthdTxt.toLowerCase(),obj);
        }
        catch (Exception e)
        {
          
        }
      }
      
    }
    return h;
  }


  /** Reading Bean In A String **********************************************/
  
  public String getBeanData(Object ob)
  {
    String rtn = "\n---------------------------------------";
    Method[] methods = ob.getClass().getMethods();
    for(int i=0;i<methods.length;i++)
    {
      if(methods[i].getName().startsWith("set"))
      {
        String mthdTxt = methods[i].getName().substring(3);
        try
        {
          Method mthd = ob.getClass().getMethod("get"+mthdTxt,(Class<?>[])null);
          Object obj = mthd.invoke(ob,(Object[])null);
          rtn += "\n"+mthdTxt+":"+obj;
        }
        catch (Exception e)
        {
          
        }
      }
      
    }
    rtn += "\n---------------------------------------";
    return rtn;
  }
  
  
  /** SQL Utilities  ******************************************************/
  
  public List getList(String obSQL)
  {
    session = HibernateUtil.getSessionFactory().openSession();
    List result = session.createQuery(obSQL).list();
    session.flush();session.close();
    return result;
  }

  public List getSQLList(String sql)
  {
    addSQLList(sql,10);
    //EPISLogger.info(sql);
    session = HibernateUtil.getSession();
    List result = session.createSQLQuery(sql).list();
    session.close();
    return result;
  }

  public void addSQLList(String sql)
  {
    addSQLList(sql,10);
  }
  
  private void addSQLList(String sql,int count)
  {
    SQLString = sql;
    System.out.println(sql);
    if(sqlList.size()>=count)sqlList.remove(0);
    for(int i=0;i<sqlList.size();i++)if(sqlList.get(i).toString().equals(sql))return;
    sqlList.add(sql);
  }

  public List getSQLList(String sql, Class cls)
  {
    
    addSQLList(sql,10);
    //EPISLogger.info(sql);
    session = HibernateUtil.getSessionFactory().openSession();
    List result = session.createSQLQuery(sql).addEntity(cls).list();
    session.close();
    return result;
  }
  
  public List getSQLList(String sql, String cols)
  {
    addSQLList(sql,10);
    //EPISLogger.info(sql);
    session = HibernateUtil.getSessionFactory().openSession();
    cols = cols.replaceAll(" ","");
    List result = session.createSQLQuery(sql).list();
    session.flush();
    session.close();
    List rtn = new ArrayList();
    String[] colsa = cols.split("[,]");
    for(int i=0;i<result.size();i++)
    {
      Hashtable h = new Hashtable();
      for(int j=0;j<colsa.length;j++)
      {
        Object data = result.get(i);
        if(result.get(i) instanceof Object[])data = ((Object[])result.get(i))[j];
        if(data==null)data="";
        h.put(colsa[j],data);
      }
      rtn.add(h);
    }
    return rtn;
  }


  public List getNativeSQLList(String sql, String cols, Object ob)
  {
    return getNativeSQLList(sql,cols,ob.getClass());
  }
  
  public List getNativeSQLList(String sql, String cols, Class cls)
  {
    addSQLList(sql,10);
    //EPISLogger.info(sql);
    session = HibernateUtil.getSessionFactory().openSession();
    List result = session.createSQLQuery(sql).list();
    result = getNativeSQLList(result,cols,cls);
    session.close();
    return result;
  }

  public List getNativeSQLList(String sql, String cols, boolean compPK, Class cls)
  {
    addSQLList(sql,10);
    //EPISLogger.info(sql);
    String id = cols.split("[,]")[0] ;
    if(compPK)id=null;
    session = HibernateUtil.getSessionFactory().openSession();
    List result = session.createSQLQuery(sql).list();
    result = getNativeSQLList(result,cols,cls);
    result = getSessionLoadList(session,result,id);
    session.close();
    return result;
  }
  
  public List getNativeSQLList(String sql, String cols, String compPK, String ordrCL, Class cls)
  {
    session = HibernateUtil.getSessionFactory().openSession();
    List result1 = session.createSQLQuery(sql).list();
    Object[] oba = (Object[])result1.get(0);
    result1 = getNativeSQLList(result1,cols,cls);
    String[] compPKA = compPK.split("[,]");
    String[] ordrCLA = ordrCL.split("[,]");
    
    String where = " where";String order = " order by ";
    for(int i=0;i<compPKA.length;i++)
    {
      where=where+" "+compPKA[i]+"='"+oba[i]+"'";
      if(i<compPKA.length-1)where=where+" and";
    }
    for(int i=0;i<ordrCLA.length;i++)
    {
      order=order+ordrCLA[i];
      if(i<ordrCLA.length-1)order=order+",";
    }
    String sql2 = "from "+ cls.getName() +where+order;
    List result2 = session.createQuery(sql2).list();

    Method[] methods = result2.get(0).getClass().getMethods();
    Hashtable hs = new Hashtable();
    Hashtable hg = new Hashtable();
    for(int i=0;i<methods.length;i++)
    {
      String mthdTxt = methods[i].getName().substring(3);
      if(methods[i].getName().startsWith("set"))
      {
        hs.put(mthdTxt,methods[i]);
      }
      if(methods[i].getName().startsWith("get"))
      {
        hg.put(mthdTxt,methods[i]);
      }
    }    
    
    for(int i=0;i<result1.size();i++)
    {
      Enumeration venum = hs.keys();
      Object ob1 = result1.get(i);
      Object ob2 = result2.get(i);
      while(venum.hasMoreElements())
      {
        Object key = venum.nextElement();
        Method mget = (Method)hg.get(key);
        try
        {
          Object sqlOb = mget.invoke(ob1,(Object[])null);
          Object hibOb = mget.invoke(ob2,(Object[])null);
          if(sqlOb==null && hibOb!=null)
          {
            Object[] param = {hibOb};
            ((Method)hs.get(key)).invoke(ob1,param);
          }
        }
        catch(Exception e){}
      }
    } 
    return result1;
  }  

  private String getSQLAttrib(String s)
  {
    if(s==null)return null;
    return s.replaceAll(" ","").toLowerCase();
  }

  private String getSQLAttrib(String s,boolean lcase)
  {
    if(s==null)return null;
    StringBuffer buf = new StringBuffer(s.replaceAll(" ",""));
    for(int i=0;i<buf.length();i++)
    {
      if(i==0 || buf.charAt(i-1)==',' )
      {
        if(lcase==true)buf.replace(i,i+1,buf.substring(i,i+1).toLowerCase());
        if(lcase==false)buf.replace(i,i+1,buf.substring(i,i+1).toUpperCase());
      }
    }  
    return buf.toString();
  }

  public List getDetailFromSQL(String sql, String[] param, String tblPK, String pkList, String orderList, Class cls)
  {
     this.addSQLList(sql);
     //EPISLogger.info(sql);
     List ul = this.getMapListFromSQL(sql,param);
     if(ul.size()==0)return ul;
     ul = getBeanFromHibMap(ul,cls);
     return completeClassList(ul,tblPK,pkList,orderList,cls);
  }
  
  public List getMapListFromSQL(String sql, String[] param)
  {
     Session session = HibernateUtil.getSessionFactory().openSession();
     SQLQuery q = session.createSQLQuery(sql);
     if(param!=null)
     {
       for(int i=0;i<param.length;i++)
       {
         q.setString(i,param[i]);
       }
     }
     List ul = q.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP).list();
     session.close();
     return ul;
  }

  public List getBeanFromHibMap(List list, Class cls)
  {
    List nlist = new ArrayList();
    Method[] methods = cls.getMethods();
    Hashtable h = new Hashtable();
    for(int i=0;i<methods.length;i++)
    {
      if(methods[i].getName().startsWith("set"))
      {
        h.put(methods[i].getName().substring(3).toUpperCase(),methods[i]);
      }
    }
    for(int i=0;i<list.size();i++)
    {
      try
      {
        Object on = cls.newInstance();
        Map map = (Map)list.get(i);
        Iterator itr = map.keySet().iterator();
        while(itr.hasNext())
        {
          Object key = itr.next();
          Object data = map.get(key);
          if(data!=null && (data instanceof BigDecimal || data instanceof Character))data=data.toString();
          ((Method)h.get(key)).invoke(on,new Object[]{data});
        }
        nlist.add(on);
      }
      catch (Exception e)
      {
        e.printStackTrace();
      }
    }
    return nlist;
  }

  public List completeClassList(List result, String tblPK, String compPK, String ordrCL, Class cls)
  {
    tblPK = getSQLAttrib(tblPK);compPK = getSQLAttrib(compPK);ordrCL =getSQLAttrib(ordrCL);
    
    String[] tblPKA = tblPK.split("[,]");
    
    if(ordrCL==null)ordrCL=compPK;
    Session session = HibernateUtil.getSessionFactory().openSession();
    Hashtable obh = getBeanHash(result.get(0));
    
    String where = " where";String order = " order by ";
    
    if(compPK==null)where="";
    else
    {
      String[] compPKA = compPK.split("[,]");
      for(int i=0;i<compPKA.length;i++)
      {
        where=where+" "+compPKA[i]+"='"+obh.get(compPKA[i])+"'";
        if(i<compPKA.length-1)where=where+" and";
      }
    }
    if(ordrCL==null)order="";
    else
    {
      String[] ordrCLA = ordrCL.split("[,]");
      for(int i=0;i<ordrCLA.length;i++)
      {
        order=order+ordrCLA[i];
        if(i<ordrCLA.length-1)order=order+",";
      }
    }

    String sql2 = "from "+ cls.getName() +where+order;
    System.out.println(sql2);
    List result2 = session.createQuery(sql2).list();

    Method[] methods = result2.get(0).getClass().getMethods();
    Hashtable hs = new Hashtable();
    Hashtable hg = new Hashtable();
    for(int i=0;i<methods.length;i++)
    {
      String mthdTxt = methods[i].getName().substring(3);
      if(methods[i].getName().startsWith("set") && methods[i].getParameterTypes().length==1)
      {
        hs.put(mthdTxt.toLowerCase(),methods[i]);
      }
      if(methods[i].getName().startsWith("get") && methods[i].getParameterTypes().length==0)
      {
        hg.put(mthdTxt.toLowerCase(),methods[i]);
      }
    }    
    
    int r2cnt = 0;
    for(int i=0;i<result.size();i++)
    {
      Object ob1 = result.get(i);
      if(result2.size()==r2cnt)break;
      Object ob2 = result2.get(r2cnt++);
      boolean match = true;
      for(int j=0;j<tblPKA.length;j++)
      {
        Method m = (Method)hg.get(tblPKA[j]);
        try
        {
          Object ob1r = (Object)m.invoke(ob1,(Object[])null);
          Object ob2r = (Object)m.invoke(ob2,(Object[])null);
          if(!ob1r.equals(ob2r)){match=false;break;}
        }
        catch (Exception e){}
      }
      if(!match){i--;continue;}

      Enumeration venum = hs.keys();
      
      while(venum.hasMoreElements())
      {
        Object key = venum.nextElement();
        Method mget = (Method)hg.get(key);
        try
        {
          Object sqlOb = mget.invoke(ob1,(Object[])null);
          Object hibOb = mget.invoke(ob2,(Object[])null);
          if(sqlOb==null && hibOb!=null)
          {
            Object[] param = {hibOb};
            ((Method)hs.get(key)).invoke(ob1,param);
          }
        }
        catch(Exception e)
        {
          e.printStackTrace();
        }
      }
    } 
    return result;
  }  


  
  private List getSessionLoadList(Session session, List olist,String id)
  {
    List nlist = new ArrayList();
    for(int i=0;i<olist.size();i++)
    {
      nlist.add(getSessionLoadObject(session,olist.get(i),id));
    }
    return nlist;
  }
  
  
  
  private Object copyObject(Object ob)
  {
    try
    {
      Object on = ob.getClass().newInstance();

      Method[] methods = ob.getClass().getMethods();
      for(int i=0;i<methods.length;i++)
      {
        if(methods[i].getName().startsWith("set"))
        {
          String mthdTxt = methods[i].getName().substring(3);
          try
          {
            Method mthd = ob.getClass().getMethod("get"+mthdTxt,(Class<?>[])null);
            Object obg = mthd.invoke(ob,(Object[])null);
            if(obg!=null)
            {
              Object[] param = {obg};
              methods[i].invoke(on,param);
            }
          }
          catch (Exception e)
          {
            
          }
        }
      }
      return on;
      
    }
    catch (Exception e)
    {
      return ob;      
    }
  }
  
  private Object getSessionLoadObject(Session session,Object ob, String id)
  {
    try
    {
        Object on = null;
        if(id==null)on = session.get(ob.getClass(),(Serializable)this.copyObject(ob));
        else
        {
          Method[] methods = ob.getClass().getMethods();
          for(int i=0;i<methods.length;i++)
          {
            if(methods[i].getName().toLowerCase().equals("get"+id.toLowerCase()))
            {
              Object obg = methods[i].invoke(ob, (Object[])null);
              on = session.get(ob.getClass(),(Serializable)obg);
            }
          }
          
        }
        
        Method[] methods = ob.getClass().getMethods();
        for(int i=0;i<methods.length;i++)
        {
          if(methods[i].getName().startsWith("set"))
          {
            String mthdTxt = methods[i].getName().substring(3);
            try
            {
              Method mthd = ob.getClass().getMethod("get"+mthdTxt,(Class<?>[] )null);
              Object ong = mthd.invoke(on,(Object[])null);
              Object obg = mthd.invoke(ob,(Object[])null);
              if(obg!=null)
              {
                Object[] param = {obg};
                methods[i].invoke(on,param);
              }
            }
            catch (Exception e)
            {
              
            }
          }
        }
        return on;
    }
    catch (Exception e)
    {
      e.printStackTrace();
      return null;      
    }
  }
  
  public List getNativeSQLList(List list, String cols, Class cls)
  {
    cols = cols.replaceAll(" ","");
    List rtn = new ArrayList();
    String[] colsa = cols.split("[,]");
    Method[] mt = cls.getMethods();
    for(int i=0;i<list.size();i++)
    {
      try
      {
        Object ob = cls.newInstance();
        for(int j=0;j<colsa.length;j++)
        {
          Object data = list.get(i);
          if(list.get(i) instanceof Object[])data = ((Object[])list.get(i))[j];

          for(int k=0;k<mt.length;k++)
          {
            if(mt[k].getName().equalsIgnoreCase("set"+colsa[j]))
            {
              if(data!=null && (data instanceof BigDecimal || data instanceof Character))data=data.toString();
              try
              {
                mt[k].invoke(ob,new Object[]{data});
              }
              catch (Exception ee)
              {
                
              }
            }
          }
          if(data==null)data="";
        }
        rtn.add(ob);
      }
      catch(Exception e)
      {
        e.printStackTrace();
      }
    }
    return rtn;
  }

  public int getPK(String prefix,String table,String column)
  {
    session = HibernateUtil.getSessionFactory().openSession();
    Transaction tx = session.beginTransaction();
    session.beginTransaction();
    int pk =  getPK(session,prefix,table,column);
    tx.commit();
    session.close();
    return pk;
  }
  public int getPK(Session sess,String prefix,String table,String column)
  {
    String sql = "SELECT (NVL(MAX(TO_NUMBER(SUBSTR("+column+","+(prefix.length()+1)+"))),0)+1) FROM "+table+" WHERE "+column+" LIKE '"+prefix+"%' ";
    List result = sess.createSQLQuery(sql).list();
    System.out.println("PK:"+prefix+result.get(0).toString());
    return Integer.parseInt(result.get(0).toString());
  }


  public String[] getChildDep(String tableName, String pkList, String vList)
  {
    return getChildDep(tableName, pkList, vList, null);
  }

  public String[] getChildDep(String tableName, String pkList, String vList, String ignoreList)
  {
    vList = vList.replaceAll("'","''");
    String rtns = "";
    tableName = tableName.toUpperCase();
    pkList = pkList.toUpperCase();
    
    String[] pklistA = pkList.split("[,]");
    String[] vlistA = vList.split("[,]");
    
    Hashtable htbl = new Hashtable();
    for(int i=0;i<pklistA.length;i++)htbl.put(pklistA[i],vlistA[i]);
    
    
    session = HibernateUtil.getSessionFactory().openSession();
    
    String sql = 
    "SELECT DISTINCT FK.TABLE_NAME,FK.CONSTRAINT_NAME,T.COLUMN_NAME"+
    " FROM ALL_CONSTRAINTS FK, ALL_CONSTRAINTS PK, USER_TAB_COLUMNS T"+
    " WHERE FK.CONSTRAINT_TYPE = 'R' AND"+
    " FK.R_CONSTRAINT_NAME = PK.CONSTRAINT_NAME"+
    " AND FK.TABLE_NAME = T.TABLE_NAME(+)"+
    " AND FK.OWNER='EPIS'"+
    " AND T.COLUMN_NAME(+)='LOGICAL_DEL_FLAG'"+
    " AND PK.TABLE_NAME = '"+tableName+"'";
    
    List childTblList  = session.createSQLQuery(sql).list();
    
    for(int i=0;i<childTblList.size();i++)
    {
      Object[] ctbl = (Object[])childTblList.get(i);
      sql = 
      "SELECT Z.COLUMN_NAME A,U.COLUMN_NAME B"+
      " FROM USER_CONS_COLUMNS U,USER_CONS_COLUMNS Z"+
      " WHERE"+
      " Z.TABLE_NAME= '"+tableName+"'"+
      " AND U.TABLE_NAME= '"+ctbl[0]+"'"+
      " AND U.CONSTRAINT_NAME='"+ctbl[1]+"'"+
      " AND U.POSITION=Z.POSITION"+
      " AND Z.CONSTRAINT_NAME LIKE '%PK'";
      List childTblColList  = session.createSQLQuery(sql).list();
      String sqlWhere = " WHERE ";
      for(int j=0;j<childTblColList.size();j++)
      {
        Object[] ctblcol = (Object[])childTblColList.get(j);
        sqlWhere += ctblcol[1]+"='"+ htbl.get(ctblcol[0]) +"' ";
        if(j<(pklistA.length-1))sqlWhere += "AND ";
      }
      String sqlLDel = "";
      if(ctbl[2]!=null && ((String)ctbl[2]).length()>0)sqlLDel = " AND LOGICAL_DEL_FLAG='N' ";
      int cnt = session.createSQLQuery("SELECT * FROM " + ctbl[0] + sqlWhere + sqlLDel).list().size();
      if(cnt>0)
      {
        if(rtns.length()>0)rtns=rtns+",";
        rtns = rtns + ctbl[0] + "," + cnt;
      }
 
    }

    for(int i=0;i<vlistA.length;i++)
    {
      int sz = session.createSQLQuery("SELECT * FROM GN_M_SYSTEMPARAMS P WHERE P.PVAL = '"+vlistA[i]+"'").list().size();
      if(sz>0)
      {
        if(rtns.length()>0)rtns = ",GN_M_SYSTEMPARAMS,"+sz;
        else rtns = "GN_M_SYSTEMPARAMS,"+sz;
        break;
      }
    }
    
    session.close();
    
    if(rtns.length()>0)
    {
      if(ignoreList==null)
      {
        System.out.println(rtns);
        return new String[]{"sql.error.code.2292",rtns};
      }
      String[] ignoreListA = ignoreList.split("[,]");
      String rtna[] = rtns.split("[,]");
      String rtnn = "";
      for(int i=0;i<rtna.length;i+=2)
      {
         boolean b = true;
         for(int ii=0;ii<ignoreListA.length;ii++)
         {
           if(ignoreListA[ii].equals(rtna[i]))b=false;
         }
         if(b)rtnn=rtnn+rtna[i]+","+rtna[i+1]+",";
      }
      if(rtnn.length()==0)return null;
      rtnn = rtnn.substring(0,rtnn.length()-1);
      System.out.println(rtnn);
      return new String[]{"sql.error.code.2292",rtnn};
    }
    else return null;

  }

  public String[] getChildDepOLD(String tablename, String pklist, String vlist)
  {
    session = HibernateUtil.getSessionFactory().openSession();

    ArrayList rtn = new ArrayList();
    
    // Get SQL List
    String sqlChildList = 
    "SELECT B.TABLE_NAME,T.COLUMN_NAME "+
    "FROM USER_CONSTRAINTS B,USER_CONSTRAINTS A, USER_TAB_COLUMNS T "+
    "WHERE A.CONSTRAINT_TYPE='P' "+
    "AND A.CONSTRAINT_NAME=B.R_CONSTRAINT_NAME "+
    "AND B.TABLE_NAME = T.TABLE_NAME(+) "+
    "AND T.COLUMN_NAME(+)='LOGICAL_DEL_FLAG' "+
    "AND A.TABLE_NAME = '"+tablename.toUpperCase()+"' "+
    "ORDER BY B.TABLE_NAME";

    List list  = session.createSQLQuery(sqlChildList).list();

    // Get Where Clause
    String sqlWhere = " WHERE ";
    String[] pklistA = pklist.split("[,]");
    String[] vlistA = vlist.split("[,]");
    for(int i=0;i<pklistA.length;i++)
    {
      sqlWhere = sqlWhere + pklistA[i].toUpperCase()+"='"+vlistA[i]+"'";
      if(i<(pklistA.length-1))sqlWhere = sqlWhere + " AND ";
    }
    
    // Get Child Record Counts
    String rtns = "";
    for(int i=0;i<list.size();i++)
    {
      Object[] ob = (Object[])list.get(i);
      String cname = (String)ob[0];
      String sqlLDel = "";
      if(ob[1]!=null && ((String)ob[1]).length()>0)sqlLDel = " AND LOGICAL_DEL_FLAG='N' ";
      String sql = "SELECT "+ pklistA[0].toUpperCase() +" FROM " + cname + sqlWhere + sqlLDel;
      int cnt = session.createSQLQuery(sql).list().size();
      if(cnt>0)
      {
        rtns = rtns + cname + "," + cnt;
        if(i<(list.size()-1))rtns=rtns+",";
      }
    }
    session.close();
    
    if(rtns.length()>0)return new String[]{"sql.error.code.2292",rtns};
    else return null;
  }


  
  public String[] getSQLErr(Exception e)
  {
    e.printStackTrace();
    //EPISLogger.error(e);
    if(e instanceof StaleObjectStateException)
      return new String[]{"sql.error.code.20501","com.msg.lostUpdate" };

    int ary[] = new int[errList.size()];
    for(int i=0;i<errList.size();i++)
    {
      ary[i] = Integer.parseInt(errList.get(i).toString());
    }
    try
    {
      if(e instanceof SQLException)
      {
        SQLException sqle = (SQLException)e;
        int code = sqle.getErrorCode();
        String emsg = sqle.getMessage();
        Arrays.sort(ary);
        int rtn = Arrays.binarySearch(ary,code);
        if(rtn<0)return new String[]{"sql.error.code.20000",emsg };
        else
        {
          if(code>20000)
          {
            int se = emsg.indexOf(":");
            int ee = emsg.indexOf("\n");
            emsg = emsg.substring(se,ee);
            return new String[]{"sql.error.code."+code,emsg};
          }
          else return new String[]{"sql.error.code."+code,""};
        }
      }
      if(e instanceof JDBCException)
      {
        JDBCException sqle = (JDBCException)e;
        int code = sqle.getErrorCode();
        String emsg = sqle.getMessage();
        Arrays.sort(ary);
        int rtn = Arrays.binarySearch(ary,code);
        if(rtn<0)return new String[]{"sql.error.code.20000",emsg };
        else
        {
          if(code>20000)
          {
            int se = emsg.indexOf(":");
            int ee = emsg.indexOf("\n");
            emsg = emsg.substring(se,ee);
            return new String[]{"sql.error.code."+code,emsg};
          }
          else return new String[]{"sql.error.code."+code,""};
        }
      }
      return new String[]{"sql.error.code.20000",""};
    }
    catch(Exception ee)
    {
      ee.printStackTrace();
      return new String[]{"sql.error.code.20000",""};
    }
  }


  public boolean checkM(Object ob)
  {
    if(ob!=null && ob.toString().length()>0)return true;
    else return false;
  }

  public String[] add(Object bean)
  {
    session = HibernateUtil.getSessionFactory().openSession();
    Transaction tx = null;
    try
    {
      tx = session.beginTransaction();
      session.save(bean);
      tx.commit();
      session.close();
      return null;
    }
    catch(Exception e)
    {
      try{tx.rollback();}catch(Exception ee){}
      return getSQLErr(e);
    }
 }  

  public String[] edit(Object bean)
  {
    session = HibernateUtil.getSessionFactory().openSession();
    Transaction tx = null;
    try
    {
      tx = session.beginTransaction();
      session.update(bean);
      tx.commit();
      session.close();
      return null;
    }
    catch(Exception e)
    {
      try{tx.rollback();}catch(Exception ee){}
      return getSQLErr(e);
    }
  }

  public String[] delete(Object bean)
  {
     session = HibernateUtil.getSessionFactory().openSession();
     Transaction tx = session.beginTransaction();
     session.beginTransaction();
     session.delete(bean);
     tx.commit();
     session.close();
     return null;
  }

  public String rightPad(String s, int length, char pad) 
  {
    StringBuffer buffer = new StringBuffer(s);
    while (buffer.length() < length) {
      buffer.insert(0, pad);
    }
    return buffer.toString();
  }

  public List getLastSQLList()
  {
    return sqlList;
  }

}