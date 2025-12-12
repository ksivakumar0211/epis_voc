package controller.util;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;


/**
 * @author Achintya
 * 
 */
public class ControllerUtil {

	public static final String POPUP_MESSAGE_SUCCESS = "SUCC";
	public static final String POPUP_MESSAGE_ERROR = "ERR";
	public static final String POPUP_MESSAGE_INFO = "INFO";
	public static final String POPUP_MESSAGE_INFO_LEFT_ALIGN = "LEFT";
	
	public static final String Lookup_Disable_Value = "Lookup_Disable_Value";
	//added by soumita for 15 character a/c no. validation
	public static final String Lookup_Disable_Value_For_Length = "Lookup_Disable_Value_For_Length";
	
	public static InitialContext getInitialContext(){
		
		Properties p = new Properties();
		p.put(Context.INITIAL_CONTEXT_FACTORY, "org.jnp.interfaces.NamingContextFactory");
		p.put(Context.URL_PKG_PREFIXES, "jboss.naming:org.jnp.interfaces");
		String partitionName = System.getProperty("jboss.partition.name", "DefaultPartition");
		System.out.println("partitionName:"+partitionName);
		p.put("jnp.partitionName", partitionName);
		try {
			return new InitialContext(p);
		} catch (NamingException e) {
			try {
				System.out.println("Error: " + e.getMessage());
				return new InitialContext();
			} catch (NamingException e1) {
				System.out.println("Error: " + e1.getMessage());
				return null;
			}
		}
	}

	public static Object getGenericSessionBean(String sessionBeanClassName)
			throws Exception {

		String ejbEARName = "epis_ee";
		String localORremote = "local";
		String tmp_localORremote = ClientProperties
				.getProperty(ClientProperties.PROJ_CLIENT_EJBLOOKUP_MODE);
		if (tmp_localORremote != null)
			localORremote = tmp_localORremote;

		String tmp_ejbEARName = ClientProperties
				.getProperty(ClientProperties.PROJ_CLIENT_EJBLOOKUP_NAME);
		if (tmp_ejbEARName != null)
			ejbEARName = tmp_ejbEARName;

		final String jndiName = ejbEARName + "/" + sessionBeanClassName + "/"
				+ localORremote;
		Context ic = getInitialContext();
		System.out.println("about to look up jndi name " + jndiName);
		Object obj = ic.lookup(jndiName);

		return obj;
	}

	/**@deprecated : use setLookupResult(request,response,arrayListlookupResult,ClassName)
	 * @param request
	 * @param response
	 * @param lookupResult
	 * @throws Exception
	 */
	public static void setLookupResult(HttpServletRequest request,
			HttpServletResponse response,
			ArrayList<Hashtable<String, String>> lookupResult) throws Exception {
		
	
		request.setAttribute("req_lookup_result", lookupResult);
		return;
	}
	
	public static void setLookupResult(HttpServletRequest request,
			HttpServletResponse response,
			ArrayList lookupResult, String className) throws Exception {
		
		ArrayList al = ControllerUtil.prepareShowResult(lookupResult, className);
		request.setAttribute("req_lookup_result", al);
		request.getSession().setAttribute("_SYS_lookup_search_orig_data",null);
		return;
	}

	public static ArrayList getLookupResult(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		if (request.getAttribute("req_lookup_result") == null)
			return null;
		else
			return (ArrayList<Hashtable<String, String>>) request
					.getAttribute("req_lookup_result");

	}

	public static void setPageSuccessMessage(HttpServletRequest request,
			String msg) throws Exception {
		request.setAttribute("pageSuccMsg", msg);

	}

//	public static ArrayList getPageSuccessMessage(HttpServletRequest request,
//			HttpServletResponse response) throws Exception {
//		if (request.getAttribute("pageSuccMsg") == null)
//			return null;
//		else
//			return (ArrayList<Hashtable<String, String>>) request
//					.getAttribute("pageSuccMsg");
//
//	}
	public static Object getPageSuccessMessage(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		if (request.getAttribute("pageSuccMsg") == null)
			return null;
		else
			return request.getAttribute("pageSuccMsg");

	}

	// Added on 28/7/11 (to get the list of errors in XML & Excel
	// Upload)nivedita
	/** use this method if your page needs to show many number of error message at the bottom of page.
	 * For example xml/excel upload page
	 * @param request
	 * @param msgList
	 * @throws Exception
	 */
	public static void setPageErrorMessage(HttpServletRequest request,
			ArrayList msgList) throws Exception {
		request.setAttribute("pageErrMsgList", msgList);
	}

	// Added on 28/7/11

	/** use this method if your page needs to show single error message top of the page.
	 * For example xml/excel upload page
	 * @param request
	 * @param messageString
	 * @throws Exception
	 */
	public static void setPageErrorMessage(HttpServletRequest request,
			String msg) throws Exception {
		request.setAttribute("pageErrMsg", msg);

	}
	
	/** use this method if your page needs to show fewer(just 2 or 3) error message top of the page.
	 * For example xml/excel upload page
	 * @param request
	 * @param messageList 
	 * @throws Exception
	 */
//	public static void setPageErrorMessageList(HttpServletRequest request,
//			ArrayList msgList) throws Exception {
//		request.setAttribute("pageErrMsg", msgList);
//
//	}

//	public static ArrayList getPageErrorMessage(HttpServletRequest request,
//			HttpServletResponse response) throws Exception {
//		if (request.getAttribute("pageErrMsg") == null)
//			return null;
//		else
//			return (ArrayList<Hashtable<String, String>>) request
//					.getAttribute("pageErrMsg");
//
//	}
	
	public static Object getPageErrorMessage(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		if (request.getAttribute("pageErrMsg") == null)
			return null;
		else
			return request.getAttribute("pageErrMsg");

	}

//	public static ArrayList setPageErrorMessage(HttpServletRequest request,
//			HttpServletResponse response) throws Exception {
//		if (request.getAttribute("pageErrMsg") == null)
//			return null;
//		else
//			return (ArrayList<Hashtable<String, String>>) request
//					.getAttribute("pageErrMsg");
//
//	}

	/**
	 * when you are saving a entity
	 * 
	 * @param request
	 * @param bean
	 */
	public static void setAuditInfo(HttpServletRequest request, IAuditEBean bean) {

		if (bean == null)
			return;
		//String user = getSessionInfo(request).getUserInfo().getUser_id();
//		String user = getSessionInfo(request).getUserInfo().getUser_id();
		String user = getSessionInfo(request).getUserInfo().getUser_id();
		bean.setCreated_by(user);
		// bean.setModified_by(user);
		bean.setCreated_on(new Date());
		// bean.setModified_on(new Date());
	}

	/**
	 * when you are updating a entity
	 * 
	 * @param request
	 * @param newbean
	 * @param oldbean
	 */
	public static void refheshAuditInfo(HttpServletRequest request,
			IAuditEBean newbean, IAuditEBean oldbean) {

		if (newbean == null || oldbean == null)
			return;

		//String user = getSessionInfo(request).getUserInfo().getUser_id();
//		String user = getSessionInfo(request).getUserInfo().getUser_id();
		String user = getSessionInfo(request).getUserInfo().getUser_id();
		newbean.setCreated_by(oldbean.getCreated_by());
		newbean.setModified_by(user);
		newbean.setCreated_on(oldbean.getCreated_on());
		newbean.setModified_on(new Date());
	}

	/**
	 * @deprecated
	 * used to display an ArrayList of specific format in default/first Grid.
	 * this ArrayList of specific format will be available from
	 * ModelUtil.prepareShowResult() method
	 * 
	 * @param request
	 * @param al
	 */
	public static void setShowPageGridData(HttpServletRequest request,
			ArrayList al) {

		request.setAttribute("showPageGridData", al);

	}

	/**@deprecated
	 * used to display an ArrayList of specific format in NON- default/NON-first
	 * Grid. this ArrayList of specific format will be available from
	 * ModelUtil.prepareShowResult() method
	 * 
	 * 
	 * 
	 * @param request
	 * @param al
	 * @param gridID
	 */
	public static void setShowPageGridData(HttpServletRequest request,
			ArrayList al, String gridID) {

		request.setAttribute(gridID, al);

	}
	public static void setShowPageGridData(HttpServletRequest request,String gridID,
			ArrayList al, String className) {

		ArrayList al2 = prepareShowResult(al, className);
		
		if(gridID==null)
		  request.setAttribute("showPageGridData", al2);
		else
		  request.setAttribute(gridID, al2);
		
		request.getSession().setAttribute("SYS_SHOW_PAGE_GRID_DATA_SEARCH_ORIGINAL", al2);
	}
	
	/**if your detail list is an Object[] or PersistanceBag then use this method.
	 * in case of  PersistanceBag setShowPageGridData(request,gridID,detailList.toArray(), String className);
	 * @param request
	 * @param gridID
	 * @param objArr
	 * @param className
	 */
	public static void setShowPageGridData(HttpServletRequest request,String gridID,
			Object[] objArr, String className) {

		
		ArrayList al2 = prepareShowResult(objArr, className);
		
		if(gridID==null)
		  request.setAttribute("showPageGridData", al2);
		else
		  request.setAttribute(gridID, al2);
		
		request.getSession().setAttribute("SYS_SHOW_PAGE_GRID_DATA_SEARCH_ORIGINAL", al2);
	}


	

	/**
	 * 
	 * This method is used to get an arrayList(al), which is used in the
	 * ControllerUtil.setShowPageGridData(request, al) method . This method is
	 * used to display that in JSP Grid.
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
	private static ArrayList<Hashtable<String, String>> prepareShowResult(
			Object[] objArr, String className) {

		ArrayList al = new ArrayList();
		for (int i = 0; i < objArr.length; i++) {
			al.add(objArr[i]);
		}
		return prepareShowResult(al, className);
	}

	/**
	 * This method is used to get an arrayList(al)which is used in the
	 * ControllerUtil.setShowPageGridData(request, al) method . This method is
	 * used to display that in JSP Grid.
	 * 
	 * @param ArrayList
	 *            of Object of a Class given in the second parameter
	 * @param className
	 * @return it will return a ArrayList of Hashtable which is required in the
	 *         Grid in the show page
	 */
	private static ArrayList<Hashtable<String, String>> prepareShowResult(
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
	
	/////////////////////////////
	public static void getShowPageGridData(HttpServletRequest request) {

		request.getAttribute("showPageGridData");

	}

	public static SessionInfo getSessionInfo(HttpServletRequest request) {
		if (request.getSession().getAttribute("sessionInfo") != null)
			return (model.util.SessionInfo) request.getSession().getAttribute(
					"sessionInfo");
		else
			return null;
	}

	public static void setSessionInfo(HttpServletRequest request,
			SessionInfo sessionInfo) {
		request.getSession().setAttribute("sessionInfo", sessionInfo);

	}

	public static void setLastForwardName(HttpServletRequest request,
			String lastForwardname) {
		request.getSession().setAttribute("lastForwardName", lastForwardname);

	}

	public static Object getLastForwardName(HttpServletRequest request,
			String lastForwardname) {
		return request.getSession().getAttribute("lastForwardName");

	}

	public static Object getPageName(HttpServletRequest request) {
		return request.getAttribute("pageName");
		// return request.getSession().getAttribute("pageName");

	}
	public static Object getPageName(ServletRequest request) {
		return request.getAttribute("pageName");
		// return request.getSession().getAttribute("pageName");

	}

	public static void setPageName(HttpServletRequest request, String pageName) {
		request.setAttribute("pageName", pageName);
		// request.getSession().setAttribute("pageName", pageName);

	}

	public static void setFileToDownload(File file, String fName,
			String emp_id, HttpServletRequest request) {

		String filename = "SER0000192#Name.doc";
		filename = emp_id + "#" + fName;
		// java.io.File file = new java.io.File("c:/epis3_upload/"+filename);

		if (!file.exists())
			return;

		byte[] bytes = null;
		try {
			java.io.FileInputStream is = new java.io.FileInputStream(file);
			bytes = new byte[(int) file.length()];
			// System.out.println("File length>"+file.length());

			is.read(bytes);
			is.close();
			// System.out.println("storing at "+filename);
			request.getSession().setAttribute(filename, bytes);
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}

	}
	
	public static void setPopupMessage(HttpServletRequest request,
			HttpServletResponse response,
			ArrayList<Hashtable<String, String>> messageList, String messageType)
			throws Exception {

		if (messageList != null && messageList.size() > 0) {
			ArrayList al = new ArrayList(messageList);
			request.getSession().setAttribute("POPUP_MESSAGE", al);
			if (messageType != null
					&& messageType.equals(POPUP_MESSAGE_SUCCESS)) {
				request.getSession().setAttribute("POPUP_MESSAGE_TYPE",
						POPUP_MESSAGE_SUCCESS);
			} else if (messageType != null
					&& messageType.equals(POPUP_MESSAGE_ERROR)) {
				request.getSession().setAttribute("POPUP_MESSAGE_TYPE",
						POPUP_MESSAGE_ERROR);
			} else if (messageType != null
					&& messageType.equals(POPUP_MESSAGE_INFO)) {
				request.getSession().setAttribute("POPUP_MESSAGE_TYPE",
						POPUP_MESSAGE_INFO);
			} else if (messageType != null
					&& messageType.equals(POPUP_MESSAGE_INFO_LEFT_ALIGN)) {
				request.getSession().setAttribute("POPUP_MESSAGE_TYPE",
						POPUP_MESSAGE_INFO_LEFT_ALIGN);
			}
			 else {
				throw new Exception("PopupMessageTypeNotDefinedException");
			}
		} else {
			throw new Exception("PopupMessageBlankException");
		}
		return;
	}

	/**
	 * This method is used to get a list of Object from a Object[] that contains
	 * Object as its element.
	 * 
	 * @param objects
	 * @param className
	 * @return
	 */
//	public static List getListOfObjectFromObjectArray(Object[] objects,
//			String className) {
//
//		Class cls = null;
//
//		try {
//			cls = Class.forName(className);
//		} catch (ClassNotFoundException e) {
//			e.printStackTrace();
//		}
//		cls.getClass();
//
//		ArrayList al = new ArrayList();
//		if (objects != null && objects.length > 0) {
//			for (int i = 0; i < objects.length; i++) {
//				al.add(cls.cast(objects[i]));
//			}
//			return al;
//		} else {
//			return null;
//		}
//	}
	/**
	 * This method is used to get a list from PersistanceBag(Refer EJB-3 Document. Point D.R. CASE-3)
	 * Exmple 1:
	 * MOdelUtil.getArrayListFromPersistanceBag(xxxEBeanOBJ.getDependents().toArray(),xxxdependentEBean..class.getName());
     * OR
     * Exmple 2:
	 * MOdelUtil.getArrayListFromPersistanceBag(xxxEBeanOBJ.getDependents(),xxxdependentEBean..class.getName());

	 * 
	 * 
	 * @param objects
	 * @param className
	 * @return
	 * @throws Exception 
	 */
	public static List getArrayListFromPersistanceBag(Object objects,
			String className) throws Exception{
		
		
		return ModelUtil.getArrayListFromPersistanceBag(objects, className);
		
//		Class cls = null;
//
//		try {
//			cls = Class.forName(className);
//		} catch (ClassNotFoundException e) {
//			e.printStackTrace();
//		}
//		cls.getClass();
//
//		ArrayList al = new ArrayList();
//		if (objects != null && objects.length > 0) {
//			for (int i = 0; i < objects.length; i++) {
//				al.add(cls.cast(objects[i]));
//			}
//			return al;
//		} else {
//			return null;
//		}
		
	}

	public static ArrayList adjustMultiEntryForMLOV(String lookupId,
			String[] attribNames, Class cls, HttpServletRequest request) {

		if (request.getParameter("txtFld_" + lookupId) != null) {

			ArrayList list = (ArrayList) request.getSession().getAttribute(
					"sesVer_" + lookupId);
			if (list == null)
				list = new ArrayList();
			String pks = (String) request.getSession().getAttribute(
					"PK_" + lookupId);

			// Delete old selected data from lookup
			String old_lov_data = (String) request.getSession().getAttribute(
					"txtFld_" + lookupId);
			if (old_lov_data != null && list.size() > 0) {
				java.lang.reflect.Method[] ma = list.get(0).getClass()
						.getMethods();
				ArrayList mlist = new ArrayList();
				for (int i = 0; i < attribNames.length; i++) {
					//System.out.println(attribNames[i]);
					for (int j = 0; j < ma.length; j++) {
						if (("get" + attribNames[i]).equalsIgnoreCase(ma[j]
								.getName())) {
							mlist.add(ma[j]);
						}
					}
				}
				try {
					String[] old_lov_data_ary = old_lov_data.split("[|]");
					for (int i = 0; i < old_lov_data_ary.length; i++) {
						String old_data = old_lov_data_ary[i];
						for (int j = 0; j < list.size(); j++) {
							Object ob = list.get(j);
							String data = ((java.lang.reflect.Method) mlist
									.get(0)).invoke(ob, (Object[])null).toString();
							for (int k = 1; k < mlist.size(); k++) {
								data = data
										+ ","
										+ ((java.lang.reflect.Method) mlist
												.get(k)).invoke(ob, (Object[])null);
							}
							if (old_data.equals(data))
								list.remove(j);
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			// Get method for PK
			ArrayList pk_mlist = getPKMethodList(pks.split("[,]"), cls);

			// Add or edit data from lookup
			String new_lov_data = request.getParameter("txtFld_" + lookupId);
			request.getSession().setAttribute("txtFld_" + lookupId,
					new_lov_data);
			String[] str = new_lov_data.split("[|]");
			for (int cnt = 1; cnt < str.length; cnt++) {
				String rec = str[cnt];
				Object dep = ModelUtil.getObjectFromObjecArrayOfString(
						strsplit(rec, "[,]"), attribNames, cls.getName());
				setAuditInfo(request, (IAuditEBean) dep);
				boolean edit = false;
				for (int i = 0; i < list.size(); i++) {
					Object ob = list.get(i);
					try {
						String lval = getPKValue(pk_mlist, ob);
						String dval = getPKValue(pk_mlist, dep);
						if (lval.equals(dval)) {
							list.set(i, dep);
							edit = true;
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				if (edit == false)
					list.add(dep);
			}

			request.getSession().setAttribute("sesVer_" + lookupId, list);
			request.setAttribute("sessVer_MLOV_ID", "sesVer_" + lookupId);
			return list;

		} else {
			request.setAttribute("sessVer_MLOV_ID", "sesVer_" + lookupId);
			return null;
		}
	}

	private static String[] strsplit(String str, String split) {
		str = str + "X";
		String stra[] = str.split(split);
		stra[stra.length - 1] = stra[stra.length - 1].substring(0,
				stra[stra.length - 1].length() - 1);
		return stra;
	}

	private static String getPKValue(ArrayList pk_mlist, Object ob) {

		String pk = "";
		try {
			for (int i = 0; i < pk_mlist.size(); i++) {
				Method m = (Method) pk_mlist.get(i);
				Object lval = m.invoke(ob, (Object[]) null);
				if (i == 0)
					pk = (String) lval;
				else
					pk = pk + "," + lval;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pk;
	}

	private static ArrayList getPKMethodList(String[] pkList, Class cls) {
		ArrayList pk_mlist = new ArrayList();
		Method[] methods = cls.getMethods();
		for (int i = 0; i < methods.length; i++) {
			for (int j = 0; j < pkList.length; j++) {
				if (("get" + pkList[j]).equalsIgnoreCase(methods[i].getName())) {
					pk_mlist.add(methods[i]);
				}
			}
		}
		return pk_mlist;
	}

	

	public static String setAjaxReturnData(HttpServletRequest request,
			HttpServletResponse response, String returnData) {

		response.setContentType("text/plain");
		response.setHeader("Cache-Control", "no-cache");
		request.setAttribute("AjaxData", returnData);
		return "ajaxReturn";
	}

	/** Methods for multiple entry form **/

	private static ArrayList getArrayListFromLinkedHashMap(LinkedHashMap lmap) {
		ArrayList list = new ArrayList();
		if (lmap == null) {
			return list;
		}
		Iterator iter = lmap.keySet().iterator();
		while (iter.hasNext()) {
			list.add(lmap.get(iter.next()));
		}
		return list;
	}

	private static LinkedHashMap getLinkedHashMapFromArrayList(List list) {

		LinkedHashMap lmap = new LinkedHashMap();
		if (list == null)
			return lmap;
		for (int i = 0; i < list.size(); i++) {
			String key = Long.toString(new Date().getTime()) + i;
			lmap.put(key, list.get(i));
		}
		return lmap;
	}
	public static boolean adjustMultiEntryForLookupClick(String multilookupId,
			String[] attribNames, Class cls, Object actn, String gridID,
			HttpServletRequest request) {

		LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
				"sesVer_" + multilookupId);
		if (lmap == null)
			lmap = new LinkedHashMap();
		String txtFld = request.getParameter("txtFld_" + multilookupId);
		if (txtFld == null) {
			request.setAttribute("sessVer_MLOV",
					getArrayListFromLinkedHashMap(lmap));
			return true;
		} else {
			//System.out.println(txtFld);
			String[] str = txtFld.split("[|]");
			for (int cnt = 1; cnt < str.length; cnt++) {
				String rec = str[cnt];
				Object dep = ModelUtil.getObjectFromObjecArrayOfString(
						strsplit(rec, "[,]"), attribNames, cls.getName());
				setAuditInfo(request, (IAuditEBean) dep);
				String key = Long.toString(new Date().getTime()) + cnt;
				lmap.put(key, dep);
			}
			
			ArrayList al = getArrayListFromLinkedHashMap(lmap);
			ControllerUtil.setShowPageGridData(request,gridID,getArrayListFromLinkedHashMap(lmap),cls.getName());
			
			request.getSession().setAttribute("sesVer_" + multilookupId, lmap);
			request.getSession().setAttribute("ActionClass", actn);
			return false;
		}

	}
	/**
	 * call this method before returning forward name from action method. if you
	 * call this method then the page will open in NON-Editable Mode
	 * 
	 * @param request
	 */
	public static void enableViewMode(HttpServletRequest request) {
		request.setAttribute("_PAGE_VIEW_MODE_ENABLED", "true");
	}
	
	public static void disableViewMode(HttpServletRequest request) {
		request.setAttribute("_PAGE_VIEW_MODE_ENABLED", "false");
	}

	// AB MultiEntry START

	public static void multiEntryClean(HttpServletRequest request) {

		HttpSession session = request.getSession();
		Enumeration senum = session.getAttributeNames();
		while (senum.hasMoreElements()) {
			String key = (String) senum.nextElement();
			if (key.startsWith("_SYS_MULTI_ENTRY_"))
				session.removeAttribute(key);
		}
	}

	private static void multiEntryAddEdit(Object actn, Object dep,
			String gridID, HttpServletRequest request,
			String detailPartBeanClassName, String dOFdFieldName) {
		
		
		if(((IAuditEBean)dep).getCreated_on()!=null)
			refheshAuditInfo(request, (IAuditEBean) dep, (IAuditEBean) dep);
		else
		   setAuditInfo(request, (IAuditEBean) dep);

		LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridID);
		ArrayList tmpLst = ControllerUtil.getArrayListFromLinkedHashMap(lmap);

		if (lmap == null)
			lmap = new LinkedHashMap();
		String rowid = request
				.getParameter("_SYS_MULTI_ENTRY_HIDDEN_" + gridID);
		if (rowid == null || rowid.length() == 0 || rowid.equals("null"))
			rowid = Long.toString(new Date().getTime());

		// TO PUT D-OF-D List in Detail Object:START
		if (dOFdFieldName != null && detailPartBeanClassName != null) {
			Class detailCls = null;

			try {
				detailCls = Class.forName(detailPartBeanClassName);
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}

			Method[] methods = detailCls.getMethods();
			Method geterMethod = null;
			Method seterMethod = null;
			for (int i = 0; i < methods.length; i++) {
				if (("get" + dOFdFieldName).equalsIgnoreCase(methods[i]
						.getName()))
					geterMethod = methods[i];
				else if (("set" + dOFdFieldName).equalsIgnoreCase(methods[i]
						.getName()))
					seterMethod = methods[i];
			}

			try {
				Object obx = lmap.get(rowid);
				if(obx!=null){
					ArrayList al = (ArrayList) geterMethod.invoke(
							detailCls.cast(lmap.get(rowid)), new Object[]{});//null deleted - Sid:)
	
					Object ob = seterMethod.invoke(detailCls.cast(dep), al);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		// TO PUT D-OF-D List in Detail Object:END
		lmap.put(rowid, dep);
		//System.out.println(dep.getClass().getName());
		ControllerUtil.setShowPageGridData(request,gridID,getArrayListFromLinkedHashMap(lmap), dep.getClass().getName());

		request.getSession().setAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridID, lmap);
		request.getSession().setAttribute(
				"_SYS_MULTI_ENTRY_ACTION_CLASS_" + gridID, actn);

	}
	
	
	/**
	 * @param actn
	 *            Action Object
	 * @param dep
	 *            field inside Action Object that represent the Row Data in
	 *            Multi entry Grid
	 * @param gridID
	 *            Grid Id
	 * @param request
	 *            Request Object
	 * @param detailPartBeanClassName
	 *            :Bean Class Name That represents Detail in String
	 * @param dOFdFieldName
	 *            :Field name inside Detail Bean Class that holds Detail Of
	 *            Detail String
	 * 
	 *            NOTE: when using this method for Detail Of Detail Entry put
	 *            null in detailPartBeanClassName and dOFdFieldName
	 *            
	 *  @param otherGridIds: other Grid Ids .if nothing then put null         
	 *   
	 *  @param  otherEbeanClassName class name of other EBeans.if nothing then put null           
	 *            
	 */
	public static void multiEntryAddEdit(Object actn, Object dep,
			String gridID, HttpServletRequest request,
			String detailPartBeanClassName, String dOFdFieldName,String[] otherGridIds,String[] otherEbeanClassName) throws Exception {
		
		
		multiEntryAddEdit(actn,dep,gridID,request,
				detailPartBeanClassName,dOFdFieldName);
		
		if(otherGridIds!=null && otherEbeanClassName!=null){
			
			if(otherGridIds.length != otherEbeanClassName.length)
				throw new Exception("Mismatching array size at calling of ControllerUtil.multiEntryAddEdit() method");
			

			
		
			for(int i=0;i<otherGridIds.length;i++){
					LinkedHashMap lmap = 
						(LinkedHashMap) request.getSession().getAttribute(
					"_SYS_MULTI_ENTRY_DETAIL_LIST_" + otherGridIds[i]);
			
			ControllerUtil.setShowPageGridData(request,otherGridIds[i],
						getArrayListFromLinkedHashMap(lmap), otherEbeanClassName[i]);
			}
		}
	    // ABCD:START 
		request.getSession().setAttribute("_SYS_MULTI_ENTRY_ROW_ID_" + gridID, null);
	   // ABCD:END 
	}
	
	public static void multiEntryRefreshData(HttpServletRequest request,
			String[] gridIds,String[] ebeanClassName) throws Exception {
		
		
		if(gridIds!=null && ebeanClassName!=null){
			
			if(gridIds.length != ebeanClassName.length)
				throw new Exception("Mismatching array size at calling of ControllerUtil.multiEntryRefreshData()");
			

			
		
			for(int i=0;i<gridIds.length;i++){
					LinkedHashMap lmap = 
						(LinkedHashMap) request.getSession().getAttribute(
					"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridIds[i]);
			
			ControllerUtil.setShowPageGridData(request,gridIds[i],
						getArrayListFromLinkedHashMap(lmap), ebeanClassName[i]);
			}
		}
	
	}

	/**
	 * @param actn
	 *            Action Object
	 * @param dep
	 *            field inside Action Object that represent the Row Data in
	 *            Multi entry Grid
	 * @param gridID
	 *            Grid Id
	 * @param request
	 *            Request Object
	 * @param request
	 *            Request Object
	 * @param request
	 *            Request Object
	 */
	public static void multiEntryGet(Object actn, Object dep, String gridID,
			String headerBeanName, String detailBeanName,
			HttpServletRequest request) {
        
	    dep=null; //------- Modification By Subhajit Basak: Dated:26/07/2012--------------------
		setAuditInfo(request, (IAuditEBean) dep);
		
		
		//------- Modification By Subhajit Basak: Dated:26/07/2012 ------------------------------------------------------------------
		//Reason: In previous case form value was not submitted so while editing header no change reflection was showing
		//---------------------------------------------------------------------------------------------------------------------------	
				
//		Object prev = request.getSession().getAttribute(
//				"_SYS_MULTI_ENTRY_ACTION_CLASS_" + gridID);
		//---------------------------------------- END ------------------------------------------------------------------------------	
		
		LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridID);
		if (lmap == null)
			lmap = new LinkedHashMap();
		String rowid = request.getParameter("lpk");
		dep = lmap.get(rowid);
		
//---------------- Below Code was previously Comment Cut By Anjan Da CommentDoneby:Subhajit Date:26.07.2012 ---------------------------
		
//		ArrayList al = ModelUtil.prepareShowResult(
//				getArrayListFromLinkedHashMap(lmap), dep.getClass().getName());
//		ControllerUtil.setShowPageGridData(request, al, gridID);

//------------------ END ----------------------------------------------------------
		
		ControllerUtil.setShowPageGridData(request,gridID,getArrayListFromLinkedHashMap(lmap),dep.getClass().getName());
		
		Method[] methods = actn.getClass().getMethods();
		
		//------- Modification By Subhajit Basak: Dated:26/07/2012 ------------------------------------------------------------------
		//Reason: In previous case form value was not submitted so while editing header no change reflection was showing
		//---------------------------------------------------------------------------------------------------------------------------	
//		Method mGetBean = null;
//		Method mSetBean = null;
		//---------------------------------------- END ------------------------------------------------------------------------------
		
		Method mSetDep = null;
		for (int i = 0; i < methods.length; i++) {
			
			//------- Modification By Subhajit Basak: Dated:26/07/2012 --------------------------------------------------------------
			//Reason: In previous case form value was not submitted so while editing header no change reflection was showing
			//-----------------------------------------------------------------------------------------------------------------------				
//			if (("get" + headerBeanName).equalsIgnoreCase(methods[i].getName()))
//				mGetBean = methods[i];
//			if (("set" + headerBeanName).equalsIgnoreCase(methods[i].getName()))
//				mSetBean = methods[i];
			//---------------------------------------- END ---------------------------------------------------------------------------
			
			if (("set" + detailBeanName).equalsIgnoreCase(methods[i].getName()))
				mSetDep = methods[i];
		}
		try {
			
			//------- Modification By Subhajit Basak: Dated:26/07/2012 --------------------------------------------------------------
			//Reason: In previous case form value was not submitted so while editing header no change reflection was showing
			//-----------------------------------------------------------------------------------------------------------------------		
//			Object bean = mGetBean.invoke(null, (Object[]) null);
//			mSetBean.invoke(actn, bean);
			
			//---------------------------------------- END ------------------------------------------------------------------------------
			
			mSetDep.invoke(actn, dep);
		} catch (Exception e) {
			e.printStackTrace();
		}
		request.getSession().setAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridID, lmap);
	       request.getSession().setAttribute(
			"_SYS_MULTI_ENTRY_ACTION_CLASS_" + gridID, actn);
	       
//---------------- Below Code was previously Comment Cut By Anjan Da CommentDoneby:Subhajit Date:26.07.2012 ---------------------------	       
//		request.setAttribute("_SYS_MULTI_ENTRY_ROW_ID_" + gridID, rowid);// blocked by Anjan Da
//----------------------------------------------------- END ----------------------------------------------------------	       
		request.getSession().setAttribute("_SYS_MULTI_ENTRY_ROW_ID_" + gridID, rowid);
	}

	public static ArrayList multiEntryCollectAll(String gridId,
			HttpServletRequest request) {

		LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridId);
		return ControllerUtil.getArrayListFromLinkedHashMap(lmap);
	}

	public static void multiEntryArrangeAll(String gridID,
			HttpServletRequest request, Object ob, Object actn) {
		LinkedHashMap lmap = getLinkedHashMapFromArrayList((ArrayList) ob);
		request.getSession().setAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridID, lmap);
		request.getSession().setAttribute(
				"_SYS_MULTI_ENTRY_ACTION_CLASS_" + gridID, actn);
	}

	public static void multiEntryDelete(Object actn, Class dep, String gridID,
			String beanm, HttpServletRequest request) {

		//------- Modification By Subhajit Basak: Dated:26/07/2012 ------------------------------------------------------------------
	    //Reason: In previous case form value was not submitted so while editing header no change reflection was showing
		//---------------------------------------------------------------------------------------------------------------------------	
										
//		Object prev = request.getSession().getAttribute(
//				"_SYS_MULTI_ENTRY_ACTION_CLASS_" + gridID);
		//---------------------------------------- END ------------------------------------------------------------------------------
		
		LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridID);
		if (lmap == null)
			lmap = new LinkedHashMap();
		String rowid = request.getParameter("lpk");
		lmap.remove(rowid);

//---------------- Below Code was previously Comment Cut By Anjan Da CommentDoneby:Subhajit Date:26.07.2012 ---------------------------
//		ArrayList al = ModelUtil.prepareShowResult(
//				getArrayListFromLinkedHashMap(lmap), dep.getName());
//		ControllerUtil.setShowPageGridData(request, al, gridID);
//-------------------------------------------- END ------------------------------------------------------------------------------------		
		
		ControllerUtil.setShowPageGridData(request,gridID,getArrayListFromLinkedHashMap(lmap),dep.getName());
		
		//------- Modification By Subhajit Basak: Dated:26/07/2012 ------------------------------------------------------------------
	    //Reason: In previous case form value was not submitted so while editing header no change reflection was showing
		//---------------------------------------------------------------------------------------------------------------------------		
//		Method[] methods = actn.getClass().getMethods();
//		Method mGetBean = null;
//		Method mSetBean = null;
//		for (int i = 0; i < methods.length; i++) {
//			if (("get" + beanm).equalsIgnoreCase(methods[i].getName()))
//				mGetBean = methods[i];
//			if (("set" + beanm).equalsIgnoreCase(methods[i].getName()))
//				mSetBean = methods[i];
//		}
//		try {
//			Object bean = mGetBean.invoke(prev, (Object[]) null);
//			mSetBean.invoke(actn, bean);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		//---------------------------------------- END ------------------------------------------------------------------------------		
		request.getSession().setAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridID, lmap);
		request.getSession().setAttribute(
				"_SYS_MULTI_ENTRY_ACTION_CLASS_" + gridID, actn);
	}

	public static String multiEntrySetForward(HttpServletRequest request,
			String fname) {

		request.getSession().setAttribute("_SYS_MULTI_ENTRY_FORWARD_NAME",
				fname);
		return fname;
	}

	public static String multiEntryGetForward(HttpServletRequest request) {

		return (String) request.getSession().getAttribute(
				"_SYS_MULTI_ENTRY_FORWARD_NAME");
	}

	public static Object multiEntryOpenDofD(HttpServletRequest request,
			String headerClassname, Object headerBeanInstance,
			Object actionObject, String parentGridID, String childGridID) {

		Object prev=request.getSession().getAttribute(
				"_SYS_MULTI_ENTRY_ACTION_CLASS_" + parentGridID);
		
		request.getSession().setAttribute(
				"_SYS_MULTI_ENTRY_ACTION_CLASS_PARENT_" + parentGridID,
				request.getSession().getAttribute(
						"_SYS_MULTI_ENTRY_ACTION_CLASS_" + parentGridID));

		String ss = request.getParameter("lpk");
		request.getSession().setAttribute(
				"_SYS_MULTI_ENTRY_DOFD_PARENT_PK_" + parentGridID, ss);

		LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_" + parentGridID);

		request.getSession().setAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_PARENT_" + parentGridID, lmap);

		Object obj = lmap.get(request.getParameter("lpk"));

		Class cls = null;

		try {
			cls = Class.forName(headerClassname);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		cls.cast(headerBeanInstance);

		Object ob = lmap.get(request.getParameter("lpk"));

		if (ob != null)
			headerBeanInstance = cls
					.cast(lmap.get(request.getParameter("lpk")));
		request.getSession().setAttribute(
				"_SYS_MULTI_ENTRY_ACTION_CLASS_" + parentGridID, actionObject);

		return headerBeanInstance;
	}

	public static void multiEntryCloseDofD(String parentGridId,
			String childGridId, String parentBeanClassName,
			String childBeanClassName, String parentAttributeThatHoldChild,
			HttpServletRequest request) {

		Object bean = null;

		LinkedHashMap dMap = (LinkedHashMap) request.getSession().getAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_PARENT_" + parentGridId);

		String ss = (String) request.getSession().getAttribute(
				"_SYS_MULTI_ENTRY_DOFD_PARENT_PK_" + parentGridId);

		Class cls = null;

		try {
			cls = Class.forName(parentBeanClassName);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		bean = cls.cast(dMap.get(ss));

		LinkedHashMap dOfDMap = (LinkedHashMap) request.getSession()
				.getAttribute("_SYS_MULTI_ENTRY_DETAIL_LIST_" + childGridId);

		List lst = ControllerUtil.getArrayListFromLinkedHashMap(dOfDMap);
		ArrayList newLst = new ArrayList();

		try {
			cls = Class.forName(childBeanClassName);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		for (int i = 0; lst != null && i < lst.size(); i++) {
			newLst.add(cls.cast(lst.get(i)));
		}

		Method[] methods = bean.getClass().getMethods();
		for (int i = 0; i < methods.length; i++) {
			Method method = methods[i];
			if (method.getName().equalsIgnoreCase(
					"set" + parentAttributeThatHoldChild)) {
				try {
					method.invoke(bean, newLst);

				} catch (Exception e) {
					e.printStackTrace();
				}
			}

		}

		// .... set child list in bean
		dMap.put(
				request.getSession().getAttribute(
						"_SYS_MULTI_ENTRY_DOFD_PARENT_PK_" + parentGridId),
				bean);

		request.getSession().setAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_" + parentGridId, dMap);

		request.getSession()
				.setAttribute(
						"_SYS_MULTI_ENTRY_ACTION_CLASS_" + parentGridId,
						request.getSession().getAttribute(
								"_SYS_MULTI_ENTRY_ACTION_CLASS_PARENT_"
										+ parentGridId));

		request.getSession().setAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_" + childGridId, null);
	}

	public static Object multiEntryGatherDofD(String parentGridId,
			HttpServletRequest request) {

		LinkedHashMap xMap = (LinkedHashMap) request.getSession().getAttribute(
				"_SYS_MULTI_ENTRY_DETAIL_LIST_" + parentGridId);

		//------- Modification By Subhajit Basak: Dated:26/07/2012 ------------------------------------------------------------------
	    //Reason: In previous case form value was not submitted so while editing header no change reflection was showing(Previous code)
		//---------------------------------------------------------------------------------------------------------------------------	
		// GrandParentActionClass
//		Object ob = request.getSession().getAttribute(
//				"_SYS_MULTI_ENTRY_ACTION_CLASS_PARENT_" + parentGridId);]
		//-------------------------------------------- END -------------------------------------------------------------------------------------	

		//------- Added By Subhajit Basak: Dated:26/07/2012 -----------------------------------------------------------------------------
	    //Reason: In previous case form value was not submitted so while editing header no change reflection was showing
		//--------------------------------------------------------------------------------------------------------------------------------------	
		Object ob=request.getSession().getAttribute("_CHANGE_STATE_ACTION_HEADER_BEAN");
		// classEBean object with subjectEBean
		//-------------------------------------------- END -------------------------------------------------------------------------------------
		
		ArrayList al_a = ControllerUtil.getArrayListFromLinkedHashMap(xMap);
		return new Object[] { ob, al_a };

	}

	public static boolean multiEntryIsGridEntryFound(HttpServletRequest request,
			String[] gridIds) {
		
		boolean entryFound=false;
		
		for(int i=0;i<gridIds.length;i++){
			
			LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
					"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridIds[i]);
			ArrayList tmpLst = ControllerUtil.getArrayListFromLinkedHashMap(lmap);
			if(tmpLst!=null && tmpLst.size()>0){
				entryFound=true;
				break;
			}
		}
		return entryFound;
	}
	
	// AB MultiEntry END
	
	
	/*
	 * *********************** SUBHAJIT BASAK:METHOD:ADDITION START***************************************
	 * **********REASON: FOUND BY ME TO CHECK SOMETHING DEPENDING ON SPECIFIC VALUE OF A GRID FIELD*******
	 * ********** IT RETURNS TRUE IF ANY VALUE FOUND IN THE GRID OF THAT SPECIFIC FIELD ******************
	 * ***************************************************************************************************	
	 */
		public static boolean multiEntryIsGridSpecificFieldEntryFound(HttpServletRequest request,
				String gridId,String field) {
			
			boolean entryFound=false;
			
				Object ob=null;	
				Method m = null;
				Object ret = null;
			
				LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
						"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridId);
				ArrayList tmpLst = ControllerUtil.getArrayListFromLinkedHashMap(lmap);
				for(int i=0;tmpLst!=null && i<tmpLst.size();i++)
				{
					Class cls = tmpLst.get(i).getClass();
				    ob =tmpLst.get(i);
					Field fieldlist[] = cls.getDeclaredFields();
					String[] getterMethodNames = generateGatterMethodNames(fieldlist);
					
					if (getterMethodNames == null || getterMethodNames.length <= 0)
						return false;
					
					for (int j = 0; j < getterMethodNames.length; j++) 
					{
						try {
							m = cls.getMethod(getterMethodNames[j], new Class[] {});
							// System.out.println("method name="+m.getName()+"For "+z);
						} catch (SecurityException e) {
							e.printStackTrace();
						} catch (NoSuchMethodException e) {
							e.printStackTrace();
						}
						
						if(m.getName().equalsIgnoreCase(
								"get" + field))
						{
							
								try {
									ret = m.invoke(ob, new Object[] {});
								} catch (IllegalArgumentException e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								} catch (IllegalAccessException e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								} catch (InvocationTargetException e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								}
							if(ret==null)
							{
								entryFound=false;
							}else if(ret.toString().length()>0)
							{
								entryFound=true;
								break;
								
							}
							
							
							  
						}//  if inside for		
					}//inner for
					
				} //outer for ends
			
			return entryFound;
		}// methods ends
		
		/*
		 * *********************** SUBHAJIT BASAK:ADDITION ENDS**********************************************
		 * ***************************************************************************************************	
		 */	
		
		/*
		 * *********************** SUBHAJIT BASAK:METHOD:ADDITION START***************************************
		 * **********REASON: FOUND BY ME TO COLLECT ENTRIES OF SPECIFIC FIELD OF A GRID *******
		 * ********** IT RETURNS TRUE IF ANY VALUE FOUND IN THE GRID OF THAT SPECIFIC FIELD ******************
		 * ***************************************************************************************************	
		 */
		public static Object collectMultiGridSpecificFieldEntry(HttpServletRequest request,
				String gridId,String field) {
			
			
			
				Object ob=null;	
				Method m = null;
				Object ret = null;
			
				LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
						"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridId);
				ArrayList tmpLst = ControllerUtil.getArrayListFromLinkedHashMap(lmap);
				ArrayList resultset = new ArrayList();
				for(int i=0;tmpLst!=null && i<tmpLst.size();i++)
				{
					Class cls = tmpLst.get(i).getClass();
				    ob =tmpLst.get(i);
					Field fieldlist[] = cls.getDeclaredFields();
					String[] getterMethodNames = generateGatterMethodNames(fieldlist);
					
					if (getterMethodNames == null || getterMethodNames.length <= 0)
						return false;
					
					for (int j = 0; j < getterMethodNames.length; j++) 
					{
						try {
							m = cls.getMethod(getterMethodNames[j], new Class[] {});
							// System.out.println("method name="+m.getName()+"For "+z);
						} catch (SecurityException e) {
							e.printStackTrace();
						} catch (NoSuchMethodException e) {
							e.printStackTrace();
						}
						
						if(m.getName().equalsIgnoreCase(
								"get" + field))
						{
							
								try {
									ret = m.invoke(ob, new Object[] {});
								} catch (IllegalArgumentException e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								} catch (IllegalAccessException e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								} catch (InvocationTargetException e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								}
							
								resultset.add(ret);
							
							  
						}//  if inside for		
					}//inner for
					
				} //outer for ends
			
			return resultset;
		}// methods ends
		
	/*
	 * *********************** SUBHAJIT BASAK:ADDITION ENDS**********************************************
	 * ***************************************************************************************************	
	 */	
		/*
		 * *********************** SUBHAJIT BASAK:METHOD:ADDITION START***************************************
		 * *********************** REASON: LOOKUP UTILITY FOR PAGINATION *************************************
		 * *********************** PURPOSE: TO BRING PREVIOUS AND NEXT LINK UTILITY **************************
		 * ***************************************************************************************************	
		 */
		public static String[] lookupPaginationParam(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception{
			Object index=request.getParameter("indexs");
			System.out.println("index :"+index);
			if(index==null)
			{
				//index="1";Commented by Soumita on 24-04-2015 for the 1st record was not displaying in the LOV
				index="0";//Added by Soumita on 24-04-2015 to indicate to the 1st index
			}
			Object searchfld=request.getParameter("searchFld");
			Object searchCond=request.getParameter("searchCond");
			Object searchVal=request.getParameter("searchVal");
			if(searchfld==null)
			{
				searchfld="";
			}
			if(searchCond==null)
			{
				searchCond="";
			}
			if(searchCond.equals("i")){
					if(searchVal==null)
					{
						searchVal="%%";
					}else searchVal="%"+searchVal+"%";
			}
			else if(searchCond.equals("s"))
			{
				if(searchVal==null)
				{
					searchVal=" %";
				}else searchVal=searchVal+"%";
			}else searchVal="%%";
			
			return new String[]{index.toString(),searchfld.toString(),searchVal.toString()};
		}
		
		/*
		 * *********************** SUBHAJIT BASAK:ADDITION ENDS**********************************************
		 * ***************************************************************************************************	
		 */	

	public static void setActiveTag(HttpServletRequest request, String tabIndex) {

		request.setAttribute("SYS_TAB_ACTIVE_TAB", tabIndex);
	}
	
	
	public static final String NAM_USER_CANCLED_LOGIN_OPERATION="CANCLED";
	public static final String NAM_USER_NOT_REGISTERED_IN_EPIS_PS="NOTREGISTERED";
	public static final String NAM_USER_ALL_OK="VALID";
	
	
	public static boolean isValidNamUser(HttpServletRequest request) {
		String nam_user = (String)request.getSession().getAttribute("_SYS_NAM_USER");
		if(nam_user!=null && nam_user.equals(NAM_USER_ALL_OK))
		   return true;
		else
		  return false;
	}
	
	public static boolean isEPIS_VOC_RegistrationRequired(HttpServletRequest request) {
		String nam_user = (String)request.getSession().getAttribute("_SYS_NAM_USER");
		if(nam_user!=null && nam_user.equals(NAM_USER_NOT_REGISTERED_IN_EPIS_PS))
		   return true;
		else
		  return false;
	}
	public static void clearAllNamSessionMessage(HttpServletRequest request) {
		request.getSession().setAttribute("_SYS_NAM_USER",null);
	}
    /**
     * use setNamUserValidity(HttpServletRequest request,String status) insted
     * @param request
     * @param isvalid
     */
	@Deprecated 
    public static void setNamUserValidity(HttpServletRequest request,boolean isvalid) {
    	
    	if(true)
    	 request.getSession().setAttribute("_SYS_NAM_USER", NAM_USER_ALL_OK);
    	else
    	 request.getSession().setAttribute("_SYS_NAM_USER",NAM_USER_CANCLED_LOGIN_OPERATION);
	}
    
    public static void setNamUserValidity(HttpServletRequest request,String status) {
    	 //request.getSession().setAttribute("NAM_USER", "VALID");
    	request.getSession().setAttribute("_SYS_NAM_USER", status);

	}
	

// KB WORK : START
	// ************************************************************************************************
	// public static void adjustMultiEntryForOkClick(String multilookupId,
	// Object actn, Object dep, String gridID, HttpServletRequest request) {
	//
	// setAuditInfo(request, (IAuditEBean) dep);
	// LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
	// "sesVer_" + multilookupId);
	// if (lmap == null)
	// lmap = new LinkedHashMap();
	// String rowid = request.getParameter(multilookupId);
	// if (rowid == null || rowid.length() == 0 || rowid.equals("null"))
	// rowid = Long.toString(new Date().getTime());
	// lmap.put(rowid, dep);
	// ArrayList al = ModelUtil.prepareShowResult(
	// getArrayListFromLinkedHashMap(lmap), dep.getClass().getName());
	// ControllerUtil.setShowPageGridData(request, al, gridID);
	// request.getSession().setAttribute("sesVer_" + multilookupId, lmap);
	// request.getSession().setAttribute("ActionClass", actn);
	// }
	// ************************************************************************************************
	// public static void adjustMultiEntryForGridClick(String multilookupId,
	// Object actn, Object dep, String gridID, String beanm, String depm,
	// HttpServletRequest request) {
	//
	// setAuditInfo(request, (IAuditEBean) dep);
	// Object prev = request.getSession().getAttribute("ActionClass");
	// LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
	// "sesVer_" + multilookupId);
	// if (lmap == null)
	// lmap = new LinkedHashMap();
	// String rowid = request.getParameter("lpk");
	// dep = lmap.get(rowid);
	// ArrayList al = ModelUtil.prepareShowResult(
	// getArrayListFromLinkedHashMap(lmap), dep.getClass().getName());
	// ControllerUtil.setShowPageGridData(request, al, gridID);
	// Method[] methods = actn.getClass().getMethods();
	// Method mGetBean = null;
	// Method mSetBean = null;
	// Method mSetDep = null;
	// for (int i = 0; i < methods.length; i++) {
	// if (("get" + beanm).equalsIgnoreCase(methods[i].getName()))
	// mGetBean = methods[i];
	// if (("set" + beanm).equalsIgnoreCase(methods[i].getName()))
	// mSetBean = methods[i];
	// if (("set" + depm).equalsIgnoreCase(methods[i].getName()))
	// mSetDep = methods[i];
	// }
	// try {
	// Object bean = mGetBean.invoke(prev, (Object[]) null);
	// mSetBean.invoke(actn, bean);
	// mSetDep.invoke(actn, dep);
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	// request.getSession().setAttribute("sesVer_" + multilookupId, lmap);
	// request.getSession().setAttribute("ActionClass", actn);
	// request.setAttribute(multilookupId, rowid);
	// }
	// ************************************************************************************************
	// public static void adjustMultiEntryForGridDeleteClick(String
	// multilookupId,
	// Object actn, Class dep, String gridID, String beanm,
	// HttpServletRequest request) {
	//
	// Object prev = request.getSession().getAttribute("ActionClass");
	// LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
	// "sesVer_" + multilookupId);
	// if (lmap == null)
	// lmap = new LinkedHashMap();
	// String rowid = request.getParameter("lpk");
	// lmap.remove(rowid);
	// ArrayList al = ModelUtil.prepareShowResult(
	// getArrayListFromLinkedHashMap(lmap), dep.getName());
	// ControllerUtil.setShowPageGridData(request, al, gridID);
	// Method[] methods = actn.getClass().getMethods();
	// Method mGetBean = null;
	// Method mSetBean = null;
	// for (int i = 0; i < methods.length; i++) {
	// if (("get" + beanm).equalsIgnoreCase(methods[i].getName()))
	// mGetBean = methods[i];
	// if (("set" + beanm).equalsIgnoreCase(methods[i].getName()))
	// mSetBean = methods[i];
	// }
	// try {
	// Object bean = mGetBean.invoke(prev, (Object[]) null);
	// mSetBean.invoke(actn, bean);
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	// request.getSession().setAttribute("sesVer_" + multilookupId, lmap);
	// request.getSession().setAttribute("ActionClass", actn);
	// }
	// ************************************************************************************************	
	// public static ArrayList adjustMultiEntryForOk(String multilookupId,
	// Object bean, Object dep, String[] pkList, HttpServletRequest request) {
	//
	// setAuditInfo(request, (IAuditEBean) dep);
	//
	// ArrayList list = (ArrayList) request.getSession().getAttribute(
	// "sesVer_" + multilookupId);
	// if (list == null)
	// list = new ArrayList();
	//
	// // Get method for PK
	// ArrayList pk_mlist = getPKMethodList(pkList, dep.getClass());
	//
	// // Add or edit data
	// boolean edit = false;
	// for (int i = 0; i < list.size(); i++) {
	// Object ob = list.get(i);
	// try {
	// String lval = getPKValue(pk_mlist, ob);
	// String dval = getPKValue(pk_mlist, dep);
	// if (lval.equals(dval)) {
	// list.set(i, dep);
	// edit = true;
	// }
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	// }
	// if (edit == false)
	// list.add(dep);
	//
	// request.getSession().setAttribute("sesVer_" + multilookupId, list);
	// request.getSession().setAttribute("ActionEBean", bean);
	// return list;
	// }
	// ************************************************************************************************
	// public static Object editMultiEntry(String lookupId, String[] pkList,
	// String dependent, Class cls, String gridID,
	// HttpServletRequest request) {
	//
	// Method[] methods = null;
	//
	// // Get methods for PK
	// methods = cls.getMethods();
	// String pkm = "get" + pkList[0];
	// Method mPK = null;
	// for (int i = 0; i < methods.length; i++) {
	// if (pkm.equalsIgnoreCase(methods[i].getName())) {
	// mPK = methods[i];
	// }
	// }
	//
	// // Get methods for dependent
	// String dpm = "set" + dependent;
	// Method mDP = null;
	// Object bean = request.getSession().getAttribute("ActionEBean");
	// methods = bean.getClass().getMethods();
	// for (int i = 0; i < methods.length; i++) {
	// if (dpm.equalsIgnoreCase(methods[i].getName())) {
	// mDP = methods[i];
	// }
	// }
	//
	// // Fill dependent array list from data list
	// ArrayList list = (ArrayList) request.getSession().getAttribute(
	// "sesVer_" + lookupId);
	// try {
	// for (int i = 0; i < list.size(); i++) {
	// Object ob = list.get(i);
	// Object lval = mPK.invoke(ob, (Object[]) null);
	// Object pval = request.getParameter("pk");
	// if (lval.equals(pval)) {
	// ArrayList dlist = new ArrayList();
	// dlist.add(ob);
	// mDP.invoke(bean, dlist);
	// System.out.println(bean);
	// }
	// }
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	// ArrayList pslist = ModelUtil.prepareShowResult(list, cls.getName());
	// ControllerUtil.setShowPageGridData(request, pslist, gridID);
	// return request.getSession().getAttribute("ActionEBean");
	// }
	// ************************************************************************************************
	// public static Object deleteMultiEntry(String lookupId, String[] pkList,
	// Class cls, String gridID, HttpServletRequest request) {
	//
	// ArrayList list = (ArrayList) request.getSession().getAttribute(
	// "sesVer_" + lookupId);
	//
	// // Get method for PK
	// ArrayList pk_mlist = getPKMethodList(pkList, cls);
	// for (int i = 0; i < list.size(); i++) {
	// Object ob = list.get(i);
	// try {
	// Object lval = getPKValue(pk_mlist, ob);
	// if (lval.equals(request.getParameter("pk"))) {
	// list.remove(i);
	// }
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	// }
	// ArrayList al = ModelUtil.prepareShowResult(list, cls.getName());
	// ControllerUtil.setShowPageGridData(request, al, gridID);
	// return request.getSession().getAttribute("ActionEBean");
	// }
	// ************************************************************************************************
	// public static String setParentForMultiEntry(HttpServletRequest request,
	// Object actn, Class cls, String lookup, String gridID, String beanm) {
	//
	// Object prev = request.getSession().getAttribute("ActionClass");
	// Method[] methods = actn.getClass().getMethods();
	// Method mGetBean = null;
	// Method mSetBean = null;
	// for (int i = 0; i < methods.length; i++) {
	// if (("get" + beanm).equalsIgnoreCase(methods[i].getName()))
	// mGetBean = methods[i];
	// if (("set" + beanm).equalsIgnoreCase(methods[i].getName()))
	// mSetBean = methods[i];
	// }
	// try {
	// Object bean = mGetBean.invoke(prev, (Object[]) null);
	// mSetBean.invoke(actn, bean);
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	//
	// LinkedHashMap llist = (LinkedHashMap) request.getSession()
	// .getAttribute("sesVer_" + lookup);
	// ArrayList al = ModelUtil.prepareShowResult(
	// ControllerUtil.getArrayListFromLinkedHashMap(llist),
	// cls.getName());
	// ControllerUtil.setShowPageGridData(request, al, gridID);
	// return (String) request.getSession().getAttribute("ForwardName");
	//
	// }
	// ************************************************************************************************
	// public static void cleanupMultiEntry(HttpServletRequest request) {
	//
	// HttpSession session = request.getSession();
	// Enumeration senum = session.getAttributeNames();
	// while (senum.hasMoreElements()) {
	// String key = (String) senum.nextElement();
	// if (key.startsWith("sesVer_"))
	// session.removeAttribute(key);
	// }
	// }
	// ************************************************************************************************
	// public static String setForward(HttpServletRequest request, String fname)
	// {
	//
	// request.getSession().setAttribute("ForwardName", fname);
	// return fname;
	// }
	// ************************************************************************************************
	// public static String getForward(HttpServletRequest request) {
	//
	// return (String) request.getSession().getAttribute("ForwardName");
	// }
	// ************************************************************************************************
	// public static ArrayList getMultiEntryDataFromPage(String string,
	// HttpServletRequest request) {
	//
	// LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
	// "sesVer_" + string);
	// return ControllerUtil.getArrayListFromLinkedHashMap(lmap);
	// }
	// ************************************************************************************************
	// public static void setMultiEntryDataToPage(String lookupId,
	// HttpServletRequest request, Object ob) {
	// request.getSession().setAttribute("sesVer_" + lookupId, ob);
	// }
	// ************************************************************************************************
	
// KB WORK : END	
    
    //Achintya :: MLOV Start
    @SuppressWarnings("rawtypes")
	public static Object adjustMultiEntryLookup(String multilookupId,
			String[] attribNames, Class cls, Object actn, String gridID,
			HttpServletRequest request) {

		@SuppressWarnings("rawtypes")
		LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
				"sesVer_" + multilookupId);
		

		ArrayList al1 = getArrayListFromLinkedHashMap(lmap);
		
		if (lmap == null)
			lmap = new LinkedHashMap();
		String txtFld = request.getParameter("txtFld_" + multilookupId);
		if (txtFld == null) {
			request.setAttribute("sessVer_MLOV",
					getArrayListFromLinkedHashMap(lmap));
			Object ob[] = {true};
			return ob;
		} else {
			String[] str = txtFld.split("[|]");
			for (int cnt = 1; cnt < str.length; cnt++) {
				String rec = str[cnt];
				Object dep = ModelUtil.getObjectFromObjecArrayOfString(
						strsplit(rec, "####"), attribNames, cls.getName());
				String key = Long.toString(new Date().getTime()) + cnt;
				lmap.put(key, dep);
			}
			
			ArrayList al = getArrayListFromLinkedHashMap(lmap);
			
//			request.getSession().setAttribute("sesVer_" + multilookupId, lmap);
			request.getSession().setAttribute("ActionClass", actn);
			Object ob[] = {false,al};
			
			return ob;
		}
	}
    
    public static void multiEntryCleanForMultiEntryLookup(HttpServletRequest request) {

		HttpSession session = request.getSession();
		Enumeration senum = session.getAttributeNames();
		while (senum.hasMoreElements()) {
			String key = (String) senum.nextElement();
			if (key.startsWith("_SYS_MULTI_ENTRY_"))
				session.removeAttribute(key);
			if (key.startsWith("sesVer_"))
				session.removeAttribute(key);
		}
	}
    
    public static void setMultiLookupResult(HttpServletRequest request,
			HttpServletResponse response,
			ArrayList lookupResult, String className) throws Exception {
		
		ArrayList al = ControllerUtil.prepareShowResult(lookupResult, className);
		request.setAttribute("req_lookup_result", al);
		request.getSession().setAttribute("_SYS_lookup_search_orig_data",null);
		return;
	}
    
    /**
	 * @param actn
	 *            Action Object
	 * @param dep
	 *            field inside Action Object that represent the Row Data in
	 *            Multi entry Grid
	 * @param gridID
	 *            Grid Id
	 * @param request
	 *            Request Object
	 * @param detailPartBeanClassName
	 *            :Bean Class Name That represents Detail in String
	 * @param dOFdFieldName
	 *            :Field name inside Detail Bean Class that holds Detail Of
	 *            Detail String
	 * 
	 *            NOTE: when using this method for Detail Of Detail Entry put
	 *            null in detailPartBeanClassName and dOFdFieldName
	 *            
	 *  @param otherGridIds: other Grid Ids .if nothing then put null         
	 *   
	 *  @param  otherEbeanClassName class name of other EBeans.if nothing then put null           
	 *            
	 */
	public static void multiEntryMultiLookup(Object actn, Object dep,
			String gridID, HttpServletRequest request,
			String detailPartBeanClassName, String dOFdFieldName,String[] otherGridIds,String[] otherEbeanClassName) throws Exception {
		
		
		multiEntryAddEdit(actn,dep,gridID,request,
				detailPartBeanClassName,dOFdFieldName);
		
		if(otherGridIds!=null && otherEbeanClassName!=null){
			
			if(otherGridIds.length != otherEbeanClassName.length)
				throw new Exception("Mismatching array size at calling of ControllerUtil.multiEntryAddEdit() method");
			

			
		
			for(int i=0;i<otherGridIds.length;i++){
					Hashtable ht = 
						(Hashtable) request.getSession().getAttribute(
					"_SYS_MULTI_ENTRY_DETAIL_LIST_" + otherGridIds[i]);
			
			ControllerUtil.setShowPageGridData(request,otherGridIds[i],
					getArrayListFromHashTable(ht), otherEbeanClassName[i]);
			}
		}

		request.getSession().setAttribute("_SYS_MULTI_ENTRY_ROW_ID_" + gridID, null);
 
	}
	
	private static ArrayList getArrayListFromHashTable(Hashtable ht) {
		ArrayList list = new ArrayList();
		if (ht == null) {
			return list;
		}
		Iterator iter = ht.keySet().iterator();
		while (iter.hasNext()) {
			list.add(ht.get(iter.next()));
		}
		return list;
	}
	
	/**
	 * @author 		  : Achintya
	 * @param varName : Variable Name used in Filtered Show
	 * @param request : Request Object
	 * @return 		  : Value of the given Variable in Upper Case.
	 */
	public static String getFieldValueFrmFilteredSearch(String varName,HttpServletRequest request)
	{
		varName += "_rs";
		String valueOfVar = "%" + ((request.getParameter(varName) == null)?"" : request.getParameter(varName)).toUpperCase() + "%";
		return valueOfVar;
	}
	
	/**
	 * @author 		   : Achintya
	 * @param varNames : Variable Names used in Filtered Show (Just Copy the fieldNames from Show page)
	 * @param request  : Request Object
	 * @return 		   : Values of the given Variables in Upper Case.
	 */
	public static Object getFieldValueFrmFilteredSearchMultiple(String varNames, HttpServletRequest request)
	{
		String ob[];
		if(varNames.contains(","))
		{			
			String varNameArry[] = varNames.split(",");
			
			ob = new String[varNameArry.length];
			
			for(int i = 0; i < varNameArry.length; i++)
			{
				
				ob[i] = getFieldValueFrmFilteredSearch((String)varNameArry[i], request);
			}
		}
		else
		{
			ob = new String[1];
			
			ob[0] = getFieldValueFrmFilteredSearch(varNames, request);
		}
		
		
		return ob;
	}
	
	/**
	 * @author 		 : Achintya
	 * @param date_s : Date Time String (DD-MM-YYYY HH:MM) Time in 24hr format
	 * @return		 : Date String in YYYYMMDD format
	 */
	public static String DateStrToYYYYMMDD(String date_s)
	{
		String dateTimeStrArry[] = date_s.split(" ");
		String dateStrArry[] = dateTimeStrArry[0].split("-");
		
		return dateStrArry[2]+dateStrArry[1]+dateStrArry[0];
	}
	
	/**
	 * @author 		 : Achintya
	 * @param date_s : Date Time String (DD-MM-YYYY HH:MM) Time in 24hr format
	 * @return		 : Date String in HHMM format
	 */
	public static String DateStrToHHMM(String date_s)
	{
		String dateTimeStrArry[] = date_s.split(" ");
		String TimeStrArry[] = dateTimeStrArry[1].split(":");
		return TimeStrArry[0]+TimeStrArry[1];	
	}
	
	
	public static void setBeanAttributeInRequest(HttpServletRequest request, String beanName){
		
		StringBuffer params = new StringBuffer();
		Enumeration<?> enums =  request.getParameterNames();
		while(enums.hasMoreElements()){
			String name = (String)enums.nextElement();
			if(name.startsWith(beanName))
				params.append("###"+name+"::" + request.getParameter(name));
			
		}
		if(params.length()>0)request.setAttribute(beanName, params.substring(3));
		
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
	
	
	public static String[] getShowPageRangeParam(String[] args, HttpServletRequest request){
		
		
		String pos = request.getParameter("POS");
		if(pos==null || pos.length()==0){
			pos="1";
			request.getSession().setAttribute("ShowParams", args);
		}
		else{
			args = (String[])request.getSession().getAttribute("ShowParams");
		}
		String[] newary = new String[args.length+2];
		for(int i=0;i<args.length;i++){
			newary[i] = args[i];
		}
		newary[newary.length-2] = pos;
		newary[newary.length-1] = ""+(Integer.parseInt(pos)+9);
		return newary;
	}
	
	public static void setPagination(List list, HttpServletRequest request){
		if(list!=null && list.size()>0){
			Object rtn = list.get(list.size()-1);
			if(rtn!=null && rtn instanceof String && rtn.toString().startsWith("REC_CNT")){
				String[] ary = rtn.toString().split(",");
				if(ary[1].equals("0")){
					String tc = (String)request.getSession().getAttribute("TOT_REC_CNT");
					if(tc!=null)ary[1]=(String)request.getSession().getAttribute("TOT_REC_CNT");
				}
				request.getSession().setAttribute("TOT_REC_CNT",ary[1]);
				
				if(Integer.parseInt(ary[3])>Integer.parseInt(ary[1]))ary[3]=ary[1];
				request.setAttribute("REC_CNT", ary);//REC_CNT,0,1,10
				list.remove(list.size()-1);
				if(list.size()==0){request.removeAttribute("REC_CNT");request.getSession().removeAttribute("TOT_REC_CNT");}
				
			}
		}
	}
	
	//@@@@@@@@@@@@@@@@@@@@@@@@@@ FOR lakh Format @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
	
		public static String formatLakh(double d) {
		    String s = String.format(Locale.UK, "%1.2f", Math.abs(d));
		    s = s.replaceAll("(.+)(...\\...)", "$1,$2");
		    while (s.matches("\\d{3,},.+")) 
		    {
		        s = s.replaceAll("(\\d+)(\\d{2},.+)", "$1,$2");
		        String holderHash = s.replace('.', '#');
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
		
		
		//////////////////////test////////////////////////////////////////////
		private static void multiEntryReport(Object actn, Object dep,
				String gridID, HttpServletRequest request,
				String detailPartBeanClassName, String dOFdFieldName) {
			
			
			/*if(((IAuditEBean)dep).getCreated_on()!=null)
				refheshAuditInfo(request, (IAuditEBean) dep, (IAuditEBean) dep);
			else
			   setAuditInfo(request, (IAuditEBean) dep);*/

			LinkedHashMap lmap = (LinkedHashMap) request.getSession().getAttribute(
					"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridID);
			ArrayList tmpLst = ControllerUtil.getArrayListFromLinkedHashMap(lmap);

			if (lmap == null)
				lmap = new LinkedHashMap();
			String rowid = request
					.getParameter("_SYS_MULTI_ENTRY_HIDDEN_" + gridID);
			if (rowid == null || rowid.length() == 0 || rowid.equals("null"))
				rowid = Long.toString(new Date().getTime());

			// TO PUT D-OF-D List in Detail Object:START
			if (dOFdFieldName != null && detailPartBeanClassName != null) {
				Class detailCls = null;

				try {
					detailCls = Class.forName(detailPartBeanClassName);
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				}

				Method[] methods = detailCls.getMethods();
				Method geterMethod = null;
				Method seterMethod = null;
				for (int i = 0; i < methods.length; i++) {
					if (("get" + dOFdFieldName).equalsIgnoreCase(methods[i]
							.getName()))
						geterMethod = methods[i];
					else if (("set" + dOFdFieldName).equalsIgnoreCase(methods[i]
							.getName()))
						seterMethod = methods[i];
				}

				try {
					Object obx = lmap.get(rowid);
					if(obx!=null){
						ArrayList al = (ArrayList) geterMethod.invoke(
								detailCls.cast(lmap.get(rowid)), new Object[]{});//null deleted - Sid:)
		
						Object ob = seterMethod.invoke(detailCls.cast(dep), al);
					}

				} catch (Exception e) {
					e.printStackTrace();
				}

			}
			// TO PUT D-OF-D List in Detail Object:END
			lmap.put(rowid, dep);
			//System.out.println(dep.getClass().getName());
			ControllerUtil.setShowPageGridData(request,gridID,getArrayListFromLinkedHashMap(lmap), dep.getClass().getName());

			request.getSession().setAttribute(
					"_SYS_MULTI_ENTRY_DETAIL_LIST_" + gridID, lmap);
			request.getSession().setAttribute(
					"_SYS_MULTI_ENTRY_ACTION_CLASS_" + gridID, actn);

		}
		
		
		public static void multiEntryReport(Object actn, Object dep,
				String gridID, HttpServletRequest request,
				String detailPartBeanClassName, String dOFdFieldName,String[] otherGridIds,String[] otherEbeanClassName) throws Exception {
			
			
			multiEntryReport(actn,dep,gridID,request,
					detailPartBeanClassName,dOFdFieldName);
			
			if(otherGridIds!=null && otherEbeanClassName!=null){
				
				if(otherGridIds.length != otherEbeanClassName.length)
					throw new Exception("Mismatching array size at calling of ControllerUtil.multiEntryAddEdit() method");
				

				
			
				for(int i=0;i<otherGridIds.length;i++){
						LinkedHashMap lmap = 
							(LinkedHashMap) request.getSession().getAttribute(
						"_SYS_MULTI_ENTRY_DETAIL_LIST_" + otherGridIds[i]);
				
				ControllerUtil.setShowPageGridData(request,otherGridIds[i],
							getArrayListFromLinkedHashMap(lmap), otherEbeanClassName[i]);
				}
			}
		    // ABCD:START 
			request.getSession().setAttribute("_SYS_MULTI_ENTRY_ROW_ID_" + gridID, null);
		   // ABCD:END 
		}
		/////////////////////////////////////////////////////////////////////////
}
