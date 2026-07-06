package model.portOperation.transaction.cargoLogSheetFinalizationVsWise;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;
import model.vessel.common.VesselInfoEndorsementViewEBean;

/**
 * Session Bean implementation class CargoLogSheetFinalizationVsWiseSBean
 */
@Stateless
public class CargoLogSheetFinalizationVsWiseSBean implements CargoLogSheetFinalizationVsWiseSBeanRemote, CargoLogSheetFinalizationVsWiseSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    public CargoLogSheetFinalizationVsWiseSBean() {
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
		// TODO Auto-generated method stub
		String vcn = (String)obj;
		CargoLogSheetHdrEBean cargoLogSheetHdrEBean = new CargoLogSheetHdrEBean();
		String sql = "select b from CargoLogSheetHdrEBean b where vcn = '"+vcn+"'";
		Query query = em.createQuery(sql);
		@SuppressWarnings("unchecked")
		ArrayList<CargoLogSheetHdrEBean> resultList  = (ArrayList<CargoLogSheetHdrEBean>) query.getResultList();
		cargoLogSheetHdrEBean = resultList.get(0);
		//cargoLogSheetHdrEBean = em.find(CargoLogSheetHdrEBean.class,(String) obj);
					
		return cargoLogSheetHdrEBean;
	}

	@Override
	public Object edit(ArrayList<CargoLogSheetHdrEBean> list) {
		try{
			for(int i = 0;i<list.size();i++){
				CargoLogSheetHdrEBean beanToBeUpdated = list.get(i);
				beanToBeUpdated.setLog_sheet_activity("Y");
				beanToBeUpdated.setLogsheet_final("Y");
				em.merge(beanToBeUpdated);
				em.flush();
			}
			return "success";
		}catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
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
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		06-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
		String vessel_no = "%" + (String)ob[0].toUpperCase() + "%";
		String vessel_name ="%" + (String)ob[1].toUpperCase() + "%";		
//		String steamer_agent = "%" + (String)ob[2].toUpperCase() + "%";
		String finalize_flag = "%" + (String)ob[2].toUpperCase() + "%";
		String vcn = "%" + (String)ob[3].toUpperCase() + "%";
		String sailed_date_s = "%" + (String)ob[4].toUpperCase() + "%";
		String zoneId = (String)ob[6].toUpperCase() ;
				
		Query query = em
				.createQuery("SELECT b FROM POLogsheetShowViewEBean b"
						+" WHERE UPPER(NVL(b.vessel_no,' ')) LIKE ?1"
						+" AND UPPER(NVL(b.vessel_name,' ')) LIKE ?2"
//						+" AND UPPER(NVL(b.steamer_agent,' ')) LIKE ?3"
						+" AND UPPER(NVL(b.finalize_flag,' ')) LIKE ?4"
						+" AND UPPER(NVL(b.vcn,' ')) LIKE ?5 " 
						+" AND UPPER(NVL(TO_CHAR(b.sailed_date, 'DD-MM-YYYY HH24:MI'),' ')) LIKE ?6"
						+" ORDER BY b.vessel_no DESC");
//						+" ORDER BY b.sailed_date DESC");
		query.setParameter(1, vessel_no);
		query.setParameter(2, vessel_name);
//		query.setParameter(3, steamer_agent);
		query.setParameter(4, finalize_flag);
		query.setParameter(5, vcn);
		query.setParameter(6, sailed_date_s);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}	
	
	@Override
	public ArrayList<CargoLogSheetHdrEBean> getHeaderList(String vcn){
		Query query = em.createQuery("select c from CargoLogSheetHdrEBean c where c.vcn like ?1");
		query.setParameter(1, vcn);
		@SuppressWarnings("unchecked")
		ArrayList<CargoLogSheetHdrEBean> resultList = (ArrayList<CargoLogSheetHdrEBean>) query.getResultList();
		
		return resultList;
	}
	
	@Override
	public Object lookUpVesselNo(Object ob) {
		String s="SELECT c FROM POLogsheetViewEBean c ORDER BY c.vessel_name";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpVcn(Object ob) {
		String s="SELECT c " +
				"FROM VesselInfoEndorsementViewEBean c " +
				"WHERE c.zone_id=?1 " +
				"ORDER BY c.vessel_no DESC";
		Query query = em.createQuery(s);
		query.setParameter(1, ob.toString());
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public String lookupAutoVcn(String[] params) {
		// TODO Auto-generated method stub
		return null;
	}
}
