package model.containerOperations.transaction.sicalOut;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

/**
 * Session Bean implementation class SicalOutSBean
 */
@Stateless
public class SicalOutSBean implements SicalOutSBeanRemote, SicalOutSBeanLocal {

	private static DateFormat formatterHHMMSSYYYY = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");	
	@PersistenceContext 	
	EntityManager em;
    /**
     * Default constructor. 
     */
    public SicalOutSBean() {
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
		Query query = em.createQuery(" SELECT c FROM SicalOutEBean c "						
				+ " ORDER BY c.tran_date DESC");


		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}

	@Override
	public Object getByPK(Object obj) {
		SicalOutEBean sical = new SicalOutEBean();
		sical = em.find(SicalOutEBean.class,(String) obj);
					
		return sical;
	}
	
	@Override
	public Object upload(Object ob) {
		SicalOutEBean header=(SicalOutEBean)ob;
		Date d=new Date();
		String key=Long.toString(d.getTime());
		
		
		if(header.getPathFileName()!=null){
			try {
				ModelUtil.storeUploadedFile(header.getPathFileName(),header.getPath(),key,"proj.server.fileUpload.dir","_");
				
			} catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
			header.setPath_file(header.getPathFileName());
		}
		String fileName=key+"_"+header.getPathFileName();
		String path = EjbProperties.getProperty("proj.server.fileUpload.dir");
		String filePath=path+fileName;
		
		ArrayList<SicalOutEBean> sicalList=this.getObjectsFromFile(filePath);
		StringBuilder  notAddedContainers = new StringBuilder();
		int addedContainerNo=0;
		try 
		{
			if (sicalList != null) 
			{
				int maxSrlNo=this.getMaxSrlNo();
				for(int i=0;i<sicalList.size();i++)
				{
					try {
						SicalOutEBean s=(SicalOutEBean) sicalList.get(i);
						s.setCto_srl_no(Integer.toString(maxSrlNo+i+1));
						s.setTran_date(new Date());
						
						String validateCont=this.validateContainer(s.getContainer_no());
						
						
						if (validateCont.equals("1")) 
						{
							String check = this.checkContainerInPort(s.getContainer_no());
							if (check.equals("N") || check.equals("NotFound")) {
								em.persist(s);
								em.flush();
								addedContainerNo++;
							}
							if (check.equals("Y")) {
								String msg = "Container No. "
										+ s.getContainer_no()
										+ " Already in Port / System.";
								notAddedContainers.append(msg);
								notAddedContainers.append("<br/>");
							}
						}
						else
						{
							String msg="Container No. "+s.getContainer_no() +" is in Invalid Format.";
							notAddedContainers.append(msg);
							notAddedContainers.append("<br/>");
						}
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

				}
			}
			return new String[] {"success", notAddedContainers.toString(),Integer.toString(addedContainerNo)};

		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}

	}
	
	private ArrayList<SicalOutEBean> getObjectsFromFile(String fileName) {
		
		BufferedReader reader = null;
		ArrayList<SicalOutEBean> sicalList=new ArrayList<SicalOutEBean>();
		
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
			    		
			    		sicalList.add(sical);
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
			    		
			    		int index=data[9].lastIndexOf("-");
			    		//String[] agentCodeName=data[9].substring(index);
			    		sical.setSical_agent_name(data[9].substring(index).trim());
			    		sical.setSical_agent_code(data[9].substring(index+1,data[9].length()).trim());
			    		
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

	}	    
	    private int getMaxSrlNo() {
			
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
	    
		private String checkContainerInPort(String containerNo) {
	
			String s = "SELECT c FROM ContainerGateInEBean c WHERE c.container_no=?1 and c.in_port_status=?2";
			Query query = em.createQuery(s);
			query.setParameter(1, containerNo);
			query.setParameter(2, "Y");
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();
	
			// String check="NF";
	
			if (resultList != null && resultList.size() > 0){
				return "Y";
			}
			return "NotFound";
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
//fieldNames="tran_date_s,container_no,container_size,loading_status,
//	    sical_out_date_time_s,sical_landing_date_time_s,sical_voyage_no,sical_vessel_name,sical_line_code,sical_line_name"
		@Override
		public Object filteredShow(Object ob) {
			String[] obj = (String[])ob;
			
			String s=" SELECT s FROM SicalOutEBean s " +
					 " WHERE NVL(UPPER(TO_CHAR(s.tran_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?1 " +
					 " AND NVL(UPPER(s.container_no),' ') LIKE ?2 " +
					 " AND NVL(UPPER(s.container_size),' ') LIKE ?3 " +
					 " AND NVL(UPPER(s.loading_status),' ') LIKE ?4 " +
					 " AND NVL(UPPER(TO_CHAR(s.sical_out_date_time,'dd-MM-yyyy HH24:mi')),' ') LIKE ?5 " +
					 " AND NVL(UPPER(TO_CHAR(s.sical_landing_date_time,'dd-MM-yyyy HH24:mi')),' ') LIKE ?6 " +
					 " AND NVL(UPPER(s.sical_voyage_no),' ') LIKE ?7 " +
					 " AND NVL(UPPER(s.sical_vessel_name),' ') LIKE ?8 " +
					 " AND NVL(UPPER(s.sical_line_code),' ') LIKE ?9 " +
					 " AND NVL(UPPER(s.sical_line_name),' ') LIKE ?10 " +
					 " ORDER BY s.tran_date DESC" ;
			
			Query query = em.createQuery(s);
						
			query.setParameter(1, obj[0]);
			query.setParameter(2, obj[1]);
			query.setParameter(3, obj[2]);		
			query.setParameter(4, obj[3]);
			query.setParameter(5, obj[4]);
			query.setParameter(6, obj[5]);
			query.setParameter(7, obj[6]);
			query.setParameter(8, obj[7]);
			query.setParameter(9, obj[8]);
			query.setParameter(10, obj[9]);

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
		
		public String validateContainer(String containerNo) {
			
			String sql="SELECT PO_PROCESS_PKG.PO_VALIDATE_CONT_NO('"+containerNo+"') FROM DUAL";
			Query query=em.createNativeQuery(sql);
			@SuppressWarnings("rawtypes")
			ArrayList result=(ArrayList) query.getResultList();
			String output="";
			
			if(!result.isEmpty())
				output=result.get(0).toString();
			
			return output;
		}
}
