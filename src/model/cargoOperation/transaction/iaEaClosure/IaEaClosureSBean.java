package model.cargoOperation.transaction.iaEaClosure;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.NotSupportedException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.cargoOperation.transaction.igmEgmClosure.IgmEgmViewEBean;
import model.util.ModelUtil;
import model.view.IaEaClosureEditViewEBean;
import model.view.IaEaClosureShowNewViewEBean;




/**
 * Session Bean implementation class IaEaClosureSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class IaEaClosureSBean implements IaEaClosureSBeanRemote, IaEaClosureSBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext
	EntityManager em;	
	@Resource private UserTransaction userTransaction;
	
    public IaEaClosureSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-APR-2012
	* Author Name:			Priyanka Bhattacharyya
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("rawtypes")
	@Override
	public Object add(Object ob) {
		// TODO Auto-generated method stub
		Object[] obj=(Object[]) ob;
		IaEaClosureDummyHdrEBean iaEaHdr = (IaEaClosureDummyHdrEBean) obj[0];
    
		try {
			
			// Detail Starts
			userTransaction.begin();
			if(iaEaHdr.getIaEabean() != null)
			{
				ArrayList iaEaDtlList = (ArrayList)iaEaHdr.getIaEabean();
				
				for(int srl = 0;iaEaDtlList != null && srl < iaEaDtlList.size();srl++)
				{
					IaEaClosureEBean iaEaDtlEbean = (IaEaClosureEBean)iaEaDtlList.get(srl);
					iaEaDtlEbean.setVessel_no(iaEaHdr.getVesselNo());
					iaEaDtlEbean.setZone_id(obj[1].toString());
					em.persist(iaEaDtlEbean);
					em.flush();
					
				}
			
			}
			userTransaction.commit();
			return new String[] { "success",iaEaHdr.getVesselNo()};	
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}
    
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Priyanka Bhattacharyya
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("rawtypes")
	@Override
	public Object edit(Object ob) {
		// TODO Auto-generated method stub
		
//		IaEaClosureDummyHdrEBean iaEaHdr = (IaEaClosureDummyHdrEBean) obj;
		Object[] obj=(Object[]) ob;
		IaEaClosureDummyHdrEBean iaEaHdr = (IaEaClosureDummyHdrEBean) obj[0];
		
		try {
			
			// Detail Starts
			
			userTransaction.begin();
			if(iaEaHdr.getIaEabean() != null)
			{
				ArrayList iaEaDtlList = (ArrayList)iaEaHdr.getIaEabean();
				
				for(int srl = 0;iaEaDtlList != null && srl < iaEaDtlList.size();srl++)
				{
					IaEaClosureEBean iaEaDtlEbean = (IaEaClosureEBean)iaEaDtlList.get(srl);
					iaEaDtlEbean.setVessel_no(iaEaHdr.getVesselNo());
					iaEaDtlEbean.setZone_id(obj[1].toString());
					em.merge(iaEaDtlEbean);
					em.flush();
					
				}
			
			}
			userTransaction.commit();
				
			return new String[] { "success",iaEaHdr.getVesselNo()};	
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		30-APR-2012
	* Author Name:			Priyanka Bhattacharyya
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object delete(Object obj) {

		try {
			String q= " DELETE FROM IaEaClosureEBean i "+
					  " WHERE i.vessel_no=?1 ";
			
			Query query = em.createQuery(q);
			query.setParameter(1, obj);
			query.executeUpdate();
			return obj;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}

	}
	
	/*********************************************************************
	*
	* Method Name:			deleteDtl
	* Date of Creation:		30-APR-2012
	* Author Name:			Priyanka Bhattacharyya
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object deleteDtl(Object obj) {
		
	try {
		userTransaction.begin();
		String pk= obj.toString();
		IaEaClosureEBean iaEa=(IaEaClosureEBean) em.find(IaEaClosureEBean.class, pk);
		em.remove(iaEa);
		
		userTransaction.commit();
		return new String[] {"success", pk};
	} catch (Exception e) {
		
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
		String eMsg=getErrorOracle(e);
		if(eMsg==null)
			eMsg=e.getMessage();
		return new String[] { "err", eMsg };
	}
}
	
    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-APR-2012
	* Author Name:			Priyanka Bhattacharyya
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		27-APR-2012
	* Author Name:			Priyanka Bhattacharyya
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		
		
//		IaEaClosureDummyHdrEBean header= new IaEaClosureDummyHdrEBean();
//		
//		String q= " SELECT i from IaEaClosureEBean i "+
//				  " where i.vessel_no=?1 ";
//		
//		Query query = em.createQuery(q);
//		query.setParameter(1, obj);
//		@SuppressWarnings("unchecked")
//		ArrayList<IaEaClosureEBean> detailList= (ArrayList<IaEaClosureEBean>) query.getResultList();
//		
//		if(detailList.size() >0)
//		{
//			IaEaClosureEBean detail=(IaEaClosureEBean) detailList.get(0);
//			
//			header.setVesselNo(detail.getVessel_no());
//			header.setVesselName(detail.getVesselNameDesc());
//			header.setStAgent(detail.getCha_name());
//		}
//			
//		header.setIaEabean(detailList);
//		return header;
		try {
			IaEaClosureShowNewViewEBean header=(IaEaClosureShowNewViewEBean) em.find(IaEaClosureShowNewViewEBean.class, obj.toString());
		return header;
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-APR-2012
	* Author Name:			Priyanka Bhattacharyya.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Add
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		return null;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		21-MAY-2012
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
		
		
		/*String iaEa =  (String)ob[0].toUpperCase() ;
		String chaName =  (String)ob[1].toUpperCase() ;
		String cargoName = (String)ob[2].toUpperCase() ;
		String filedQty =  (String)ob[3].toUpperCase() ;
		String filedUom =  (String)ob[4].toUpperCase() ;
		String filedQtyMt =  (String)ob[5].toUpperCase() ;
//		String assPkgs =  (String)ob[6].toUpperCase() ;
		String filedFobCif =  (String)ob[6].toUpperCase() ;
		String actQty =  (String)ob[7].toUpperCase() ;
		String actUom =  (String)ob[8].toUpperCase() ;
		String actQtyMt =  (String)ob[9].toUpperCase() ;
//		String actPkgs =  (String)ob[11].toUpperCase() ;
		String actFobCif =  (String)ob[10].toUpperCase() ;
		String zoneId =  (String)ob[12];*/
		
		String vessel_no =  (String)ob[0].toUpperCase() ;
		String vessel_name =  (String)ob[1].toUpperCase() ;
		String arrival_date =  (String)ob[2].toUpperCase() ;
		String sailed_dt =  (String)ob[3].toUpperCase() ;
		String zoneId =  (String)ob[5];
				
		/*String s=" SELECT i" +
				 " FROM IaEaClosureEBean i "+
				 " LEFT JOIN i.cargo c " +
				 " LEFT JOIN i.filedUom f " +
				 " LEFT JOIN i.actualUom a " +
				 " WHERE UPPER(NVL(i.ia_ea_no,' ')) LIKE ?1 "+
				 " AND UPPER(NVL(i.cha_name,' ')) LIKE ?2 "+
				 " AND UPPER(NVL(c.cargo_cd_desc,' ')) LIKE ?3 "+
				// " AND UPPER(NVL(i.filed_quantity,' ')) LIKE ?4 "+
				 " AND UPPER(NVL(f.uom_desc,' ')) LIKE ?5 "+
				// " AND UPPER(NVL(i.filed_qty_mt,' ')) LIKE ?6 "+
				// " AND UPPER(NVL(i.filed_fob_cif,' ')) LIKE ?7 "+
				// " AND UPPER(NVL(i.actual_quantity,' ')) LIKE ?8 "+
				 " AND UPPER(NVL(a.uom_desc,' ')) LIKE ?9 "+
				// " AND UPPER(NVL(i.actual_qty_mt,' ')) LIKE ?10 "+
				// " AND UPPER(NVL(i.actual_fob_cif,' ')) LIKE ?11 "+
				 " AND UPPER(NVL(i.zone_id,' ')) LIKE ?12 "+
 				 " ORDER BY i.ia_ea_no DESC ";*/
		
		String s = " SELECT i "+
				   " FROM IaEaClosureShowNewViewEBean i "+
				   " WHERE UPPER(NVL(i.vessel_no,' ')) LIKE ?1 "+
				   " AND UPPER(NVL(i.vessel_name,' ')) LIKE ?2 "+
				   " AND UPPER(NVL(TO_CHAR(i.arrival_date,'dd-MM-yyyy'),' ')) LIKE ?3 "+
				   " AND UPPER(NVL(TO_CHAR(i.sailed_dt,'dd-MM-yyyy'),' ')) LIKE ?4 "+
				   " AND UPPER(NVL(i.zone_id,' ')) LIKE ?5 "+
	 			   " ORDER BY i.vessel_no DESC ";
		
		Query query = em.createQuery(s);
			/*query.setParameter(1, iaEa);
			query.setParameter(2, chaName);
			query.setParameter(3, cargoName);
			//query.setParameter(4, filedQty);
			query.setParameter(5, filedUom);
			//query.setParameter(6, filedQtyMt);
			//query.setParameter(7, filedFobCif);
			//query.setParameter(8, actQty);
			query.setParameter(9, actUom);
			//query.setParameter(10, actQtyMt);
			//query.setParameter(11, actFobCif);
*/
		query.setParameter(1, vessel_no);
		query.setParameter(2, vessel_name);
		query.setParameter(3, arrival_date);
		query.setParameter(4, sailed_dt);
		query.setParameter(5, zoneId);
		
													
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		
		return resultList;
		
   		}

   	/*********************************************************************
	*
	* Method Name:			lookUpVesselNo
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	

	@Override
	public Object lookUpVesselNo(Object obj) {
		
		Query query = em.createQuery(" SELECT i " +
									 " FROM IaEaClosureVslViewEBean i " +
									 " WHERE NVL(DECODE(SUBSTR(i.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " +
									 " ORDER BY i.vessel_no DESC");
		query.setParameter(1, obj.toString());
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	
	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : starts//
	
		public String lookUpAutoVesselNo(String[] params){
			
			String s="SELECT vessel_no,vessel_name,st_agent,TO_CHAR(anchorage_date,'dd-MM-yyyy'),vcn " +
					"FROM IaEaClosureVslViewEBean i " +
					"where ( UPPER(i.vessel_no) like UPPER(:vessel_no) ) " +
					" AND NVL(DECODE(SUBSTR(i.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE :zoneId " +
					"ORDER BY i.vessel_no DESC";
			return ModelUtil.getAutoCompleteLOV(em,s,params);	
		}
		
	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : ends//
		
	/*********************************************************************
	*
	* Method Name:			populateDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Cargo Detail according to VCN
	*
	********************************************************************/	
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public Object populateAddDtl(Object ob)
	{
		String vslNo=ob.toString();
		
		String q= "SELECT i FROM IgmEgmViewEBean i" +
				" WHERE i.vessel_no=?1";
		
		Query query = em.createQuery(q);
		query.setParameter(1, vslNo);
		ArrayList<IgmEgmViewEBean> resultList = (ArrayList<IgmEgmViewEBean>) query.getResultList();
		ArrayList newList=new ArrayList();
		for(int i=0;i<resultList.size();i++)
		{
      
			IaEaClosureEBean iaEa= new IaEaClosureEBean();
			IgmEgmViewEBean view=(IgmEgmViewEBean) resultList.get(i);
			
			//Map View field with table field : IgmEgmViewEBean with IgmEgmViewEBean :starts
			//"ia_ea_no,agent_name,vessel_name,cargo_cd_desc,igm_sb_no,igm_date_s,line_no,sub_line_no,quantity_weight,original_fob_cif,quantity_uom,application_type,vessel_no,cargo_cd"
			//"ia_ea_no,cha_name,vesselNameDesc,cargoNameDesc,igm_sb_cust_dclr_no,igm_sb_cust_dclr_date_s,igm_sb_cust_dclr_line_no,igm_sb_cust_dclr_sub_line_no,igm_sb_cust_dclr_quantity,original_fob_cif,actual_quantity,iaEaFlagDesc,vessel_no,cargo_cd"
			//Map View field with table field : IgmEgmViewEBean with IgmEgmViewEBean :ends
			
			iaEa.setVessel_no(view.getVessel_no());
			iaEa.setVesselNameDesc(view.getVessel_name());
			iaEa.setCargo_cd(view.getCargo_cd());
			iaEa.setCargoNameDesc(view.getCargo_cd_desc());
			iaEa.setIa_ea_no(view.getIa_ea_no());
			iaEa.setCha_name(view.getAgent_name());
//			iaEa.setIgm_sb_cust_dclr_no(view.getIgm_sb_no());
			iaEa.setIgm_sb_cust_dclr_date_s(view.getIgm_date_s());
			iaEa.setIgm_sb_cust_dclr_sub_line_no(view.getLine_no());
			iaEa.setIgm_sb_cust_dclr_quantity(view.getQuantity_weight());
			
			iaEa.setActual_fob_cif(view.getActual_fob_cif());
			iaEa.setFiled_fob_cif(view.getFiled_fob_cif());
			iaEa.setActual_qty_mt(view.getActual_quantity_mt());//commented by Ayan//AGAIN OPENED
			//iaEa.setActual_qty_mt(view.getActual_quantity());// Added by Ayan//COMMENTED
			iaEa.setFiled_qty_mt(view.getQuantity_weight());
			iaEa.setActual_quantity(view.getActual_quantity());
			iaEa.setFiled_quantity(view.getFiled_quantity());
			iaEa.setFiled_uom(view.getQuantity_uom());
			iaEa.setFiled_uom_desc(view.getUom_desc());
			
			iaEa.setActual_uom_desc(view.getUom_desc());
			iaEa.setActual_uom(view.getQuantity_uom());
			iaEa.setAssNoOfPackages(view.getNo_of_packages());
			iaEa.setActualNoOfPackages(view.getActual_no_of_packages());
			iaEa.setCfsNo(view.getCfs_no());
			iaEa.setCfsDate_s(view.getCfs_date_s());
			iaEa.setSbNo(view.getSb_no());
			iaEa.setSbDate_s(view.getSb_date_s());
			iaEa.setIgmNo(view.getIgm_no());
			iaEa.setIgmDate_s(view.getIgm_date_s());
			iaEa.setConsignee(view.getConsignee_exporter_code());
			iaEa.setOrgDesPort(view.getOrg_des_port());
			iaEa.setForeignCostal(view.getForeign_costal());
			iaEa.setShipStoreFlg(view.getShip_store_flg());	
			
			/* Added by Soumita on 30.07.2013 as instructed by Subhabrata Da */
			iaEa.setAssess_qty(view.getAssess_qty());
			iaEa.setAssess_st(view.getAssess_st());
			iaEa.setAssess_total(view.getAssess_total());
			iaEa.setActual_qty(view.getActual_qty());
			iaEa.setActual_st(view.getActual_st());
			iaEa.setActual_total(view.getActual_total());
			iaEa.setRefund_qty(view.getRefund_qty());
			iaEa.setRefund_st(view.getRefund_st());
			iaEa.setRefund_total(view.getRefund_total());
			/* Adding Ends : Soumita */
			
			
			iaEa.setIaEaFlagDesc(view.getApplication_type());
			if(iaEa.getIaEaFlagDesc()!=null)
			{
				if(iaEa.getIaEaFlagDesc().equalsIgnoreCase("Import"))
						{
							iaEa.setIa_ea_flag("I");
						}
				else if(iaEa.getIaEaFlagDesc().equalsIgnoreCase("Export"))
						{
							iaEa.setIa_ea_flag("E");
						}
				else if(iaEa.getIaEaFlagDesc().equalsIgnoreCase("Transhipment"))
						{
							iaEa.setIa_ea_flag("T");
						}
			}
				
			newList.add(iaEa);
		}

		return newList;
	}	
	
	
	/*********************************************************************
	*
	* Method Name:			readOnlyDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Cargo Detail according to VCN
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object readOnlyDtl(Object ob)
	{
		String q= " select count(i) "+
				  " from "+
				  " WharfageEndorsementHeaderEBean a,IaEaClosureEBean i "+
				  " where a.appl_no=i.ia_ea_no " +
				  " and i.ia_ea_no=?1 ";
		
		Query query = em.createQuery(q);
		query.setParameter(1, ob);
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		if(resultList.get(0)!=null)
		{
			int count=Integer.parseInt(resultList.get(0).toString());
			return count;
		}
		else
			return 0;
	}	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
	*
	********************************************************************/	
	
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
	public Object getConvertedQuantity(Object ob) {
		Object[] obj=(Object[]) ob;
		String s="SELECT PO_PROCESS_PKG.FUNC_GET_UNIT_CONV_FACTOR('U/1',?1,?2)FROM DUAL";
		Query query = em.createNativeQuery(s);
		query.setParameter(1, obj[0].toString());
		query.setParameter(2, obj[4].toString());
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		double converter=Double.parseDouble(holder.get(0).toString());
		double quantity=1;
		try {
			quantity = Double.parseDouble(obj[1].toString());
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		double quantityMt=1;
		try {
			quantityMt = Double.parseDouble(obj[2].toString());
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		double convertedQuantity=0;
		DecimalFormat df = new DecimalFormat("##############.###");
		
		if(obj[3].toString().equals("1"))
		{
			convertedQuantity=quantity*converter;
		}
		
		if(obj[3].toString().equals("2"))
		{
			convertedQuantity=quantityMt/converter;
		}
		
		return df.format(convertedQuantity);
	}

	/*********************************************************************
   	*
   	* Method Name:			batchEndorse
   	* Date of Creation:		26-AUG-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/	
	@Override
	public Object batchEndorse(Object obj) {
		// TODO Auto-generated method stub

		try {
			userTransaction.begin();
			IaEaClosureEBean header=(IaEaClosureEBean) obj;
			String date = ModelUtil.dateYYYYToString(new Date());
			callProcess(header.getVessel_no(),date,header.getCreated_by(),header.getZone_id());
			userTransaction.commit();
			return new String[] {"success"};
		}catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (RollbackException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (HeuristicMixedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (HeuristicRollbackException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	/*********************************************************************
	* @author 	: 			Soumita Chanda 
	* Method Name:			callProcess
	* Date of Creation:		26-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To call process
	*
	********************************************************************/
	
	public String callProcess(String vesselNo,String endorseDate,String userId,String zone) {

		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;		
		/*String edNo = eNo;
		String eDt = eDate;
		
		String user = userId;*/

		try {
			cs = conn.prepareCall("{call PO_PROCESS_PKG.proc_wharfage_endorse_batch(?,?,?,?)}");
			cs.setString(1,vesselNo);
			cs.setString(2,endorseDate);
			cs.setString(3, userId);
			cs.setString(4, zone);
			cs.executeUpdate();	
			cs.close();
			conn.close();
			return null;
		} catch (Exception ex) {
			ex.printStackTrace();
			return new String(ex.toString());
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
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDtl
	* Date of Creation:		27-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Cargo Detail according to VCN
	*
	********************************************************************/	
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public Object populateEditDtl(Object ob)
	{
		String vslNo=ob.toString();
		
		String q= "SELECT i FROM IaEaClosureEditViewEBean i" +
				" WHERE i.vessel_no=?1";
		
		Query query = em.createQuery(q);
		query.setParameter(1, vslNo);
		ArrayList<IaEaClosureEditViewEBean> resultList = (ArrayList<IaEaClosureEditViewEBean>) query.getResultList();
		ArrayList newList=new ArrayList();
		for(int i=0;i<resultList.size();i++)
		{
      
			IaEaClosureEBean iaEa= new IaEaClosureEBean();
			IaEaClosureEditViewEBean view=(IaEaClosureEditViewEBean) resultList.get(i);
			
						
			iaEa.setVessel_no(view.getVessel_no());
			iaEa.setVesselNameDesc(view.getVessel_name());
			iaEa.setCargo_cd(view.getCargo_cd());
			iaEa.setCargoNameDesc(view.getCargo_cd_desc());
			iaEa.setIa_ea_no(view.getIa_ea_no());
			iaEa.setCha_name(view.getAgent_name());
			iaEa.setIgm_sb_cust_dclr_sub_line_no(view.getLine_no());
			iaEa.setIgm_sb_cust_dclr_quantity(view.getQuantity_weight());
			
			iaEa.setActual_fob_cif(view.getActual_fob_cif());
			iaEa.setFiled_fob_cif(view.getFiled_fob_cif());
			iaEa.setActual_qty_mt(view.getActual_quantity_mt());
			iaEa.setFiled_qty_mt(view.getQuantity_weight());
			iaEa.setActual_quantity(view.getActual_quantity());
			iaEa.setFiled_quantity(view.getFiled_quantity());
			iaEa.setFiled_uom(view.getQuantity_uom());
			iaEa.setFiled_uom_desc(view.getUom_desc());
			
			iaEa.setActual_uom_desc(view.getUom_desc());
			iaEa.setActual_uom(view.getQuantity_uom());
			iaEa.setAssNoOfPackages(view.getNo_of_packages());
			iaEa.setActualNoOfPackages(view.getActual_no_of_packages());
			iaEa.setCfsNo(view.getCfs_no());
			iaEa.setSbNo(view.getSb_no());
			iaEa.setIgmNo(view.getIgm_no());
			iaEa.setConsignee(view.getConsignee_exporter_code());
			iaEa.setOrgDesPort(view.getOrg_des_port());
			iaEa.setForeignCostal(view.getForeign_costal());
			iaEa.setShipStoreFlg(view.getShip_store_flg());	
			
			iaEa.setAssess_st(view.getAssess_st());
			iaEa.setAssess_total(view.getAssess_total());
			iaEa.setActual_st(view.getActual_st());
			iaEa.setActual_total(view.getActual_total());
			iaEa.setRefund_st(view.getRefund_st());
			iaEa.setRefund_total(view.getRefund_total());
			iaEa.setEndorsement_no(view.getEndorsement_no());
			iaEa.setRemarks(view.getRemarks());
			
			
			
			iaEa.setIaEaFlagDesc(view.getApplication_type());
			if(iaEa.getIaEaFlagDesc()!=null)
			{
				if(iaEa.getIaEaFlagDesc().equalsIgnoreCase("Import"))
						{
							iaEa.setIa_ea_flag("I");
						}
				else if(iaEa.getIaEaFlagDesc().equalsIgnoreCase("Export"))
						{
							iaEa.setIa_ea_flag("E");
						}
				else if(iaEa.getIaEaFlagDesc().equalsIgnoreCase("Transhipment"))
						{
							iaEa.setIa_ea_flag("T");
						}
			}
				
			newList.add(iaEa);
		}

		return newList;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		30-AUG-2013
	* Author Name:			Soumita Chanda
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getGridDetail(Object obj) {
		try {
			IaEaClosureEditViewEBean header=(IaEaClosureEditViewEBean) em.find(IaEaClosureEditViewEBean.class, obj.toString());
			return header;
			} catch (Exception e) {
				e.printStackTrace();
				String eMsg=getErrorOracle(e);
				if(eMsg==null)
					eMsg=e.getMessage();
				return new String[] { "err", eMsg };
			}
	
	}
}
