package model.containerOperations.transaction.ggaFile;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

import org.apache.commons.io.FileUtils;

/**
 * Session Bean implementation class GgaFileSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class GgaFileSBean implements GgaFileSBeanRemote, GgaFileSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
	private static DateFormat yyyyMMdd = new SimpleDateFormat("yyyyMMdd");
	private static DateFormat dmy = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    /**
     * Default constructor. 
     */
    public GgaFileSBean() {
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
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		try 
		{
			userTransaction.begin();
			GGAFileSTEBean gga = new GGAFileSTEBean();
			gga = em.find(GGAFileSTEBean.class,(String) obj);
						
			userTransaction.commit();
			return gga;
		}
		catch (Exception e) {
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
			
			return new String[] { "err", e.getMessage() };
		}
		
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object generateFile(Object ob[]) {
		try 
		{
			userTransaction.begin();

			String dateInString=ob[0].toString();
			String operator=ob[1].toString();
			
			String prevQuery="SELECT g FROM GGAFileSTEBean g WHERE g.tran_date=TO_DATE(?1,'dd-mm-rrrr')";
			Query queryPrev = em.createQuery(prevQuery);
			
			queryPrev.setParameter(1, dateInString);
			
			ArrayList<GGAFileSTEBean> prevList = (ArrayList<GGAFileSTEBean>) queryPrev.getResultList();

			
			
			if (prevList.size() > 0) 
			{
				userTransaction.commit();
				return new Object[] { "error", "GGA File Already Generated for this Date." };
			}
			else
			{
				ContainerGateInEBean gateInOut = new ContainerGateInEBean();
				java.io.File ggaFile = null;
				String fileName = "";
				String filePath = "";
				
				String in = " SELECT c FROM ContainerGateInEBean c "
						+ " WHERE c.gate_in_date_time BETWEEN TO_DATE('"
						+ dateInString
						+ " 00:00','dd-mm-rrrr hh24:mi:ss')"
						+ " AND TO_DATE('" + dateInString
						+ " 23:59','dd-mm-rrrr hh24:mi:ss')"
						+ " AND chit_no like '%GI'";
				
				//Code Modified for 12:00 am to 12:00 pm (starts)// Nivedita11 june 2013
				/* Achintya End - 25022013 */
				Query inQuery = em.createQuery(in);
				ArrayList<ContainerGateInEBean> inResultList = (ArrayList<ContainerGateInEBean>) inQuery
						.getResultList();
				int maxNo = 0;
				String maxQueryString = "SELECT MAX(g.gga_srl_no) FROM GGAFileSTEBean g";
				Query maxQuery = em.createQuery(maxQueryString);
				ArrayList<Object> maxList = (ArrayList<Object>) maxQuery
						.getResultList();
				if (maxList.get(0) != null) {
					maxNo = Integer.parseInt(maxList.get(0).toString());
				}
				String line = null;
				StringBuilder stringBuilder = new StringBuilder();
				String ls = System.getProperty("line.separator");
				
				//stringBuilder.append("START");stringBuilder.append(ls); ** changes done By Nivedita (4.7.13) as instructed By Supratim da
				
				for (int i = 0; i < inResultList.size(); i++) {
					ContainerGateInEBean c = (ContainerGateInEBean) inResultList
							.get(i);
					String containerNo = c.getContainer_no();
					String formattedContainerNo = containerNo.substring(0, 4)
							+ " "
							+ containerNo.substring(4, containerNo.length());

					String size = c.getContainer_size();
					
					//code modified by Nivedita as instructed by Supratim da 
					if(c.getContainer_size() != null){
						if(c.getContainer_size().equals("Above 40")){
						//if(c.getContainer_size() == "Above 40"){
							size = "45";
						}
					}//code modified by Nivedita as instructed by Supratim da 
					
					String starus = c.getLoading_status();
					//code added(Nivedita start)
					String newStatus;
					if(starus.equals("Load")){
						newStatus = "F" ; 
					}else{
						newStatus = "E" ; 
					}
					//code added(Nivedita end)
					Date inDate = c.getGate_in_date_time();
					String inDateSt = dmy.format(inDate);

					String agentName = c.getSical_line_name();

					/*line = formattedContainerNo + "," + size + "," + starus
							+ "," + inDateSt + "," + agentName;*/
					//code added(Nivedita start)
					line = formattedContainerNo + "," + size + "," + newStatus
							+ "," + inDateSt + "," + agentName;
					//code added(Nivedita end)
					
					stringBuilder.append(line);
					stringBuilder.append(ls);

					// INSERTION OF DATA IN TABLE : START

					GGAFileSTEBean gga = new GGAFileSTEBean();
					gga.setGga_srl_no(Integer.toString(maxNo + i + 1));
					gga.setTran_date(ModelUtil.stringToDateYYYY(dateInString));
					gga.setContainer_no(c.getContainer_no());
					
					//code modified by Nivedita as instructed by Supratim da 
					gga.setContainer_size(c.getContainer_size());
					if(c.getContainer_size() != null){
						if(c.getContainer_size().equals("Above 40")){
						//if(c.getContainer_size() == "Above 40"){
							gga.setContainer_size("45");
						}
					}//code modified by Nivedita as instructed by Supratim da 
					
					gga.setLoading_status(c.getLoading_status());
					gga.setGate_in_date_time(c.getGate_in_date_time());
					gga.setSical_in_date_time(c.getSical_in_date_time());
					gga.setParty_cd(c.getParty_cd());
					gga.setSical_line_code(c.getSical_line_code());
					gga.setSical_line_name(c.getSical_line_name());
					gga.setTerminal_operator(operator);
					gga.setImp_exp_trns(c.getImp_exp_trns());
					gga.setForeign_coastal_flag(c.getForeign_coastal_flag());
					gga.setIn_port_status(c.getIn_port_status());

					em.persist(gga);
					em.flush();

					// INSERTION OF DATA IN TABLE : END

				}
				//stringBuilder.append("END-");stringBuilder.append(inResultList.size()); //changes done By Nivedita (4.7.13) as instructed By Supratim da
				
				if (stringBuilder.length() > 0) {
					try {

						// FILE CREATION : START
						Date transDate = ModelUtil
								.stringToDateYYYY(dateInString);
						String sysDateString = yyyyMMdd.format(transDate);
						System.out.println(""+sysDateString);
						
						//file name changed to ddMMyyyy by Nivedita as instructed by Supratim da
						String year = sysDateString.substring(0,4);
						String month = sysDateString.substring(4,6);
						String day = sysDateString.substring(6,8);
						
						sysDateString =  day+month+year;
						System.out.println("gga file name : "+sysDateString);
						//file name changed to ddMMyyyy by Nivedita as instructed by Supratim da
						
						fileName = sysDateString + ".gga";
						/*String path = EjbProperties
								.getProperty("proj.server.fileUpload.dir");*/
						String path = EjbProperties
								.getProperty(EjbProperties.PROJ_SERVER_GGA_FILE_OUTBOX_DIR);// name changed by Nivedita 11 Sep 2013
						filePath = path + fileName;
						FileUtils.writeStringToFile(new File(filePath),
								stringBuilder.toString());
						ggaFile = new File(filePath);
						System.out.println("ggaFile : "+ggaFile);
						//Code added by Nivedita to store the files in a separate folder(start)
						if (ggaFile.exists()) {
							System.out.println("Directory already exists");

						} else {
							System.out.println("New Directory creation");
							ggaFile.mkdirs();
						}
						//Code added by Nivedita to store the files in a separate folder(end)
						
						// FILE CREATION : END

						// FILE RECIVE : START

						if (fileName != null) {
							try {
								gateInOut.setGgaPath(ModelUtil.getUploadFile(
										fileName, "",
										"proj.server.fileUpload.dir", ""));
							} catch (Exception e) {
								e.printStackTrace();
							}
						}

						// FILE RECEIVE : END

					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					userTransaction.commit();
				} else {
					userTransaction.commit();
					return new Object[] { "error", "No Data found" };
				}
				return new Object[] { "success", filePath, fileName };
			}
			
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
			
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object filteredShow(Object obj) {
		
		String[] ob = (String[])obj;
		
		String s=" SELECT s FROM GGAFileSTEBean s " +
				 " WHERE NVL(UPPER(TO_CHAR(s.tran_date,'dd-MM-yyyy HH24:mi:ss')),' ') LIKE ?1 " +
				 " AND NVL(UPPER(s.container_no),' ') LIKE ?2 " +
				 " AND NVL(UPPER(s.container_size),' ') LIKE ?3 " +
				 " AND NVL(UPPER(s.loading_status),' ') LIKE ?4 " +
				 " AND NVL(UPPER(TO_CHAR(s.gate_in_date_time,'dd-MM-yyyy HH24:mi:ss')),' ') LIKE ?5 " +
				 " AND NVL(UPPER(TO_CHAR(s.sical_in_date_time,'dd-MM-yyyy HH24:mi:ss')),' ') LIKE ?6 " +
				 " AND NVL(UPPER(s.sical_line_code),' ') LIKE ?7 " +
				 " AND NVL(UPPER(s.sical_line_name),' ') LIKE ?8 " +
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

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	@Override
	public Object getLatestGgaCreationDate(Object ob) {
		
		String s="SELECT MAX(g.tran_date) FROM GGAFileSTEBean g";
		Query query = em.createQuery(s);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.get(0) != null)
			return resultList.get(0);
		else
			return null;
	}

}
