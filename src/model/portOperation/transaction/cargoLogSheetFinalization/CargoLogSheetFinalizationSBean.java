package model.portOperation.transaction.cargoLogSheetFinalization;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TemporalType;

import model.portOperation.transaction.cargologsheet.CargoLogSheetCargoDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetCargoDetailPK;
import model.portOperation.transaction.cargologsheet.CargoLogSheetContainerDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetContainerDetailPK;
import model.portOperation.transaction.cargologsheet.CargoLogSheetGangDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetGangDetailPK;
import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetStoppageDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetStoppageDetailPK;
import model.util.ModelUtil;

/**
 * Session Bean implementation class CargoLogSheetFinalizationSBean
 */
@Stateless
public class CargoLogSheetFinalizationSBean implements CargoLogSheetFinalizationSBeanRemote, CargoLogSheetFinalizationSBeanLocal {

	 /**
     * Default constructor. 
     */
	@PersistenceContext 	
	EntityManager em;
	
    public CargoLogSheetFinalizationSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		CargoLogSheetHdrEBean header=(CargoLogSheetHdrEBean) obj;
		try 
		{
			String pk = ModelUtil.getMaxValPK("PO_TH_LOGSHEET_TR","LOG_SHEET_NO","LOG/",10);
			header.setLog_sheet_no(pk);
			header.setLog_sheet_activity("N");
			header.setLog_sheet_closer("N");
			
			/*********************************
			 * Cargo Detail : Start
			 *********************************/
			if(header.getCargo() != null)
			{
				ArrayList<CargoLogSheetCargoDetailEBean> cargoList=(ArrayList<CargoLogSheetCargoDetailEBean>) header.getCargo();
				for(int i=0;i<cargoList.size();i++)
				{
					CargoLogSheetCargoDetailEBean cargoBean=(CargoLogSheetCargoDetailEBean) cargoList.get(i);
					String cargoPk=Integer.toString(i+1);
					cargoBean.setCargo_log_srlno(cargoPk);
					cargoBean.setLog_sheet_no(header.getLog_sheet_no());
					cargoBean.setCreated_by(header.getCreated_by());
					cargoBean.setCreated_on(header.getCreated_on());
				}
			}
			/*********************************
			 * Cargo Detail : End
			 *********************************/
			
			/*********************************
			 * Gang Detail : Start
			 *********************************/
			
			if(header.getCargo() != null)
			{
				ArrayList<CargoLogSheetGangDetailEBean> gangList=(ArrayList<CargoLogSheetGangDetailEBean>) header.getGang();
				for(int i=0;i<gangList.size();i++)
				{
					CargoLogSheetGangDetailEBean gangBean=(CargoLogSheetGangDetailEBean) gangList.get(i);
					String gangPk=Integer.toString(i+1);
					gangBean.setGang_log_srlno(gangPk);
					gangBean.setLog_sheet_no(header.getLog_sheet_no());
					gangBean.setCreated_by(header.getCreated_by());
					gangBean.setCreated_on(header.getCreated_on());
				}
			}
			
			/*********************************
			 * Gang Detail : End
			 *********************************/
			
			/*********************************
			 * Container Detail : Start
			 *********************************/
			
			if(header.getContainer() != null)
			{
				ArrayList<CargoLogSheetContainerDetailEBean> containerList=(ArrayList<CargoLogSheetContainerDetailEBean>) header.getContainer();
				for(int i=0;i<containerList.size();i++)
				{
					CargoLogSheetContainerDetailEBean containerBean=(CargoLogSheetContainerDetailEBean) containerList.get(i);
					String containerPk=Integer.toString(i+1);
					containerBean.setCont_log_srlno(containerPk);
					containerBean.setLog_sheet_no(header.getLog_sheet_no());
					containerBean.setCreated_by(header.getCreated_by());
					containerBean.setCreated_on(header.getCreated_on());
				}
			}
			
			/*********************************
			 * Container Detail : End
			 *********************************/
			
			/*********************************
			 * Stoppage Detail : Start
			 *********************************/
			
			if(header.getStoppage() != null)
			{
				ArrayList<CargoLogSheetStoppageDetailEBean> stoppageList=(ArrayList<CargoLogSheetStoppageDetailEBean>) header.getStoppage();
				for(int i=0;i<stoppageList.size();i++)
				{
					CargoLogSheetStoppageDetailEBean stoppageBean=(CargoLogSheetStoppageDetailEBean) stoppageList.get(i);
					String stoppagePk=Integer.toString(i+1);
					stoppageBean.setSft_stop_log_srlno(stoppagePk);
					stoppageBean.setLog_sheet_no(header.getLog_sheet_no());
					stoppageBean.setCreated_by(header.getCreated_by());
					stoppageBean.setCreated_on(header.getCreated_on());
				}
			}
			
			/*********************************
			 * Stoppage Detail : End
			 *********************************/
			em.persist(header);
			em.flush();
			return new String[] {"success", pk};
			
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object edit(Object obj) {
		CargoLogSheetHdrEBean header=(CargoLogSheetHdrEBean) obj;
		try 
		{
			String pk = header.getLog_sheet_no();
			header.setLog_sheet_closer("N");
			
			
			em.merge(header);
			em.flush();
			return new String[] {"success", pk};
			
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object delete(Object obj) {
		try {
			String pk=obj.toString();
			CargoLogSheetHdrEBean header=(CargoLogSheetHdrEBean) em.find(CargoLogSheetHdrEBean.class, pk);
			em.remove(header);
			return new String[] {"success", pk};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object show(Object obj) {
//		String showPageQuery="SELECT c FROM CargoLogSheetHdrEBean c";
//		Query query = em.createQuery(showPageQuery);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//		return resultList;
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		try {
			String pk=obj.toString();
			CargoLogSheetHdrEBean header=(CargoLogSheetHdrEBean) em.find(CargoLogSheetHdrEBean.class, pk);
			
			ModelUtil.loadData(header.getCargo());//Cargo Detail
			ModelUtil.loadData(header.getGang());//Gang Detail
			ModelUtil.loadData(header.getContainer());//Container Detail
			ModelUtil.loadData(header.getStoppage());//Stoppage Detail
			ModelUtil.loadData(header.getEquipment());//Equipment Detail
			ModelUtil.loadData(header.getPassenger());//Passenger Detail
			ModelUtil.loadData(header.getTanker());//Tanker Detail
			ModelUtil.loadData(header.getEmployee());//Employee Detail
			ModelUtil.loadData(header.getContainerSummary());//Container Summary Detail
			
			return header;
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object lookUpShift(Object ob) {
		String s="SELECT c FROM CHLPShiftEBean c";//this.getQuery("3", "EQL");
		Query query = em.createQuery(s);
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpLocation(Object ob) {
		String s="SELECT l FROM LocationEBean l";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpCalinvVcn(Object ob) {
		String s="SELECT c FROM CalinvVCNViewEBean c";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpBergeVcn(Object ob) {
		String s="SELECT b FROM BergeVCNViewEBean b";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpUom(Object ob) {
		String s="SELECT u FROM UOMEBean u";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object deleteCargo(Object ob) {
		try {
			String[] pk=(String[]) ob;
			CargoLogSheetCargoDetailEBean cargo=(CargoLogSheetCargoDetailEBean) 
													em.find(CargoLogSheetCargoDetailEBean.class, 
														new CargoLogSheetCargoDetailPK(pk[0],pk[1]));
			em.remove(cargo);
			return new String[] {"success", pk[0]};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object deleteGang(Object ob) {
		try {
			String[] pk=(String[]) ob;
			CargoLogSheetGangDetailEBean gang=(CargoLogSheetGangDetailEBean) 
												em.find(CargoLogSheetGangDetailEBean.class, 
													new CargoLogSheetGangDetailPK(pk[0],pk[1]));
			em.remove(gang);
			return new String[] {"success", pk[0]};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object deleteContainer(Object ob) {
		try {
			String[] pk=(String[]) ob;
			CargoLogSheetContainerDetailEBean container=(CargoLogSheetContainerDetailEBean) 
															em.find(CargoLogSheetContainerDetailEBean.class, 
																new CargoLogSheetContainerDetailPK(pk[0],pk[1]));
			em.remove(container);
			return new String[] {"success", pk[0]};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object deleteStoppage(Object ob) {
		try {
			String[] pk=(String[]) ob;
			CargoLogSheetStoppageDetailEBean stoppage=(CargoLogSheetStoppageDetailEBean) 
														em.find(CargoLogSheetStoppageDetailEBean.class, 
															new CargoLogSheetStoppageDetailPK(pk[0],pk[1]));
			em.remove(stoppage);
			return new String[] {"success", pk[0]};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	private int getMaxCargoSerialNumber(String logSheetNumber)
	{
		String s="SELECT MAX(cargo.cargo_log_srlno) " +
				"FROM CargoLogSheetCargoDetailEBean cargo " +
				"WHERE cargo.log_sheet_no=?1 " ;
				
		Query query = em.createQuery(s);
		query.setParameter(1, logSheetNumber);
		
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNumber=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNumber = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxSerialNumber;
	}
	
	private int getMaxGangSerialNumber(String logSheetNumber)
	{
		String s="SELECT MAX(gang.gang_log_srlno) " +
				"FROM CargoLogSheetGangDetailEBean gang " +
				"WHERE gang.log_sheet_no=?1 " ;
				
		Query query = em.createQuery(s);
		query.setParameter(1, logSheetNumber);
		
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNumber=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNumber = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxSerialNumber;
	}
	
	private int getMaxContainerSerialNumber(String logSheetNumber)
	{
		String s="SELECT MAX(cont.cont_log_srlno) " +
				"FROM CargoLogSheetContainerDetailEBean cont " +
				"WHERE cont.log_sheet_no=?1 " ;
				
		Query query = em.createQuery(s);
		query.setParameter(1, logSheetNumber);
		
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNumber=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNumber = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxSerialNumber;
	}
	
	private int getMaxStoppageSerialNumber(String logSheetNumber)
	{
		String s="SELECT MAX(stoppage.sft_stop_log_srlno) " +
				"FROM CargoLogSheetStoppageDetailEBean stoppage " +
				"WHERE stoppage.log_sheet_no=?1 " ;
				
		Query query = em.createQuery(s);
		query.setParameter(1, logSheetNumber);
		
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNumber=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNumber = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxSerialNumber;
	}
	
	private String getQuery(String queryId,String queryType)
	{
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";
		String query="";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			Statement stmt1 = conn.createStatement();

			ResultSet rs1 = pstmt.executeQuery(sql);
			while(rs1!=null && rs1.next()){
				query = rs1.getString(1);
			}
			rs1.close();
			stmt1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		return query;
	}

	@Override
	public Object lookUpIaEaNumnber(Object ob) {
		String s="SELECT i FROM ImportExportApplicationViewEBean i";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpBgaId(Object ob) {
		String s="SELECT g FROM GangAllocationViewEBean g";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpReason(Object ob) {
		String s="SELECT r FROM ReasonMasterEBean r";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object filteredShow(Object ob) {
		
		String[] param = (String[])ob;
		
		String logSheetNo= param[0].toString();
		if(logSheetNo.equals(""))
			logSheetNo=logSheetNo+"%";
		else
			logSheetNo="%"+logSheetNo+"%";
		
		String vesselNo= param[1].toString();
		if(vesselNo.equals(""))
			vesselNo=vesselNo+"%";
		else
			vesselNo="%"+vesselNo+"%";
		
		String logSheetDateString= param[2].toString();
		if(logSheetDateString.equals(""))
			logSheetDateString=logSheetDateString+"%";
		else
			logSheetDateString="%"+logSheetDateString+"%";
		
		String shift= param[3].toString();
		if(shift.equals(""))
			shift=shift+"%";
		else
			shift="%"+shift+"%";
		
		String location= param[4].toString();
		if(location.equals(""))
			location=location+"%";
		else
			location="%"+location+"%";
		
		String activity=param[5].toString();
		activity=activity+"%";
		
		String workCommence=param[6].toString();
		if(workCommence.equals(""))
			workCommence=workCommence+"%";
		else
			workCommence="%"+workCommence+"%";
		
		String workFinish=param[7].toString();
		if(workFinish.equals(""))
			workFinish=workFinish+"%";
		else
			workFinish="%"+workFinish+"%";
		
		
		Query query = null;
		String q="SELECT c " +
				"FROM CargoLogSheetHdrEBean c " +
				"LEFT JOIN c.shiftBean sh " +
				"LEFT JOIN c.locationBean loc " +
				"LEFT JOIN c.calinvVcn vcn " +
				"WHERE NVL(UPPER(c.log_sheet_no),' ') LIKE ?1 " +
				"AND NVL(UPPER(vcn.vessel_no),' ') LIKE ?2 " +
				"AND NVL(UPPER(TO_CHAR(c.logsheet_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?3 " +
				"AND NVL(UPPER(sh.shift_name),' ') LIKE ?4 " +
				"AND NVL(UPPER(loc.location_name),' ') LIKE ?5 " +
				"AND NVL(UPPER(DECODE(c.log_sheet_activity,'Y','Finalize','N','Non Finalize')),' ') LIKE ?6 " +
				"AND NVL(UPPER(TO_CHAR(c.work_commence_time,'dd-MM-yyyy HH24:mi')),' ') LIKE ?7 " +
				"AND NVL(UPPER(TO_CHAR(c.work_finish_time,'dd-MM-yyyy HH24:mi')),' ') LIKE ?8 " +
				"ORDER BY c.created_on DESC";
		
			query = em.createQuery(q);
			query.setParameter("1", logSheetNo.toUpperCase());
			query.setParameter("2", vesselNo.toUpperCase());
			query.setParameter("3", logSheetDateString.toUpperCase());
			query.setParameter("4", shift.toUpperCase());
			query.setParameter("5", location.toUpperCase());
			query.setParameter("6", activity.toUpperCase());
			query.setParameter("7", workCommence.toUpperCase());
			query.setParameter("8", workFinish.toUpperCase());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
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
	
}
