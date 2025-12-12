package model.util;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.sql.DataSource;

import org.apache.commons.io.FileUtils;
import org.apache.wink.client.Resource;
import org.apache.wink.client.RestClient;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;


public class ModelUtil {

	private static Connection conn = null;
	private static PreparedStatement pstmt = null;
	private static DateFormat formatter = new SimpleDateFormat("dd-MM-yy");
	//private static DateFormat formatterddMMrrrr = new SimpleDateFormat("ddMMrrrr");
	private static DateFormat formatterDateTime = new SimpleDateFormat(
			"dd-MM-yy HH:mm");
	private static DateFormat formatterDateTimeYYYY = new SimpleDateFormat(
	"dd-MM-yyyy HH:mm");
	private static DateFormat formatterDateYYYY = new SimpleDateFormat(
	"dd-MM-yyyy");
	/*    DRC Start */
	private static DateFormat formatterHHMMSSYYYY = new SimpleDateFormat(
	"dd-MM-yyyy HH:mm:ss");	
	/*    DRC Start */

	private static DataSource ds=null;
	static {
		
		System.out.println("111......");
		try{
		
			Context ic = null;
			try {
				ic = new InitialContext();
			} catch (NamingException e1) {
				e1.printStackTrace();
			}
			try {
				Object obj = ic.lookup("java:/OracleDSVOC");
				ds = (DataSource) obj;
			} catch (NamingException e1) {
				e1.printStackTrace();
			}
		
			System.out.println("222......");
		}
		catch(Exception e){
			e.printStackTrace();
		}
		
		//model.util.scheduler.SchedulerEngine.createJob( model.util.scheduler.HelloJob.class, 60);
		//model.util.scheduler.SchedulerEngine.createJob( model.finance.transaction.EDIGenJob.class, 30);
		
		
		
	}
	
	public static Connection getDSConnection(){

		
//		if(true)
//		  return getConnection();
		
		if(ds==null){
			
			Context ic = null;
			try {
				ic = new InitialContext();
				
				try {
					Object obj = ic.lookup("java:/OracleDSVOC");
					//DataSource ds = (DataSource) obj;
					ds = (DataSource) obj;
		
				} catch (NamingException e1) {
					e1.printStackTrace();
				}
				
				
			} catch (NamingException e2) {
				e2.printStackTrace();
			}
	
			
		}
		
		Connection dsConn = null;
		try {
			dsConn = ds.getConnection();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return dsConn;
		
		
	}
	
	private static Connection getConnection() {

		if(true)
		  return getDSConnection();
		// AB
		// boolean isClosedConnection=false;

		// if(conn !=null)
		// try {
		// isClosedConnection=conn.isClosed();
		// System.out.println("is connection Closed? "+conn.isClosed());
		// } catch (SQLException e2) {
		// e2.printStackTrace();
		// }

		Connection conn2 = null;// AB
		// if (conn == null || isClosedConnection) { // AB

		// AB - USING PURE JDBC-START
		// String driver = "oracle.jdbc.driver.OracleDriver";
		// try {
		// Class.forName(driver);
		// } catch (ClassNotFoundException e) {
		// e.printStackTrace();
		// }
		// String url = "jdbc:oracle:thin:@10.12.1.195:1521:orcl";
		// try {
		// conn = DriverManager.getConnection(url, "epis", "epis");
		// } catch (SQLException e) {
		// e.printStackTrace();
		// }
		// AB - USING PURE JDBC-END
		Context ic = null;
		try {
			ic = new InitialContext();
		} catch (NamingException e1) {
			e1.printStackTrace();
		}

		try {
			Object obj = ic.lookup("java:/OracleDSVOC");
			DataSource ds = (DataSource) obj;
			try {
				// conn = ds.getConnection();//AB
				conn2 = ds.getConnection();// AB
			} catch (SQLException e) {
				e.printStackTrace();
			}
		} catch (NamingException e1) {
			e1.printStackTrace();
		}
		// } //AB
		// return conn;//AB
		return conn2;// AB

	}

	/**
	 * @description: returns value from GN_M_SYSTEMPARAMS table for a given key.if not found then returns null
	 * @param pkKeyValue 
	 * @return 
	 */
	
	public static String getSystemParamValue(String pkKeyValue) {


		Connection conn = getConnection();
		PreparedStatement pstmt = null;
		String pkValue=null;

		String sql = " select x.PVAL   from GN_M_SYSTEMPARAMS x where x.PKEY = '"+pkKeyValue+"'";
		
		try {
			pstmt = conn.prepareStatement(sql);
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		
		try {
			Statement stmt1 = conn.createStatement();

			ResultSet rs1 = pstmt.executeQuery(sql);
			if(rs1!=null && rs1.next()){
				pkValue=rs1.getString(1);
				
			}

			rs1.close();
			stmt1.close();


		} catch (SQLException e) {
			e.printStackTrace();
		}
		try {
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return pkValue;

	}
	
	
	/**
	 * @param pkKeyValue : keys found in TC_GN_M_AUTOGEN_CODE_TAB table
	 * @return
	 */
	public static String getTablePK(String pkKeyValue) {

		Connection conn = getConnection();
		CallableStatement cs = null;

		try {
			cs = conn.prepareCall("{? = call TC_GN_M_ID_GENERATE_FUNC(?)}");
			cs.registerOutParameter(1, Types.LONGVARCHAR);
			cs.setString(2, pkKeyValue);
			cs.execute();
			String s = cs.getString(1);
			return s;
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
			try {
				cs.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}

			try {
				conn.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}
		}
		try {
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * When using any EJB-QL(Refer EJB 3 Document. Part D.R. CASE-2) that have
	 * fields in select clause then it returns an arrayList of object[]. Each
	 * element of ArrayList is an Object[] and each element of object[] contain
	 * the value of fields mentioned in the SELECT clause. This method is used
	 * to get a List of Object(of class given in third parameter) from the
	 * arrayList of object[]
	 * 
	 * @Example 
	 *   input of this method will be in the form ArratList {Object[]{"Ram","Male"},Object[]{"Sita","Female"},..}
	 *                                            String[]{"Name","Gender"} 
	 *   output from this method will be in the form ArratList {object1 of classname,object2 of classname}
	 * 
	 * @param inAL
	 * @param attributes
	 * @param className
	 * @return
	
	 */
	public static ArrayList getListOfObjectFromAListOfObjecArrayOfString(
			ArrayList inAL, String[] attributes, String className) {
		ArrayList al = new ArrayList();

		if (inAL == null || inAL.size() <= 0)
			return null;
		for (int x = 0; x < inAL.size(); x++)
			al.add(getObjectFromObjecArrayOfString((Object[]) inAL.get(x),
					attributes, className));
		return al;

	}

	/**
	 * When using any EJB-QL (Refer EJB 3 Document. Part D.R. CASE-2) that have
	 * fields in select clause then it returns an arrayList of object[]. Each
	 * element of ArrayList is an Object[] and each element of object[] contain
	 * the value of fields mentioned in the SELECT clause. This method is used
	 * to get an object from a particular object[](which is an element of
	 * ArrayList)
	 * 
	 * @Exmple: Object[] ob= new Object[]{"E00111","abcd",new Date()};
	 *         String[] attrib= new String[]{"emp_id","name","dob"};
	 *         EmployeeEBean eee =
	 *         (EmployeeEBean)ModelUtil.getObjectFromObjecArrayOfString( ob,
	 *         attrib, EmployeeEBean.class.getName()); 
	 * 
	 * @param obArr
	 *            is an Array of Object of type String
	 * @param attributes
	 *            is the attribute name of the Class that will hold the value of
	 *            the first parameter
	 * @param className
	 *            the name of the class where the value will be stored.
	 * 
	 */
	public static Object getObjectFromObjecArrayOfString(Object[] obArr,
			String[] attributes, String className) {
		Object ob = null;

		if (obArr == null || obArr.length <= 0)
			return null;
		if (attributes == null || attributes.length <= 0)
			return null;
		if (className == null || className.length() <= 0)
			return null;

		try {
			if (obArr.length != attributes.length)
				new Exception("ArrayLengthMissmatchException");
		} catch (Exception e2) {
			e2.printStackTrace();
		}

		Class cls = null;
		Method m = null;
		Object ret = null;

		try {

			cls = Class.forName(className);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		Object newObject = null;
		try {
			newObject = cls.newInstance();
		} catch (InstantiationException e1) {
			e1.printStackTrace();
		} catch (IllegalAccessException e1) {
			e1.printStackTrace();
		}
		Field allFieldlist[] = cls.getDeclaredFields();
		Field fieldlist[] = new Field[attributes.length];

		for (int k = 0; k < attributes.length; k++) {
			for (int h = 0; h < allFieldlist.length; h++) {
				if (attributes[k].equals(allFieldlist[h].getName())) {
					fieldlist[k] = allFieldlist[h];
				}
			}
		}

		String[] setterMethodNames = generateSetterMethodNames(fieldlist);

		if (setterMethodNames == null || setterMethodNames.length <= 0)
			return null;

		for (int i = 0; i < setterMethodNames.length; i++) {
			try {

				m = cls.getMethod(setterMethodNames[i],
						new Class[] { fieldlist[i].getType() });
			} catch (SecurityException e) {
				e.printStackTrace();
			} catch (NoSuchMethodException e) {
				e.printStackTrace();
			}

			try {
				// System.out.println(fieldlist[i].getType()+"/"+fieldlist[i].getType().getName().equals("java.util.Date"));

// OLD				
//				if (obArr[i] != null) {
//					ret = m.invoke(newObject,
//							new Object[] { fieldlist[i].getType().getName()
//									.equals("java.util.Date") ? obArr[i]
//									: obArr[i].toString() });
//				}
// OLD END				
// NEW	START			
				
				Date dt=null;
				if(fieldlist[i].getType().getName().equals("java.util.Date") && 
						       obArr[i] != null && obArr[i] instanceof String ){
					try {
						dt= DateFormat.getDateInstance().parse(obArr[i].toString());
					} catch (ParseException e) {
						e.printStackTrace();
						//new Exception("DateValueIsExpected for field "+fieldlist[i]);
					}
				}
				
				if (obArr[i] != null) {
					ret = m.invoke(newObject,
							new Object[] { fieldlist[i].getType().getName()
									.equals("java.util.Date") ? (obArr[i] instanceof java.util.Date ? obArr[i]:dt)
									: obArr[i].toString() });
				}
// NEW END
				
			} catch (IllegalArgumentException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (InvocationTargetException e) {
				e.printStackTrace();
			}
		}
		return newObject;
	}

	/**
	 * @deprecated This method is used to get an arrayList(al), which is used in
	 *             the ControllerUtil.setShowPageGridData(request, al) method .
	 *             This method is used to display that in JSP Grid.
	 * 
	 * 
	 * @param Object
	 *            [] of Class given in the second parameter
	 * @param className
	 * @return it will return a ArrayList of Hashtable which is required in the
	 *         Grid in the show page
	 * 
	 * 
	 */
	public static ArrayList<Hashtable<String, String>> prepareShowResult(
			Object[] objArr, String className) {

		ArrayList al = new ArrayList();
		for (int i = 0; i < objArr.length; i++) {
			al.add(objArr[i]);
		}
		return prepareShowResult(al, className);
	}

	/**
	 * @deprecated : use ControllerUtil.setShowPageGridData() instead.
	 * 
	 *             This method is used to get an arrayList(al)which is used in
	 *             the ControllerUtil.setShowPageGridData(request, al) method .
	 *             This method is used to display that in JSP Grid.
	 * 
	 * @param ArrayList
	 *            of Object of a Class given in the second parameter
	 * @param className
	 * @return it will return a ArrayList of Hashtable which is required in the
	 *         Grid in the show page
	 */
	public static ArrayList<Hashtable<String, String>> prepareShowResult(
			ArrayList<Object> al, String className) {

		// System.out.println(getMenu("U1",null,null));

		if (al == null || al.size() <= 0)
			return null;
		Object ob = al.get(0);
		Object obx;
		Class cls = null;
		Method m = null;
		Object ret = null;

		ArrayList<Hashtable<String, String>> htArrayList = new ArrayList<Hashtable<String, String>>();

		try {
			cls = Class.forName(className);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		for (int z = 0; z < al.size(); z++) {
			ob = al.get(z);
			obx = cls.cast(ob);
			Field fieldlist[] = cls.getDeclaredFields();
			String[] getterMethodNames = generateGatterMethodNames(fieldlist);

			if (getterMethodNames == null || getterMethodNames.length <= 0)
				return null;
			Hashtable<String, String> ht = new Hashtable<String, String>(1);
			for (int i = 0; i < getterMethodNames.length; i++) {
				try {
					m = cls.getMethod(getterMethodNames[i], new Class[] {});
					// System.out.println("method name="+m.getName()+"For "+z);
				} catch (SecurityException e) {
					e.printStackTrace();
				} catch (NoSuchMethodException e) {
					e.printStackTrace();
				}

				try {
					ret = m.invoke(obx, new Object[] {});
					String s1 = getterMethodNames[i].substring(3, 4)
							.toLowerCase();
					String s2 = getterMethodNames[i].substring(4);
					ht.put(s1 + s2,
							ret != null ? ret instanceof java.util.Date ? ret
									.toString()
									: ret instanceof String ? (String) ret : ""
									: "");
				} catch (IllegalArgumentException e) {
					e.printStackTrace();
				} catch (IllegalAccessException e) {
					e.printStackTrace();
				} catch (InvocationTargetException e) {
					e.printStackTrace();
				}
			}
			htArrayList.add(ht);
		}

		return htArrayList;

	}

	private static String[] generateGatterMethodNames(Field[] fieldlist) {

		if (fieldlist == null)
			return null;
		boolean found = false;
		for (int i = 0; i < fieldlist.length; i++) {
			Field fld = fieldlist[i];
			String origFldName = fld.getName();
			if (origFldName.equals("serialVersionUID")) {
				found = true;
				break;
			}
		}
		String[] tmpRetFldNames = new String[fieldlist.length];

		for (int i = 0; i < fieldlist.length; i++) {
			Field fld = fieldlist[i];
			String origFldName = fld.getName();
			if (!origFldName.equals("serialVersionUID")) {
				String newFldName = "get"
						+ origFldName.substring(0, 1).toUpperCase()
						+ origFldName.substring(1, origFldName.length());
				tmpRetFldNames[i] = newFldName;
			} else {
				tmpRetFldNames[i] = "NA";
			}
		}

		if (!found)
			return tmpRetFldNames;
		else {
			String[] newRetFldNames = new String[(tmpRetFldNames.length - 1)];
			int z = 0;
			for (int i = 0; i < tmpRetFldNames.length; i++) {
				if (!tmpRetFldNames[i].equals("NA"))
					newRetFldNames[z++] = tmpRetFldNames[i];
			}
			return newRetFldNames;
		}

	}

	private static String[] generateSetterMethodNames(Field[] fieldlist) {

		if (fieldlist == null)
			return null;
		boolean found = false;
		for (int i = 0; i < fieldlist.length; i++) {
			Field fld = fieldlist[i];
			String origFldName = fld.getName();
			if (origFldName.equals("serialVersionUID")) {
				found = true;
				break;
			}
		}
		String[] tmpRetFldNames = new String[fieldlist.length];

		for (int i = 0; i < fieldlist.length; i++) {
			Field fld = fieldlist[i];
			String origFldName = fld.getName();
			if (!origFldName.equals("serialVersionUID")) {
				String newFldName = "set"
						+ origFldName.substring(0, 1).toUpperCase()
						+ origFldName.substring(1, origFldName.length());
				tmpRetFldNames[i] = newFldName;
			} else {
				tmpRetFldNames[i] = "NA";
			}
		}

		if (!found)
			return tmpRetFldNames;
		else {
			String[] newRetFldNames = new String[(tmpRetFldNames.length - 1)];
			int z = 0;
			for (int i = 0; i < tmpRetFldNames.length; i++) {
				if (!tmpRetFldNames[i].equals("NA"))
					newRetFldNames[z++] = tmpRetFldNames[i];
			}
			return newRetFldNames;
		}

	}

	private static synchronized List getResultData(ResultSet rs) {
		try {
			List clist = new ArrayList();
			for (int i = 0; i < rs.getMetaData().getColumnCount(); i++) {
				clist.add(rs.getMetaData().getColumnName(i + 1));
			}
			List dlist = new ArrayList();
			while (rs.next()) {
				Map hash = new HashMap();
				for (int j = 0; j < clist.size(); j++) {
					String data = rs.getString((String) clist.get(j));
					if (data != null)
						hash.put(clist.get(j), data);
				}
				dlist.add(hash);
			}
			return dlist;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}

	}

	// BY KB
	// public static String getMenu(String user_id, String module_id,
	// String parent_id) {
	// String menu = null;
	// Connection con = getConnection();
	// try {
	//
	// String moduSQL =
	// "SELECT M.ENGLISH MODULE_NAME,M.MODULE_ID MODULE_ID,MURL FROM TC_SA_MH_MODULES M WHERE M.MODULE_ID!='M0' ORDER BY M.MORDER";
	// if (pstmt == null) {
	// String menuSQL =
	// "SELECT DISTINCT P.MORDER,P.PAGEID,P.ENGLISH,P.PAGEURL,DECODE(V.PAGE_ID,NULL,'Y','Y') ISENABLE\n"
	// + "FROM TC_SA_MH_PAGES P,TC_SA_USERRIGHTSVIEW V\n"
	// +
	// "WHERE NVL(VISIBLE,'Y')='Y' AND P.MODULE_ID=V.MODULE_ID(+) AND P.PAGEID=V.PAGE_ID(+)\n"
	// +
	// "AND V.USER_ID(+)=? AND P.MODULE_ID=? AND NVL(P.PARENTPAGEID,' ') = ?\n"
	// + "ORDER BY P.MORDER";
	// pstmt = con.prepareStatement(menuSQL);
	// }
	// if (module_id == null) {
	// Statement stmt = con.createStatement();
	// ResultSet rs = stmt.executeQuery(moduSQL);
	// List list = getResultData(rs);
	// rs.close();
	// stmt.close();
	// menu = "[['ePIS-PS', 0,";
	// for (int i = 0; i < list.size(); i++) {
	// Map hash = (Map) list.get(i);
	// if (hash.get("MURL") != null)
	// menu += "['" + hash.get("MODULE_NAME") + "', '"
	// + hash.get("MURL") + "']";
	// else
	// menu += "['"
	// + hash.get("MODULE_NAME")
	// + "', 0, "
	// + getMenu(user_id,
	// (String) hash.get("MODULE_ID"), " ")
	// + "]";
	// if (i + 1 < list.size())
	// menu += ",";
	// }
	// menu += "]]";
	// con.close();
	// return menu;
	// } else {
	// pstmt.setString(1, user_id);
	// pstmt.setString(2, module_id);
	// pstmt.setString(3, parent_id);
	// ResultSet rs = pstmt.executeQuery();
	// List list = getResultData(rs);
	// rs.close();
	// pstmt.close();
	// pstmt = null;
	// menu = "";
	// for (int i = 0; i < list.size(); i++) {
	// Map hash = (Map) list.get(i);
	// if (hash.get("PAGEURL") == null)
	// menu += "['"
	// + hash.get("ENGLISH")
	// + "', 0, "
	// + getMenu(user_id, module_id,
	// (String) hash.get("PAGEID")) + "]";
	// else {
	// if (hash.get("ISENABLE").toString().equals("Y"))
	// menu += "['" + hash.get("ENGLISH") + "', '"
	// + hash.get("PAGEURL") + "']";
	// else
	// menu += "['<font color=gray>" + hash.get("ENGLISH")
	// + "</font>', '']";
	// }
	// if (i + 1 < list.size())
	// menu += ",";
	// }
	// }
	//
	// } catch (SQLException e) {
	// e.printStackTrace();
	// }
	//
	// try {
	// con.close();
	//
	// } catch (SQLException e1) {
	//
	// e1.printStackTrace();
	// }
	// return menu;
	// }

	// BY ANJAN
	public static String getMenu(String user_id, String module_id,
			String parent_id) {

		String menu = null;
		Connection con = getConnection();

		String moduSQL = "SELECT M.ENGLISH MODULE_NAME,M.MODULE_ID MODULE_ID,MURL FROM TC_SA_MH_MODULES M WHERE M.MODULE_ID!='M0' AND (M.VISIBILITY is null or M.VISIBILITY <> 'N') ORDER BY M.MORDER";
		if(module_id != null)
		{			
			moduSQL = " SELECT M.ENGLISH MODULE_NAME,M.MODULE_ID MODULE_ID,MURL " 
					+ " FROM TC_SA_MH_MODULES M " 
					+ " WHERE M.MODULE_ID != 'M0' "
					+ " AND M.MODULE_ID = 'M10' "
					+ " AND (M.VISIBILITY is null or M.VISIBILITY <> 'N') " 
					+ " ORDER BY M.MORDER ";
		}
		
// *****************************
// WITHOUT MENU ACCESS CONTROL
// *****************************
//				+ " V.USER_ID,P.MODULE_ID,P.PARENTPAGEID "
//				+ "FROM TC_SA_MH_PAGES P,TC_SA_USERRIGHTSVIEW V "
//				+ "WHERE NVL(VISIBLE,'Y')='Y' AND P.MODULE_ID=V.MODULE_ID(+) AND P.PAGEID=V.PAGE_ID(+) "
//				// +"AND V.USER_ID(+)=? AND P.MODULE_ID=? AND NVL(P.PARENTPAGEID,' ') = ? "
//				+ "ORDER BY P.MORDER";

// *****************************		
// WITH MENU ACCESS CONTROL	
// *****************************		
		/* Achintya Start - 29032013 
		 * Reason: To implement Role Based Access Control 
		 * Note: Following code block is blocked only when Role Based Access Control is required ... */
		

//	String menuSQL = "SELECT DISTINCT P.MORDER,P.PAGEID,P.ENGLISH,P.PAGEURL,'Y' ISENABLE, "
//			+ " a.USERID,P.MODULE_ID,P.PARENTPAGEID "
//			+ " FROM TC_SA_MH_PAGES P,TC_SA_MH_USER_ACCESS a "
//			+ " WHERE p.ACCESS_KEY = a.ACCESS_KEY and a.USERID='"+user_id+"' and (P.VISIBLE is null or P.VISIBLE <> 'N')"
//			+ " ORDER BY P.MORDER";
//		
//		if(module_id != null)
//		{			
//			menuSQL = "SELECT DISTINCT P.MORDER,P.PAGEID,P.ENGLISH,P.PAGEURL,'Y' ISENABLE, "
//					+ " a.USERID,P.MODULE_ID,P.PARENTPAGEID "
//					+ " FROM TC_SA_MH_PAGES P,TC_SA_MH_USER_ACCESS a "
//					+ " WHERE p.ACCESS_KEY = a.ACCESS_KEY and a.USERID='"+user_id+"' and (P.VISIBLE is null or P.VISIBLE <> 'N') "
//					+ " AND P.MODULE_ID = 'M10' "
//					+ " ORDER BY P.MORDER";
//			module_id = null;
//		}
		
		/* The following block of code is only required for Role Based Access Control 
		 * Code - Block Start */
		
		String menuSQL = "SELECT DISTINCT P.MORDER,P.PAGEID,P.ENGLISH,P.PAGEURL,'Y' ISENABLE, "
	            + " a.USERID,P.MODULE_ID,P.PARENTPAGEID "
	            + " FROM TC_SA_MH_PAGES P,TC_SA_ROLE_ACCESS_CONTROL_VW a "
	            + " WHERE p.ACCESS_KEY = a.ACCESS_KEY and a.USERID='"+user_id+"' and (P.VISIBLE is null or P.VISIBLE <> 'N')"
	            + " ORDER BY P.MORDER";
	        
	        if(module_id != null)
	        {            
	            menuSQL = "SELECT DISTINCT P.MORDER,P.PAGEID,P.ENGLISH,P.PAGEURL,'Y' ISENABLE, "
	                    + " a.USERID,P.MODULE_ID,P.PARENTPAGEID "
	                    + " FROM TC_SA_MH_PAGES P,TC_SA_ROLE_ACCESS_CONTROL_VW a "
	                    + " WHERE p.ACCESS_KEY = a.ACCESS_KEY and a.USERID='"+user_id+"' and (P.VISIBLE is null or P.VISIBLE <> 'N') "
	                    + " AND P.MODULE_ID = 'M10' "
	                    + " ORDER BY P.MORDER";
	            module_id = null;
	            
	        }
	        
			/* Code - Block End */
			/* Achintya End - 29032013 */
		try {
			pstmt = con.prepareStatement(menuSQL);
		} catch (SQLException e1) {
			e1.printStackTrace();
		}

		List moduleList = null;
		List menuList = null;
		try {
			Statement stmt1 = con.createStatement();
			Statement stmt2 = con.createStatement();

			ResultSet rs1 = stmt1.executeQuery(moduSQL);
			moduleList = getResultData(rs1);

			ResultSet rs2 = stmt2.executeQuery(menuSQL);
			menuList = getResultData(rs2);

			rs1.close();
			stmt1.close();

			rs2.close();
			stmt2.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		try {
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		String mm = getMenuFromList(user_id, module_id, parent_id, moduleList,
				menuList);
		
		//**********************************************************************************************
		// THIS IS EXAMPLE CODE:START
		//String ss = getMaxValPK("SA_M_USER","USER_ID","E/",7);
		//System.out.println("Next PK="+ss);
		//getPSUser();
		// THIS IS EXAMPLE CODE:END
		//**********************************************************************************************
		
		return mm;

	}

	private static String getMenuFromList(String user_id, String module_id,
			String parent_id, List moduleList, List menuList) {

		String menu = null;

		if (module_id == null) {
			List list = moduleList;

			menu = "[['ePIS-VOC', 0,";
			for (int i = 0; i < list.size(); i++) {
				Map hash = (Map) list.get(i);
				if (hash.get("MURL") != null)
					menu += "['" + hash.get("MODULE_NAME") + "', '"
							+ hash.get("MURL") + "']";
				else
					menu += "['"
							+ hash.get("MODULE_NAME")
							+ "', 0, "
							+ getMenuFromList(user_id,
									(String) hash.get("MODULE_ID"), " ",
									moduleList, menuList) + "]";
				if (i + 1 < list.size())
					menu += ",";
			}
			menu += "]]";
			return menu;
		} else {
			List listAll = menuList;
			List list = null;
			list = filterMenuList(user_id, module_id, parent_id, menuList);
			
			
			menu = "";
			for (int i = 0; i < list.size(); i++) {
				Map hash = (Map) list.get(i);
				if (hash.get("PAGEURL") == null)
					menu += "['"
							+ hash.get("ENGLISH")
							+ "', 0, "
							+ getMenuFromList(user_id, module_id,
									(String) hash.get("PAGEID"), moduleList,
									menuList) + "]";
				else {
					if (hash.get("ISENABLE").toString().equals("Y"))
						menu += "['" + hash.get("ENGLISH") + "', '"
								+ hash.get("PAGEURL") + "']";
					else
						menu += "['<font color=gray>" + hash.get("ENGLISH")
								+ "</font>', '']";
				}
				if (i + 1 < list.size())
					menu += ",";
			}
		}
		return menu;

	}

	private static List<Map> filterMenuList(String user_id, String module_id,
			String parent_id, List<Map> menuList) {

		
//		System.out.println("user_id="+user_id+" module_id "+module_id+" parent_id "+parent_id+" menu size="+menuList.size());
		List<Map> resultList = new ArrayList<Map>();
		Map hash = null;
		for (int x = 0; x < menuList.size(); x++) {
			hash = (Map) menuList.get(x);
			String userID = (String) hash.get("USER_ID");

			String moduleID = (String) hash.get("MODULE_ID");
			String parentPageID = (String) hash.get("PARENTPAGEID");
			
//			System.out.println("................USER_ID="+userID+" MODULE_ID "+moduleID+" PARENTPAGEID "+parentPageID);
			
			if (parentPageID == null)
				parentPageID = " ";

			if (userID == null && moduleID != null
					&& moduleID.equals(module_id) && parentPageID != null
					&& parentPageID.equals(parent_id)) {

				resultList.add((Map) menuList.get(x));
			}

			else if (userID != null && userID.equals(user_id)
					&& moduleID != null && moduleID.equals(module_id)
					&& parentPageID != null && parentPageID.equals(parent_id)) {

				resultList.add((Map) menuList.get(x));
			}
		}
		
		return resultList;
	}

	/**
	 * @param fileName
	 *            :name of the destination file
	 * @param file
	 *            : File Object to be stored on server File system
	 * @param id
	 *            : If any id is required to be prefixed with file name,like
	 *            idxxx<seperator>Filename. else use null
	 * @param FilePathKey
	 *            : the key which is mentioned in the
	 *            epis_ps/ejb-property/proj_server.properties file
	 * @param seperator
	 *            : character used as seperator between id and fle name.
	 * @return
	 * @throws Exception
	 */
	public static String storeUploadedFile(String fileName, File file,
			String id, String FilePathKey, String seperator) throws Exception {

		if (id != null && seperator == null)
			return null;
		String filePath = null;

		// String path = EjbProperties
		// .getProperty(EjbProperties.PROJ_SERVER_FILEUPLOAD_DIR);

		String path = EjbProperties.getProperty(FilePathKey);

		String fullFileName = null;
		if (id != null)
			fullFileName = path + id + seperator + fileName;
		else
			fullFileName = path + fileName;

		createUploadedDir(path);

		File theFile = new File(fullFileName);
		FileUtils.copyFile(file, theFile);
		filePath = fullFileName;
		return filePath;
	}

	/**
	 * @param fileName
	 *            :name of the destination file
	 * @param id
	 *            : If any id is is prefixed with file name,like
	 *            idxxx<seperator>Filename. else use null
	 * @param FilePathKey
	 *            : the key which is mentioned in the
	 *            epis_ps/ejb-property/proj_server.properties file
	 * @return
	 * @throws Exception
	 */
	public static boolean removeUploadedFile(String fileName, String id,
			String FilePathKey, String seperator) throws Exception {

		// String path = EjbProperties
		// .getProperty(EjbProperties.PROJ_SERVER_FILEUPLOAD_DIR);

		String path = EjbProperties.getProperty(FilePathKey);

		String sFile = null;
		if (id != null)
			sFile = path + id + seperator + fileName;
		else
			sFile = path + fileName;

		File f1 = new File(sFile);
		boolean s = f1.delete();
		return s;

	}

	private static boolean createUploadedDir(String dir) throws Exception {

		try {
			int v = dir.lastIndexOf("/");
			String strDirectoy = null;
			if (v == (dir.length() - 1))
				strDirectoy = dir.substring(0, dir.length() - 1);

			// determining if folder exist or not
			/*
			 * boolean exists = (new File("filename")).exists(); if (exists) {
			 * // File or directory exists } else { // File or directory does
			 * not exist }
			 */

			boolean success = (new File(strDirectoy)).mkdir();
			System.out.println("file Upoad directory created>" + success);
			return success;
		} catch (Exception e) {// Catch exception if any
			System.err.println("Error in creating uploaded Direcrory: "
					+ e.getMessage());
		}
		return false;

	}

	/**
	 * @param fName
	 *            : name of the file
	 * @param id
	 *            : If any id is prefixed with file name,like
	 *            idxxx<seperator>Filename. else use null
	 * @param FilePathKey
	 *            : the key which is mentioned in the
	 *            epis_ps/ejb-property/proj_server.properties file
	 * @return
	 * @throws Exception
	 */

	public static File getUploadFile(String fName, String id,
			String FilePathKey, String seperator) throws Exception {

		String filename = null;
		if (id != null)
			filename = id + seperator + fName;
		else
			filename = fName;

		// String path = EjbProperties
		// .getProperty(EjbProperties.PROJ_SERVER_FILEUPLOAD_DIR);

		String path = EjbProperties.getProperty(FilePathKey);

		//java.io.File file = new java.io.File(path + filename);
		java.io.File file = null;
        if(path==null)
        	file = new java.io.File("c:/epis_upload/" + filename);
        else
        	file = new java.io.File(path + filename);

		if (!file.exists())
			return null;
		return file;
	}

	/**
	 * @param fromFileName
	 * @param fromId
	 * @param fromFilePathKey
	 *            :the key which is mentioned in the
	 *            epis_ps/ejb-property/proj_server.properties file
	 * @param toFileName
	 * @param toId
	 * @param toFilePathKey
	 *            :the key which is mentioned in the
	 *            epis_ps/ejb-property/proj_server.properties file
	 * @throws Exception
	 */

	public static void copyUploadedFile(String fromFileName, String fromId,
			String fromFilePathKey, String toFileName, String toId,
			String toFilePathKey, String seperator) throws Exception {

		File file = getUploadFile(fromFileName, fromId, fromFilePathKey,
				seperator);
		if (file != null)
			storeUploadedFile(toFileName, file, toId, toFilePathKey, seperator);
		else
			throw new Exception("UploadedSourceFileNotFoundException"
					+ " For File Name=" + fromFileName + " & Id=" + fromId);

	}

	/**
	 * get formated String from given Date
	 * 
	 * @param date
	 * @return
	 */
	public static String dateToString(Date date) {
		if (date == null)
			return "";
		String s = formatter.format(date);
		return s;
	}

	/**
	 * get Date from a formated Date String
	 * 
	 * @param date_s
	 * @return
	 */
	public static Date stringToDate(String date_s) {
		Date date = null;
		try {
			date = formatter.parse(date_s);
		} catch (ParseException e) {
			// e.printStackTrace();
		}
		return date;
	}
	
	

	/**
	 * get formated String from given DateTime
	 * 
	 * @param date
	 * @return
	 */
	public static String dateTimeToString(Date date) {
		if (date == null)
			return "";
		String s = formatterDateTime.format(date);
		return s;
	}

	/**
	 * get DateTime from a formated DateTime String
	 * 
	 * @param date_s
	 * @return
	 */
	public static Date stringToDateTime(String date_s) {
		Date date = null;
		try {
			date = formatterDateTime.parse(date_s);
		} catch (ParseException e) {
		}
		return date;
	}

	
	
	/**
	 * get formated String from given DateTime
	 * 
	 * @param date
	 * @return
	 */
	public static String dateTimeYYYYToString(Date date) {
		if (date == null)
			return "";
		String s = formatterDateTimeYYYY.format(date);
		return s;
	}

	/* DRC Start  */
	
	/**
	 * get formated String from given DateTime
	 * 
	 * @param date
	 * @return
	 */
	public static String dateTimeHHMMSSYYYYToString(Date date) {
		if (date == null)
			return "";
		String s = formatterHHMMSSYYYY.format(date);
		return s;
	}

	/**
	 * get DateTime from a formated DateTime String
	 * 
	 * @param date_s
	 * @return
	 */
	public static Date stringToDateTimeHHMMSSYYYY(String date_s) {
		Date date = null;
		try {
			date = formatterHHMMSSYYYY.parse(date_s);
		} catch (ParseException e) {
		}
		return date;
	}	
	
	/* DRC End  */
	
	/**
	 * get DateTime from a formated DateTime String
	 * 
	 * @param date_s
	 * @return
	 */
	public static Date stringToDateTimeYYYY(String date_s) {
		Date date = null;
		try {
			date = formatterDateTimeYYYY.parse(date_s);
		} catch (ParseException e) {
		}
		return date;
	}
	
	/**
	 * Return the YearMonth formated String of the given Date like 201101 for
	 * Jan 2011
	 * 
	 * @param date
	 * @return String
	 */
	public static String getYearMonth(Date date) {
		DateFormat formatterYear = new SimpleDateFormat("yyyy");
		DateFormat formatterMOnth = new SimpleDateFormat("MM");
		String year = formatterYear.format(date);
		String month = formatterMOnth.format(date);
		System.out.println("yearmonth=>" + (year + month));
		return year + month;
	}

	/**
	 * Return the YearMonth formated String of the current Date like 201101 for
	 * Jan 2011
	 * 
	 * @return String
	 */
	public static String getYearMonth() {
		Date date = new Date();
		return getYearMonth(date);
	}

	/**
	 * When you using any OneToMeny relation with FatchType = Lazy(which is
	 * default value) you have to use this method to load the data that are
	 * lazily initialized.Use only in EJB tire
	 * 
	 * @param <E>
	 * @param list
	 */
	public static <E> void loadData(List<E> list) {
		if (list != null) {
			list.toArray();
		}
		// TODO Auto-generated method stub
	}

	/**
	 * @deprecated : use ModelUtil.getArrayListFromPersistanceBag() instead
	 * @param array
	 * @param className
	 * @return
	 */
	public static List getListOfObjectFromObjectArray(Object[] array,
			String className) {
		Class cls = null;

		try {
			cls = Class.forName(className);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		cls.getClass();

		ArrayList al = new ArrayList();
		if (array != null && array.length > 0) {
			for (int i = 0; i < array.length; i++) {
				al.add(cls.cast(array[i]));
			}
			return al;
		} else {
			return null;
		}
	}

	/**
	 * when you use xxxEBean xxxEBeanOBJ= em.find(); then it returns Persistence
	 * Bag for its dependents. This method helps to get ArrayList from that
	 * Persistence Bag. Example: ArrayList al =
	 * MOdelUtil.getArrayListFromPersistanceBag
	 * (xxxEBeanOBJ.getDependents(),xxxdependentEBean..class.getName());
	 * 
	 * @param array
	 * @param className
	 * @return
	 * @throws Exception
	 */
	public static List getArrayListFromPersistanceBag(Object ob,
			String className) throws Exception {

		if (ob != null
				&& ob.getClass().getName()
						.equals("org.hibernate.collection.PersistentBag")) {

			Class cls = null;
			try {
				cls = Class.forName(ob.getClass().getName());
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			Method[] methods = cls.getMethods();
			Method method = null;
			for (int i = 0; i < methods.length; i++) {
				if (("toArray").equalsIgnoreCase(methods[i].getName())) {
					method = methods[i];
				}
			}

			Object[] obArr = null;
			try {

				obArr = (Object[]) method.invoke(cls.cast(ob), (Object[])null);

			} catch (Exception e) {
				e.printStackTrace();
			}
			if (obArr != null)
				return getArrayListFromPersistanceBag(obArr, className);

		} else if (ob != null) {
			Object[] obx = null;
			try {
				obx = (Object[]) ob;
			} catch (Exception e) {
				obx = null;
				throw new Exception(
						"One of the cause may be only PersistanceBag or Object[] is expected in getArrayListFromPersistanceBag() method");
			}
			if (obx != null)
				return getArrayListFromPersistanceBag(obx, className);
		}

		return new ArrayList();

	}

	/**
	 * when you use xxxEBean xxxEBeanOBJ= em.find(); then it returns Persistence
	 * Bag for its dependents. This method helps to get ArrayList from that
	 * Persistence Bag. Example: ArrayList al =
	 * MOdelUtil.getArrayListFromPersistanceBag
	 * (xxxEBeanOBJ.getDependents().toArray
	 * (),xxxdependentEBean..class.getName());
	 * 
	 * @param array
	 * @param className
	 * @return
	 */
	private static List getArrayListFromPersistanceBag(Object[] array,
			String className) {

		Class cls = null;

		try {
			cls = Class.forName(className);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		cls.getClass();

		ArrayList al = new ArrayList();
		if (array != null && array.length > 0) {
			for (int i = 0; i < array.length; i++) {
				al.add(cls.cast(array[i]));
			}
			return al;
		} else {
			return null;
		}
	}
	
	/**
	 * @param tableName  : Name of the table
	 * @param columnName : Name of the column
	 * @param prefixText : Pre-fix that is used in PK
	 * @param lengthOfPK : length of the PK,not length of the PK Column
	 * @return           : next applicable pk value prefixing the prefixed text
	 * @description      : this will return ([Prefixed text]maxval+1) from the given column of the given table 
	 */
	public static String getMaxValPK(String tableName,String columnName,String prefixText,int lengthOfPK){
		String nextPK=null;
		
		String maxVal = null;
		int prfxLen=prefixText.length();
		int deff = lengthOfPK -prfxLen;
		
		//Connection conn = getDSConnection();
		Connection conn = getConnection();
		PreparedStatement pstmt = null;

		String sql = " select max(to_number(substr("+columnName+","+(prfxLen+1)+"))) "+
			" from "+tableName+ 
			" where "+ 
			" REGEXP_LIKE (substr("+columnName+","+(prfxLen+1)+"), '[0-9]{"+deff+"}$') "+ 
			" and REGEXP_LIKE (substr("+columnName+","+(prfxLen+1)+"), '^[0-9]{"+deff+"}') ";
		
		System.out.println("SQL==="+sql);
		
		
		try {
			pstmt = conn.prepareStatement(sql);
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		try {
			Statement stmt1 = conn.createStatement();

			ResultSet rs1 = pstmt.executeQuery(sql);
			while(rs1!=null && rs1.next()){
				maxVal = rs1.getString(1);
				
			}

			rs1.close();
			stmt1.close();


		} catch (SQLException e) {
			e.printStackTrace();
		}
		try {
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		if(maxVal!=null){
			nextPK=prefixText;
			
			int maxValInt = (Integer.parseInt(maxVal));
			maxValInt += 1;
			
			deff=lengthOfPK -(Integer.toString(maxValInt).length()+prfxLen);
			
			for(int i=0;i<deff;i++)
				nextPK+="0";
						
			nextPK+=String.valueOf(maxValInt);
		}		
		else
		{
			/* This part executes iff the given Table is empty.*/
			nextPK=prefixText;
			deff= lengthOfPK - (prfxLen + 1);
			for(int i=0;i<deff;i++)
				nextPK+="0";
			nextPK += "1";
		}
		
		return nextPK;
		
		
	}
	
	// JDBC SQL Example: this is only example code.NOT used anywhere in the project
	// You Can use this approach in SessionEJB to retrieve data 
	public static String getPSUser(){
		
		String ret=null;
		Connection conn = ModelUtil.getDSConnection();

		PreparedStatement pstmt = null;
		String sql="select LOGIN_ID  from TC_GN_M_USER where THEME = ?";

		System.out.println("SQL==="+sql);
		
		
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, "them_1");
		} catch (SQLException e1) {
			e1.printStackTrace();
		}

		try {
			ResultSet rs1 = null;
			boolean r = pstmt.execute();
			if(r){ // that is if(r==true)
				rs1 = pstmt.getResultSet();
				while(rs1!=null && rs1.next()){
					String s = rs1.getString(1);
					System.out.println("User Name= "+ s);
					
				}
			}else{
				int i = pstmt.getUpdateCount();
				System.out.println(i+" Records updated...");
			}
            if(rs1!=null)
            	rs1.close();
			pstmt.close();


		} catch (SQLException e) {
			e.printStackTrace();
		}
		try {
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return ret;
		
		
	}
     /**
	 * get formated String from given DateTime
	 * 
	 * @param date
	 * @return
	 */
	public static String dateYYYYToString(Date date) {
		if (date == null)
			return "";
		String s = formatterDateYYYY.format(date);
		return s;
	}

	/**
	 * get DateTime from a formated DateTime String
	 * 
	 * @param date_s
	 * @return
	 */
	public static Date stringToDateYYYY(String date_s) {
		Date date = null;
		try {
			date = formatterDateYYYY.parse(date_s);
		} catch (ParseException e) {
		}
		return date;
	}

	/**
	 * @author : Achintya
	 * @param key : Enter the Key Value
	 * @return : Return the Corresponding Data
	 */
	public static String getDataFromSystemParam(String key) {
		String result=null;
    	ResultSet rs1 = null; 
		Connection conn = ModelUtil.getDSConnection();

		PreparedStatement pstmt = null;
        String sql = " SELECT S.PVAL "
        			+ " FROM TC_GN_M_SYSTEMPARAMS S "
        			+ " WHERE S.PKEY = '" + key + "' ";
     	try {
     		pstmt = conn.prepareStatement(sql);
     		boolean r = pstmt.execute();
     		if(r)
     		{ // that is if(r==true)
     			rs1 = pstmt.getResultSet();
	     		while(rs1!=null && rs1.next())
	     		{
	     			result = rs1.getString(1);							
				}
     		}
			if(rs1!=null)
			{
				rs1.close();
				pstmt.close();
			}
	        }
     	catch (SQLException e1)
     	{
     		e1.printStackTrace();
     	}
     	try {
     		conn.close();
     		}
     	catch (SQLException e) {
     		e.printStackTrace();
     		}        
		return result;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getKeyGenXML
	* Date of Creation:		15-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		java.lang.String,java.lang.String,java.lang.String
	* Outputs:				java.lang.String
	* Purpose:				To generate unique key for XML
	*
	********************************************************************/
	
	/**
	 * @param xmlName : Name of the XML
	 * @param length  : Length of the PK
	 * @param pad     : Padding
	 * @return		  : Auto Generated PK for XML
	 */
	public static String getKeyGenXML(String xmlName,String length,String pad)
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		String pk = null;
		try {
			cs = conn.prepareCall("{call XML_PROCESS_DATA.KEY_GEN_PROC(?,?,?,?)}");
			cs.setString(1, xmlName);
			cs.setString(2, length);
			cs.setString(3, pad);				
			cs.registerOutParameter(4, Types.VARCHAR);
			
			cs.execute();
			pk = cs.getString(4);
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
		}		
		return pk;
	}

	/*    DRC Start */

	/**
	 * @return the formatterHHMMSSYYYY
	 */
	public static DateFormat getFormatterHHMMSSYYYY() {
		return formatterHHMMSSYYYY;
	}

	/**
	 * @param formatterHHMMSSYYYY the formatterHHMMSSYYYY to set
	 */
	public static void setFormatterHHMMSSYYYY(DateFormat formatterHHMMSSYYYY) {
		ModelUtil.formatterHHMMSSYYYY = formatterHHMMSSYYYY;
	}
	
	  public static String getFormattedMoney(double money)
	  {
	    String formattedMoney = " ";
	    try
	    {
	      DecimalFormatSymbols dec = new DecimalFormatSymbols();
	      DecimalFormat format = new DecimalFormat();
	      format.setDecimalFormatSymbols(dec);
	      format.applyPattern("###0.00");
	      formattedMoney = format.format(money);
	    }
	    catch (Exception e)
	    {
	      e.printStackTrace();
	    }
	    return formattedMoney;
	  }
	
	
	/*    DRC End */
	
	// Subhajit Starts
	
	public static void pushXmlTruRestClient(String url ,String strxml) {
		
		try{
		
		
		RestClient client = new RestClient();
		Resource resource = client.resource(url);
		System.out.println("Resoure Ready: " + resource);
		String response = resource.contentType("text/xml").accept("text/plain").post(String.class, strxml);
		System.out.println("Response:"+response);
		}catch(Exception e){e.printStackTrace();}
		
	}
	
	//Subhajit Ends
	public static String getURLData(String addr){
		try{
				java.net.URL url = new java.net.URL(addr);
				java.net.HttpURLConnection conn = (java.net.HttpURLConnection) url.openConnection();
				conn.setRequestMethod("GET");
				conn.connect();
				java.io.InputStream in = conn.getInputStream();
				java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.InputStreamReader(in));
				String text = reader.readLine();
				System.out.println(text);
				conn.disconnect();
				return text;
			}catch(Exception ex)
			{
				ex.printStackTrace();
				System.out.println("made it here");
				return ex.getMessage();
			}		
	}	
	
	
	@SuppressWarnings("unchecked")
	public static String getJSONString(EntityManager em, String sql, String columns, String[] params){
		
		System.out.println("getJSONString......................Called");
		System.out.println("SQL: \n" + sql + "\n");
		List<LinkedHashMap<String,Object>> dataList = new ArrayList<LinkedHashMap<String,Object>>();
		String[] cols = columns.split(",");
		Query query = em.createNativeQuery(sql);
		if(params!=null){
			for(int i=0;i<params.length;i+=2){
				if(sql.indexOf(":"+params[i])>0){
					System.out.println("Param: " + params[i] + ", Value: " + params[i+1]);
					query.setParameter(params[i], params[i+1]);
				}
			}
		}
		List<Object[]> list = (List<Object[]>)query.getResultList();
		for(int i=0;i<list.size();i++){
			LinkedHashMap<String,Object> map = new LinkedHashMap<String,Object>();
			for(int j=0;j<cols.length;j++){
				map.put(cols[j], list.get(i)[j]);
			}
			dataList.add(map);
		}
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(dataList);
	}
		
	/**
	 * @author 		 : Debjit
	 * @param date_s : Add decimal at the end of a Rounded figure
	 * @return		 : ##.00
	 */
	public static String AddDecimalAtTheEnd(String value)
	{
		value = value+".00";
		return value;	
	}
	

	
	
	public static String getAutoCompleteLOVNative(EntityManager em, String sql, String[] params){
		
		Query query = em.createNativeQuery(sql);
		if(params!=null){
			for(int i=0;i<params.length;i+=2)query.setParameter(params[i], params[i+1]);
		}
		@SuppressWarnings("unchecked")
		ArrayList<Object[]> holder= (ArrayList<Object[]>) query.getResultList();
		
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
		return sb.toString();
	}	
	
	public static String getAutoCompleteLOV(EntityManager em, String eql, String[] params){
		
		Query query = em.createQuery(eql);
		if(params!=null){
			for(int i=0;i<params.length;i+=2)query.setParameter(params[i], params[i+1]);
		}
		@SuppressWarnings("unchecked")
		ArrayList<Object[]> holder= (ArrayList<Object[]>) query.getResultList();
		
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
		return sb.toString();
	}
	
	
	
	public static String getAutoCompleteLOV(EntityManager em, String eql, Map<?,?> params){
		
		Query query = em.createQuery(eql);
		if(params!=null){
			@SuppressWarnings("unchecked")
			Map<String,String[]> map = (Map<String,String[]>)params;
			for(String es: map.keySet()){
				String pkey = es.substring(es.lastIndexOf('.')+1);
				if(eql.indexOf(":"+pkey)>0){
					if(map.get(es).length==1){
						System.out.println(pkey + ": " + map.get(es)[0]);
						query.setParameter(pkey, map.get(es)[0]);
					}
					else{
						query.setParameter(pkey, map.get(es));
					}
				}
			}
		}
		@SuppressWarnings("unchecked")
		ArrayList<Object[]> holder= (ArrayList<Object[]>) query.getResultList();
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
		return sb.toString();
	}
	
	
	@SuppressWarnings("unchecked")
	public static String getLookupDataFromNativeSql(EntityManager em, String sql, String[] params){
		System.out.println("getLookupDataFromNativeSql.............Start");
		Query q = em.createNativeQuery(sql);
		if(params!=null){
			for(int i=0;i<params.length;i+=2)q.setParameter(params[i], params[i+1]);
		}
		List<Object[]> list = q.getResultList();
		StringBuffer sb = new StringBuffer(); 
		for(Object[] oba:list){
			for(int j=0;j<oba.length;j++){
				sb.append(",,");
				sb.append(oba[j]);
			}
		}
		sb.delete(0, 2);
		sb.insert(0, "Port Code:80,,Port Name:200,,Country Name:200,,PCD:0,,PCSCD:0####");
		System.out.println("getLookupDataFromNativeSql.............End");
		return sb.toString();
	}
	
	@SuppressWarnings("unchecked")
	public static String getLookupDataFromNativeSql(EntityManager em, String sql,  Map<?,?> params, String cols){
		System.out.println("getLookupDataFromNativeSql.............Start");
		String rec_cnt = "0####";
		if( Integer.parseInt( ((String[])params.get("sl_pos"))[0] )==0 ){
			Query queryC = em.createNativeQuery("SELECT COUNT(*) FROM  ("+sql+")");
			Map<String,String[]> map = (Map<String,String[]>)params;
			for(String es: map.keySet()){
				String pkey = es.substring(es.lastIndexOf('.')+1);
				if(sql.indexOf(":"+pkey)>0){
					if(map.get(es).length==1){
						System.out.println(pkey + ": " + map.get(es)[0]);
						queryC.setParameter(pkey, map.get(es)[0]);
					}
					else{
						queryC.setParameter(pkey, map.get(es));
					}
				}
			}
			String count = ""+queryC.getResultList().get(0);
			System.out.println("Total Records: " + count);
			rec_cnt = count+"####";
		}
		int col_len = cols.split(",,").length;
		Query q = em.createNativeQuery(sql);
		Map<String,String[]> map = (Map<String,String[]>)params;
		for(String es: map.keySet()){
			String pkey = es.substring(es.lastIndexOf('.')+1);
			if(sql.indexOf(":"+pkey)>0){
				if(map.get(es).length==1){
					System.out.println(pkey + ": " + map.get(es)[0]);
					q.setParameter(pkey, map.get(es)[0]);
				}
				else{
					q.setParameter(pkey, map.get(es));
				}
			}
		}
		System.out.println( "Range Start: "+((String[])params.get("sl_pos"))[0] );
		q.setFirstResult( Integer.parseInt( ((String[])params.get("sl_pos"))[0] ) );
		q.setMaxResults(100);
		List<Object[]> list = q.getResultList();
		StringBuffer sb = new StringBuffer(); 
		for(Object[] oba:list){
			for(int j=0;j<col_len;j++){
				sb.append(",,");
				sb.append(oba[j]);
			}
		}
		sb.delete(0, 2);
		sb.insert(0, cols+"####");
		sb.insert(0,rec_cnt);
		System.out.println("getLookupDataFromNativeSql.............End");
		return sb.toString();
	}
	

	public static Object[] getEQLRangeQuery(EntityManager em, String sql, Object[] params){
		String count = "0";
		if( Integer.parseInt( params[params.length-2].toString() )==1 ){
			String sqlN = null;
			sqlN="select count(*) "+ sql.substring(sql.toLowerCase().indexOf("from"));
			Query queryC = em.createQuery(sqlN);
			for(int i=0;i<params.length-2;i++)if(sql.indexOf("?"+(i+1))>0)queryC.setParameter(i+1, params[i]);
			count = ""+queryC.getResultList().get(0);
			System.out.println("Total Records: " + count);
		}
		Query query = em.createQuery(sql);
		for(int i=0;i<params.length-2;i++)if(sql.indexOf("?"+(i+1))>0)query.setParameter(i+1, params[i]);
		System.out.println("Start Index  : " + params[params.length-2]);
		System.out.println("Offset Length: " + params[params.length-1]);
		query.setFirstResult(Integer.parseInt((String)params[params.length-2])-1 );
		query.setMaxResults(Integer.parseInt((String)params[params.length-1])-Integer.parseInt((String)params[params.length-2])+1);
		count="REC_CNT,"+count+","+params[params.length-2]+","+params[params.length-1];
		return new Object[]{query.getResultList(),count};
	}
	
	
	public static Object[] getNativeRangeQuery(EntityManager em, String sql, Object[] params){
		String count = "0";
		if( Integer.parseInt( params[params.length-2].toString() )==1 ){
			Query queryC = em.createNativeQuery("SELECT COUNT(*) FROM  ("+sql+")");
			for(int i=0;i<params.length-2;i++)if(sql.indexOf("?"+(i+1))>0)queryC.setParameter(i+1, params[i]);
			count = ""+queryC.getResultList().get(0);
			System.out.println("Total Records: " + count);
		}
		Query query = em.createNativeQuery(sql);
		for(int i=0;i<params.length-2;i++)if(sql.indexOf("?"+(i+1))>0)query.setParameter(i+1, params[i]);
		System.out.println("Start Index  : " + params[params.length-2]);
		System.out.println("Offset Length: " + params[params.length-1]);
		query.setFirstResult(Integer.parseInt((String)params[params.length-2])-1 );
		query.setMaxResults(Integer.parseInt((String)params[params.length-1])-Integer.parseInt((String)params[params.length-2])+1);
		count="REC_CNT,"+count+","+params[params.length-2]+","+params[params.length-1];
		return new Object[]{query.getResultList(),count};
	}
	
	/*
	 * *********************** SUBHAJIT BASAK:METHOD:ADDITION START***************************************
	 * *********************** REASON: LOOKUP UTILITY FOR PAGINATION *************************************
	 * *********************** PURPOSE: TO GET RESULTSET FOR SEARCH AND NON SEARCH PAGINATED LOV *********
	 * ***************************************************************************************************	
	 */
	//@@@@@@@@@@@@@@@@@@@@@@@@@@ FOR NATIVE QUERY @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
	@SuppressWarnings("unchecked")
	public static ArrayList<Object> getNativeResultsetLookupPagination(EntityManager em, String sql, String[] params)
	{
		 ArrayList<Object> resultset= new ArrayList<Object>();
		 
		     String index=params[0];
			 String searchfld=params[1];
			 String searchVal=params[2];
			 int indx = Integer.parseInt(index);
			 Query query = em.createNativeQuery(sql);
	         if(searchfld.length()>1)
	             {
	             	if(searchVal.equals("%%") || searchVal.equals("%") )
	             	{
	             	     query.setFirstResult(indx);
	             	    resultset= (ArrayList<Object>) query.setMaxResults(10).getResultList();
	         	       
	             	}else{
	             		resultset= (ArrayList<Object>) query.getResultList();
	             	     }
	             }
	         else{
						 query.setFirstResult(indx);
						 resultset= (ArrayList<Object>) query.setMaxResults(10).getResultList();
	              }	
		
		return resultset;
	}
	//@@@@@@@@@@@@@@@@@@@@@@@@@@ FOR EQL QUERY @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
	@SuppressWarnings("unchecked")
	public static ArrayList<Object> getEQLResultsetLookupPagination(EntityManager em, String eql, String[] params)
	{
		 ArrayList<Object> resultset= new ArrayList<Object>();
		 
		     String index=params[0];
			 String searchfld=params[1];
			 String searchVal=params[2];
			 int indx = Integer.parseInt(index);
			 Query query = em.createQuery(eql);
	         if(searchfld.length()>1)
	             {
	             	if(searchVal.equals("%%") || searchVal.equals("%") )
	             	{
	             	     query.setFirstResult(indx);
	             	    resultset= (ArrayList<Object>) query.setMaxResults(10).getResultList();
	         	       
	             	}else{
	             		resultset= (ArrayList<Object>) query.getResultList();
	             	     }
	             }
	         else{
						 query.setFirstResult(indx);
						 resultset= (ArrayList<Object>) query.setMaxResults(10).getResultList();
	              }	
		
		return resultset;
	}
	/*
	 * *********************** SUBHAJIT BASAK:ADDITION ENDS**********************************************
	 * ***************************************************************************************************	
	 */
	
	//@@@@@@@@@@@@@@@@@@@@@@@@@@ FOR lakh Format @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
	
	public static String formatLakh(double d) {
	    String s = String.format(Locale.UK, "%1.2f", Math.abs(d));
	    s = s.replaceAll("(.+)(...\\...)", "$1,$2");
	    while (s.matches("\\d{3,},.+")) 
	    {
	        s = s.replaceAll("(\\d+)(\\d{2},.+)", "$1,$2");
	    }
	    String holderHash = s.replace('.', '#');
        String[] holder = holderHash.trim().split("#");
        if(holder[1].equals("00"))
        {
        	s = holder[0];
        }
	    return d < 0 ? ("-" + s) : s;
	}
	public static String formatLakhIntegerLongDoubleBigDecimal(String d) {
		int count = 0;
		for(int i =0; i < d.length(); i++)
		{   if(d.charAt(i) == '.')count++;
		    if(count==2)break;
		}  
		if(count==0)
		{
			d = d+".00";
		}else
		 if(count==1)
		 {
			 String holderHash = d.replace('.', '#');
			 String temp[] = holderHash.split("#");  
			 String afterdot = temp[1];
			 if(afterdot.equals("0") || afterdot.equals("1") || 
				afterdot.equals("2") ||
			    afterdot.equals("3") ||	afterdot.equals("4") ||	
			    afterdot.equals("5") ||	afterdot.equals("6") ||
			    afterdot.equals("7") ||	afterdot.equals("8") ||
			    afterdot.equals("9")) 
			 {
				 d =d+"0";
			 }
		 }
		 else{
			 return  d; 
		 }
	    String s = d;
	    s = s.replaceAll("(.+)(...\\...)", "$1,$2");
	    while (s.matches("\\d{3,},.+")) 
	    {
	        s = s.replaceAll("(\\d+)(\\d{2},.+)", "$1,$2");
	    }
	    String holderHash = s.replace('.', '#');
        String[] holder = holderHash.trim().split("#");
        if(holder[1].equals("00"))
        {
        	s = holder[0];
        }
	    return  s;
	}
	public static String unformatLakhIntegerLongDoubleBigDecimal(String d) 
	{
		String s = d.replaceAll(",", "");
		return s;
	}

	/*
	 * *********************** SUBHAJIT BASAK:ADDITION ENDS**********************************************
	 * ***************************************************************************************************	
	 */
	
}
