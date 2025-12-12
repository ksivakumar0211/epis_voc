package model.containerOperations.transaction.sicalIn;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import org.apache.commons.io.FileUtils;

import model.containerOperations.transaction.sicalOut.SicalOutEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

/**
 * Session Bean implementation class SicalInSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class SicalInSBean implements SicalInSBeanRemote, SicalInSBeanLocal {

	private static DateFormat formatterHHMMSSYYYY = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");	
	@PersistenceContext 	
	EntityManager em;
	@Resource private UserTransaction userTransaction;
    /**
     * Default constructor. 
     */
    public SicalInSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object show(Object obj) {
		Query query = em.createQuery(" SELECT c FROM SicalInEBean c "						
						+ " ORDER BY c.tran_date DESC");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	@Override
	public Object getByPK(Object obj) {
		SicalInEBean sical = new SicalInEBean();
		sical = em.find(SicalInEBean.class,(String) obj);
					
		return sical;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object upload(Object ob) {
				

		Object[] obArry = (Object[])ob;
		
		SicalInEBean sicalInEBean=(SicalInEBean)obArry[0];
		SicalOutEBean sicalOutEBean=(SicalOutEBean)obArry[1];
		
		Date d=new Date();
		String key=Long.toString(d.getTime());
		
		//Date tdate =  ModelUtil.stringToDateYYYY(sicalInEBean.getSical_in_date_s()); //**********
		
			String curDtTm = ModelUtil.dateTimeHHMMSSYYYYToString(new Date());
			String curDtTime = curDtTm.substring(11);
			String tDatePart = sicalInEBean.getSical_in_date_s().substring(0,10);
			String tdateStr = tDatePart + " " + curDtTime ;
			
			Date tdate =  ModelUtil.stringToDateTimeHHMMSSYYYY(tdateStr);
			
		
		String sqlChk = "SELECT * FROM CT_T_CTI_ST WHERE trunc(TRAN_DATE) = TO_DATE('"+tDatePart+"','DD-MM-RRRR')";
		int chk_size = em.createNativeQuery(sqlChk).getResultList().size();
		if(chk_size>0)return new String[] { "err", "You have already uploaded data for this date" };
		
		
		
		if(sicalInEBean.getPathFileName()!= null && sicalOutEBean.getPathFileName() != null){
			try {
				ModelUtil.storeUploadedFile(sicalInEBean.getPathFileName(),sicalInEBean.getPath(),key,"proj.server.fileUpload.dir","_"); 
				ModelUtil.storeUploadedFile(sicalOutEBean.getPathFileName(),sicalOutEBean.getPath(),key,"proj.server.fileUpload.dir","_"); 
				} catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
			sicalInEBean.setPath_file(sicalInEBean.getPathFileName());
			sicalOutEBean.setPath_file(sicalOutEBean.getPathFileName());
		}
		String fileNameForSicalIn = key+"_"+sicalInEBean.getPathFileName();
		String pathForSicalIn = EjbProperties.getProperty("proj.server.fileUpload.dir");
		String filePathForSicalIn = pathForSicalIn +fileNameForSicalIn;
		
		
		String fileNameForSicalOut = key+"_"+sicalOutEBean.getPathFileName();
		String pathForSicalOut = EjbProperties.getProperty("proj.server.fileUpload.dir");
		String filePathForSicalOut = pathForSicalOut + fileNameForSicalOut;
		
		Object objArry[] = {filePathForSicalIn,filePathForSicalOut};
		Object[] resObArry = (Object[]) this.getObjectsFromFileForSicalInOut(objArry);
		
		if(resObArry[2].toString().equals("Error"))
		{
			return new String[] {"Err", "CTI / CTO File is incomplete.",null};
		}
		
		@SuppressWarnings("unchecked")
		ArrayList<SicalInEBean> sicalInList = (ArrayList<SicalInEBean>) resObArry[0];
		System.out.println("sicalInList size : "+sicalInList.size());
		StringBuilder  notAddedContainersForSicalIn = new StringBuilder();
		int addedContainerNoForSicalIn = 0;
		
		@SuppressWarnings("unchecked")
		ArrayList<SicalOutEBean> sicalOutList = (ArrayList<SicalOutEBean>) resObArry[1];
		System.out.println("sicalOutList size : "+sicalOutList.size());
		StringBuilder  notAddedContainersForSicalOut = new StringBuilder();
		int addedContainerNoForSicalOut = 0;
		
		try 
		{
			
			// sicalInList to be persisted before sicalOutList - by Nivedita ...			
						if (sicalInList != null) 
						{
							int maxSrlNo=this.getMaxSrlNo();
							for(int i=0;i<sicalInList.size();i++)
							{
								try {
									SicalInEBean s=(SicalInEBean) sicalInList.get(i);
									s.setCti_srl_no(Integer.toString(maxSrlNo+i+1));
									s.setTran_date(tdate);  //*************
									s.setTerminal_operator(sicalInEBean.getTerminal_operator());
									
									//Checking for ValidateContainer() is commited off as instructed Nivedita (12-July-2013) starts
									
									//String validateCont=this.validateContainer(s.getContainer_no());
									//System.out.println("validateCont :" + validateCont + " Container No :" + s.getContainer_no());
									
									/*if (validateCont.equals("1")) 
									{*/
										String check = this.checkContainerInPort(s
												.getContainer_no());
										if (check.equals("Y")) {
											userTransaction.begin();
											//For Sical Line Code(starts) Nivedita
											String old_line_cd = s.getSical_line_code();
											String LN_old_line_cd = "LN" + old_line_cd;
											String q = "select SAP_LINE_CD from CT_M_SICAL_PORT_AGENT_MAP_BKP where SICAL_LINE_CODE = '"+LN_old_line_cd+"'";
											if(q != null || q != ""){
												List<Object> l =  em.createNativeQuery(q).getResultList();
												if(l.size() != 0){
												String new_line_cd  = (String) l.get(0);
												s.setSical_line_code(new_line_cd);
												}
												}
											//For Sical Line Code(ends) Nivedita
											em.persist(s);
											em.flush();
											userTransaction.commit();
											addedContainerNoForSicalIn++;
										}
											
										if (check.equals("NotFound") || (check.equals("N"))) {
											userTransaction.begin();
											String msg = "Container No. "
													+ s.getContainer_no()
													+ " Not Found in Port Area / System.";
											
											/* Achintya Start - 23022013 
											 * Type of change (as instructed by Suptraim Da):
											 *    a) Set In_Port_Status <- N
											 *    b) Imp_Exp_Trns <- E 
											 *    */
//											s.setIn_port_status("G");// Added By Ayan
											
											s.setIn_port_status("N");
											s.setImp_exp_trns("E");
											
											/* Achintya End - 23022013 */
											
											//For Sical Line Code(starts) Nivedita
											String old_line_cd = s.getSical_line_code();
											String LN_old_line_cd = "LN" + old_line_cd;
											String q = "select SAP_LINE_CD from CT_M_SICAL_PORT_AGENT_MAP_BKP where SICAL_LINE_CODE = '"+LN_old_line_cd+"'";
											if(q != null || q != ""){
											List l = em.createNativeQuery(q).getResultList();
											if(l.size() != 0){
											String new_line_cd  = (String) l.get(0);
											s.setSical_line_code(new_line_cd);
											}
											}
											//For Sical Line Code(ends) Nivedita
											//For Loading Status(starts) Nivedita
											if(s.getLoading_status().equals("F")){
												s.setLoading_status("Load");
											}else{
												s.setLoading_status("Empty");
											}
											//For Loading Status(ends) Nivedita
											em.persist(s);
											em.flush();
											userTransaction.commit();
											addedContainerNoForSicalIn++;
//											notAddedContainersForSicalIn.append(msg);// Commented By Ayan
//											notAddedContainersForSicalIn.append("<br/>");// Commented By Ayan
										}
										//Checking for ValidateContainer() is commited off as instructed Nivedita (12-July-2013) ends
									/*}
									else
									{
										String msg="Container No. "+s.getContainer_no() +" is in Invalid Format.";
										notAddedContainersForSicalIn.append(msg);
										notAddedContainersForSicalIn.append("<br/>");
									}*/
								} catch (Exception e) {
									// TODO Auto-generated catch block
									try {
										userTransaction.rollback();
									} catch (IllegalStateException e1) {
										// TODO Auto-generated catch block
										e1.printStackTrace();
									} catch (SecurityException e1) {
										// TODO Auto-generated catch block
										e1.printStackTrace();
									} catch (SystemException e1) {
										// TODO Auto-generated catch block
										e1.printStackTrace();
									}
									e.printStackTrace();
								}
							}	
							
							//deleted the created cti file from server
							//ModelUtil.removeUploadedFile(sicalInEBean.getPathFileName(),key,"proj.server.fileUpload.dir","_");
							this.removeUploadedFile(sicalInEBean.getPathFileName(),key,"proj.server.fileUpload.dir","_");
							//deleted the created cti file from server
						}
					// sicalInList to be persisted before sicalOutList - by Nivedita ...
			if (sicalOutList != null) 
			{
				int maxSrlNo=this.getCTOMaxSrlNo();				
				for(int i=0;i<sicalOutList.size();i++)
				{
					try {
						userTransaction.begin();
						SicalOutEBean s=(SicalOutEBean) sicalOutList.get(i);
						s.setCto_srl_no(Integer.toString(maxSrlNo+i+1));
						s.setTran_date(tdate); //**************
						s.setTerminal_operator(sicalInEBean.getTerminal_operator());
						
						//Checking for ValidateContainer() is commited off as instructed Nivedita (12-July-2013) starts
						
						/*String validateCont=this.validateContainer(s.getContainer_no());
						System.out.println("validateCont :" + validateCont + " Container No :" + s.getContainer_no());
						//System.out.println("validateCont"+validateCont);
						if (validateCont.equals("1")) 
						{*/
						//Checking for ValidateContainer() is commited off as instructed Nivedita (12-July-2013) ends
							String check = this.checkContainerInPortForCTO(s.getContainer_no());
							//System.out.println("check"+check);
							if (check.equals("N") || check.equals("NotFound") || check.equals("") ) {
							
								/* Achintya Start - 23022013 
								 * Type of change (as instructed by Suptraim Da):
								 *    a) Imp_Exp_Trns <- I 
								 *    */
								s.setImp_exp_trns("I");					
								/* Achintya End - 23022013 */
								
								//For Sical Line Code(starts) Nivedita
								String old_line_cd = s.getSical_line_code();
								String LN_old_line_cd = "LN" + old_line_cd;
								String q = "select nvl(SAP_LINE_CD,100000) from CT_M_SICAL_PORT_AGENT_MAP_BKP where SICAL_LINE_CODE = '"+LN_old_line_cd+"'";
								if(q != null || q != ""){
									List l = em.createNativeQuery(q).getResultList();
									if(l.size() != 0){
									String new_line_cd  = (String) l.get(0);
									s.setSical_line_code(new_line_cd);
									}
									}
								//For Sical Line Code(ends) Nivedita
								//For Loading Status(starts) Nivedita
								if(s.getLoading_status().equals("F")){
									s.setLoading_status("Load");
								}else{
									s.setLoading_status("Empty");
								}
								//For Loading Status(ends) Nivedita
								em.persist(s);
								em.flush();
								userTransaction.commit();
								addedContainerNoForSicalOut++;
							}
							if (check.equals("Y")) { ///***************** problem area
								String msg = "Container No. "
										+ s.getContainer_no()
										+ " Already in Port / System.";
								notAddedContainersForSicalOut.append(msg);
								notAddedContainersForSicalOut.append("<br/>");
							}///***************** problem area
						
						//Checking for ValidateContainer() is commited off as instructed Nivedita (12-July-2013) starts
						/*}
						else
						{
							String msg="Container No. "+s.getContainer_no() +" is in Invalid Format.";
							notAddedContainersForSicalOut.append(msg);
							notAddedContainersForSicalOut.append("<br/>");
						}*/
						//Checking for ValidateContainer() is commited off as instructed Nivedita (12-July-2013) ends
					} catch (Exception e) {
						// TODO Auto-generated catch block
						try {
							userTransaction.rollback();
						} catch (IllegalStateException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						} catch (SecurityException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						} catch (SystemException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
						e.printStackTrace();
					}
				}
				
				//deleted the created cto file from server
				//ModelUtil.removeUploadedFile(sicalOutEBean.getPathFileName(),key,"proj.server.fileUpload.dir","_");
				this.removeUploadedFile(sicalOutEBean.getPathFileName(),key,"proj.server.fileUpload.dir","_");
				//deleted the created cto file from server
			}
			
		//	********************************************************************
		
//			********************************************************************v

			String notAddedSicalInStr = "";
			if(notAddedContainersForSicalIn.toString().length() > 0)
			{
				notAddedSicalInStr = "<b>For Terminal In:</b><br/>" + notAddedContainersForSicalIn.toString();
			}			
			String notAddedSicalOutStr = "";
			if(notAddedContainersForSicalOut.toString().length() > 0)
			{
				notAddedSicalOutStr = "<b>For Terminal Out:</b><br/>" + notAddedContainersForSicalOut.toString();
			}
//			return new String[] {"success", "For Terminal In:<br/>"+notAddedContainersForSicalIn.toString()+"<br/>For Terminal Out:<br/>"+notAddedContainersForSicalOut.toString(), Integer.toString(addedContainerNoForSicalIn) + " For SicalIn & "
//					+ Integer.toString(addedContainerNoForSicalOut) + " For SicalOut"};
			
			return new String[] {"success", notAddedSicalInStr+notAddedSicalOutStr, Integer.toString(addedContainerNoForSicalIn) + " Container For Terminal In & "
					+ Integer.toString(addedContainerNoForSicalOut) + " Container For Terminal Out"};

		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}

	}

	

	private String checkContainerInPort(String containerNo) {
		String s="SELECT c FROM ContainerGateInEBean c WHERE c.container_no=?1 AND c.in_port_status=?2";
		Query query = em.createQuery(s);
		query.setParameter(1, containerNo);
		query.setParameter(2, "Y");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		//String check="NF";
	
		if(resultList != null && resultList.size() > 0)
		{
			return "Y";
		} 
		return "N";
	}

	/*private ArrayList<SicalInEBean> getObjectsFromFile(String fileName) {
		
		BufferedReader reader = null;
		ArrayList<SicalInEBean> sicalList=new ArrayList<SicalInEBean>();
		
		try {
			reader = new BufferedReader( new FileReader (fileName));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    String         line = null;
	    StringBuilder  stringBuilder = new StringBuilder();
	    String         ls = System.getProperty("line.separator");

	    try {
			while( ( line = reader.readLine() ) != null ) 
			{
			    
				SicalInEBean sical=new SicalInEBean();
				stringBuilder.append( line );
			    stringBuilder.append( ls );
			    
			    if(!(line.contains("START") || line.contains("END")) )			    
			    {
			    	String[] data=line.split(",");
			    	if(data.length==5)
			    	{
			    		sical.setContainer_no(data[0].replaceAll("\\s",""));
			    		sical.setContainer_size(data[1]);
			    		sical.setLoading_status(data[2]);
			    		
			    		try {
			    			sical.setSical_in_date_time(formatterHHMMSSYYYY.parse(data[3]));
			    			 
			    		} catch (ParseException e) {
			    		}
			    		
			    		String[] lineCodeName=data[4].split("-");
			    		sical.setSical_line_name(lineCodeName[0].trim());
			    		sical.setSical_line_code(lineCodeName[1].trim());
			    		sicalList.add(sical);
			    	}
			    	
			    	if(data.length==6)
			    	{
			    		sical.setContainer_no(data[0].replaceAll("\\s",""));
			    		sical.setContainer_size(data[1]);
			    		sical.setLoading_status(data[2]);
			    		
			    		try {
			    			sical.setSical_in_date_time(formatterHHMMSSYYYY.parse(data[3]));
			    			 
			    		} catch (ParseException e) {
			    		}
			    		
			    		String[] lineCodeName=data[4].split("-");
			    		sical.setSical_line_name(lineCodeName[0].trim());
			    		sical.setSical_line_code(lineCodeName[1].trim());
			    		
			    		String[] agentCodeName=data[5].split("-");
			    		sical.setSical_agent_name(agentCodeName[0].trim());
			    		sical.setSical_agent_code(agentCodeName[1].trim());
			    		sicalList.add(sical);
			    	}
			    	
			    	
			    }
			}
			return sicalList;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}

//	    return stringBuilder.toString();
		
		
	}*/

	private int getMaxSrlNo() {
		
		String s="SELECT MAX(s.cti_srl_no) " +
				"FROM SicalInEBean s ";
		
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNumber=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNumber = Integer.parseInt(max.get(0).toString());
		} 
		return maxSerialNumber;
	}
	
	private String getErrorOracle(Throwable e){
        final String ORACLE = "ORA";
       
        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
                return e.getCause().toString();
        } else if(e.getCause() != null){
                return getErrorOracle(e.getCause());
        } else {
                return null;
        }
    }

	@Override
	public Object filteredShow(Object obj) {
		
		String[] ob = (String[])obj;
		
		String s=" SELECT s FROM SicalInEBean s " +
				 " WHERE NVL(UPPER(TO_CHAR(s.tran_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?1 " +
				 " AND NVL(UPPER(s.container_no),' ') LIKE ?2 " +
				 " AND NVL(UPPER(s.container_size),' ') LIKE ?3 " +
				 " AND NVL(UPPER(s.loading_status),' ') LIKE ?4 " +
				 " AND NVL(UPPER(TO_CHAR(s.sical_in_date_time,'dd-MM-yyyy HH24:mi')),' ') LIKE ?5 " +
				 " AND NVL(UPPER(s.sical_line_code),' ') LIKE ?6 " +
				 " AND NVL(UPPER(s.sical_line_name),' ') LIKE ?7 " +
				 " AND NVL(UPPER(s.sical_agent_code),' ') LIKE ?8 " +
				 " AND NVL(UPPER(s.sical_agent_name),' ') LIKE ?9 " +
				 " ORDER BY s.tran_date DESC" ;
		
		Query query = em.createQuery(s);
					
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);
		query.setParameter(6, ob[5]);
		query.setParameter(7, ob[6]);
		query.setParameter(8, ob[7]);
		query.setParameter(9, ob[8]);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateContainer
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To validate container no
	*
	********************************************************************/
	
/*	public String validateContainer(String containerNo) {
		
		String sql="SELECT PO_PROCESS_PKG.PO_VALIDATE_CONT_NO('"+containerNo+"') FROM DUAL";
		Query query=em.createNativeQuery(sql);
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String output="";
		
		if(!result.isEmpty())
			output=result.get(0).toString();
		
		return output;
	}*/
	
	/* Achintya Start - 15012013 */
	/*********************************************************************
	*
	* Method Name:			getMaxDate
	* Date of Creation:		15-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Fetch Maximum Date if no records fetch then return Current Date.
	*
	********************************************************************/
	@Override
	public Object getMaxDate(Object obj) {
		// TODO Auto-generated method stub
				
		Query query = em
			.createNativeQuery(" SELECT to_char(NVL(MAX(a.sical_in_date_time)+1,SYSDATE), 'dd-mm-rrrr') next_date "
				+ " FROM CT_T_CTI_ST a ");
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
// Priyanka starts : 21.01.2013
		if(resultList.get(0)==null)
		{
			query = em
					.createNativeQuery(" SELECT to_char(NVL(MAX(a.sical_out_date_time)+1,SYSDATE), 'dd-mm-rrrr') next_date "
						+ " FROM CT_T_CTO_ST a ");
						
				@SuppressWarnings("unchecked")
				ArrayList<Object> resultListForCTO = (ArrayList<Object>) query.getResultList();
				
				return resultListForCTO.get(0);
		}
// Priyanka ends : 21.01.2013
		return resultList.get(0);		
	}
	
	private Object getObjectsFromFileForSicalInOut(Object ob) {
		
		Object obArry[] = (Object[])ob;
		String fileNameForSicalIn = (String)obArry[0];
		String fileNameForSicalOut = (String)obArry[1];
		
		BufferedReader readerForSicalIn = null;
		BufferedReader readerForSicalOut = null;
		
		Object obj[] = new Object[3];
		
		try {
			readerForSicalIn = new BufferedReader( new FileReader (fileNameForSicalIn));
			readerForSicalOut = new BufferedReader( new FileReader (fileNameForSicalOut));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	    String         lineForSicalIn = null;
	    String         lineForSicalOut = null;

	    Boolean sicalInFileStart = false,sicalInFileEnd = false,sicalOutFileStart = false,sicalOutFileEnd = false;
	    try {
			while( ( lineForSicalIn = readerForSicalIn.readLine() ) != null ) 
			{	
				if(lineForSicalIn.contains("START"))
			    {
					sicalInFileStart = true;
			    }
				if(lineForSicalIn.contains("END"))
			    {
					sicalInFileEnd = true;
			    }
			}
			while( ( lineForSicalOut = readerForSicalOut.readLine() ) != null ) 
			{	
				if(lineForSicalOut.contains("START"))
			    {
					sicalOutFileStart = true;
			    }
				if(lineForSicalOut.contains("END"))
			    {
					sicalOutFileEnd = true;
			    }
			}
			
			if((sicalInFileStart && sicalInFileEnd) && (sicalOutFileStart && sicalOutFileEnd))
			{
				obj[0] = this.getObjectsFromFileForSicalIn(fileNameForSicalIn);
				obj[1] = this.getObjectsFromFileForSicalOut(fileNameForSicalOut);
				obj[2] = "OK";
				readerForSicalIn.close();readerForSicalOut.close();
				return obj;
			}
			else
			{	
				return new Object[]{null,null,"Error"};
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}
	
	private ArrayList<SicalInEBean> getObjectsFromFileForSicalIn(String fileName) {
		
		BufferedReader reader = null;
		ArrayList<SicalInEBean> sicalList=new ArrayList<SicalInEBean>();
		
		try {
			reader = new BufferedReader( new FileReader (fileName));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    String         line = null;
	    StringBuilder  stringBuilder = new StringBuilder();
	    String         ls = System.getProperty("line.separator");

	    try {
			while( ( line = reader.readLine() ) != null ) 
			{
			    
				SicalInEBean sical=new SicalInEBean();
				stringBuilder.append( line );
			    stringBuilder.append( ls );
			    
			    if(!(line.contains("START") || line.contains("END")) )			    
			    {
			    	String[] data=line.split(",");
			    	if(data.length==5)
			    	{
			    		sical.setContainer_no(data[0].replaceAll("\\s",""));
			    		sical.setContainer_size(data[1]);
			    		sical.setLoading_status(data[2]);
			    		
			    		try {
			    			sical.setSical_in_date_time(formatterHHMMSSYYYY.parse(data[3]));
			    			 
			    		} catch (ParseException e) {
			    		}
			    		
			    		String[] lineCodeName=data[4].split("-");
			    		sical.setSical_line_name(lineCodeName[0].trim());
			    		sical.setSical_line_code(lineCodeName[1].trim());
			    		sicalList.add(sical);
			    	}
			    	
			    	if(data.length==6)
			    	{
			    		sical.setContainer_no(data[0].replaceAll("\\s",""));
			    		sical.setContainer_size(data[1]);
			    		sical.setLoading_status(data[2]);
			    		
			    		try {
			    			sical.setSical_in_date_time(formatterHHMMSSYYYY.parse(data[3]));
			    			 
			    		} catch (ParseException e) {
			    		}
			    		
			    		String[] lineCodeName=data[4].split("-");
			    		sical.setSical_line_name(lineCodeName[0].trim());
			    		sical.setSical_line_code(lineCodeName[1].trim());
			    		
			    		String[] agentCodeName=data[5].split("-");
			    		sical.setSical_agent_name(agentCodeName[0].trim());
			    		sical.setSical_agent_code(agentCodeName[1].trim());
			    		sicalList.add(sical);
			    	}
			    }
			}
			reader.close();
			return sicalList;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}
	
	
	
	private ArrayList<SicalOutEBean> getObjectsFromFileForSicalOut(String fileName) {
		
		BufferedReader reader = null;
		ArrayList<SicalOutEBean> sicalOutList=new ArrayList<SicalOutEBean>();
		
		try {
			reader = new BufferedReader( new FileReader (fileName));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    String         line = null;
	    StringBuilder  stringBuilder = new StringBuilder();
	    String         ls = System.getProperty("line.separator");

	    try {
			while( ( line = reader.readLine() ) != null ) 
			{
			    
				SicalOutEBean sical=new SicalOutEBean();
				stringBuilder.append( line );
			    stringBuilder.append( ls );
			    
			    if(!(line.contains("START") || line.contains("END")) )
			    {
			    	String[] data=line.split(",");
			    	if(data.length==9)
			    	{
			    		sical.setContainer_no(data[0].replaceAll("\\s",""));
			    		sical.setContainer_size(data[1]);
			    		sical.setLoading_status(data[2]);
			    		
			    		try {
			    			sical.setSical_landing_date_time(formatterHHMMSSYYYY.parse(data[3]));
			    			 
			    		} catch (ParseException e) {
			    		}
			    		
			    		try {
			    			sical.setSical_out_date_time(formatterHHMMSSYYYY.parse(data[4]));
			    			 
			    		} catch (ParseException e) {
			    		}
			    		
			    		sical.setSical_vessel_name(data[5].trim());
			    		sical.setSical_voyage_no(data[6].trim());
			    		
			    		String[] lineCodeName=data[7].split("-");
			    		sical.setSical_line_name(lineCodeName[0].trim());
			    		sical.setSical_line_code(lineCodeName[1].trim());
			    		
			    		sical.setSical_vessel_no(data[8].trim());
			    		
			    		sicalOutList.add(sical);
			    	}
			    	
			    	if(data.length==10)
			    	{
			    		sical.setContainer_no(data[0].replaceAll("\\s",""));
			    		sical.setContainer_size(data[1]);
			    		sical.setLoading_status(data[2]);
			    		
			    		try {
			    			sical.setSical_landing_date_time(formatterHHMMSSYYYY.parse(data[3]));
			    			 
			    		} catch (ParseException e) {
			    		}
			    		
			    		try {
			    			sical.setSical_out_date_time(formatterHHMMSSYYYY.parse(data[4]));
			    			 
			    		} catch (ParseException e) {
			    		}
			    		
			    		sical.setSical_vessel_name(data[5].trim());
			    		sical.setSical_voyage_no(data[6].trim());
			    		
			    		String[] lineCodeName=data[7].split("-");
			    		sical.setSical_line_name(lineCodeName[0].trim());
			    		sical.setSical_line_code(lineCodeName[1].trim());
			    		
			    		sical.setSical_vessel_no(data[8].trim());
			    		
//			    		int index=data[9].lastIndexOf("-");
//			    		//String[] agentCodeName=data[9].substring(index);
//			    		sical.setSical_agent_name(data[9].substring(index).trim());
//			    		sical.setSical_agent_code(data[9].substring(index+1,data[9].length()).trim());
			    		
			    		
			    		String[] agentCodeName=data[9].split("-");
			    		sical.setSical_agent_name(agentCodeName[0].trim());
			    		sical.setSical_agent_code(agentCodeName[1].trim());
			    		
			    		sicalOutList.add(sical);
			    	}
			    }
			}
			reader.close();
			return sicalOutList;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}
	
	private int getCTOMaxSrlNo() {
		
		String s="SELECT MAX(s.cto_srl_no) " +
				"FROM SicalOutEBean s ";
		
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNumber=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNumber = Integer.parseInt(max.get(0).toString());
		} 
		return maxSerialNumber;
	}
    
	private String checkContainerInPortForCTO(String containerNo) {

		/*String s = "SELECT c FROM ContainerGateInEBean c WHERE c.container_no=?1 and c.in_port_status=?2";
		
		Query query = em.createQuery(s);
		query.setParameter(1, containerNo);
		query.setParameter(2, "Y"); */// Commented off By nivedita as instrusted by Supratim da on 17.04.13
		
		String s = "select in_port_status from CT_T_CONTAINER_IN_PORT_AREA where container_no = '"+containerNo+"' and chit_no like '%GO'";
		Query query = em.createNativeQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		String in_port_status = "";
		if(resultList.size() != 0){
		in_port_status =  (String)resultList.get(0);
		}
		return in_port_status;
		// String check="NF";
		
/*		if (resultList != null && resultList.size() > 0){
			return "Y";
		}
		return "NotFound";*/
		
	}
	/* Achintya End - 15012013 */
	
	
	
	private boolean removeUploadedFile(String fileName, String id,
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
		System.out.println("**"+ sFile + " ccc " + s);
		return s;

	}
}
