package model.containerOperations.transaction.containerMovement;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.util.ModelUtil;
import model.vessel.transaction.berthPilotageMovementMod.BerthPilotageMovementModPOJO;




/**
 * Session Bean implementation class ContainerGateOutSBean
 */
@Stateless
public class ContainerMovementSBean implements ContainerMovementSBeanRemote, ContainerMovementSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public ContainerMovementSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		ContainerMovementEBean bean = (ContainerMovementEBean) obj;
		String status = bean.getContainerStatus();
		String entrydate=bean.getEntry_datetime();
		String splitData[] =status.split(" ");
		bean.setContainer_size(splitData[0]);
		bean.setLoading_status(splitData[1]);
		
		bean.setMovement_date_s(entrydate);  //ModelUtil.stringToDateTimeYYYY(entrydate)
	
				
		try {
			String cargoMoveId = ModelUtil.getMaxValPK("CT_T_CONTAINER_MOVEMENT","container_move_id","CONTM/",20);
			bean.setContainer_move_id(cargoMoveId);
//			Query query = em.createNativeQuery(" select EPISVOC.CT_PROCESS_PKG.GN_CHIT_CODE_GEN_FN "+
//					 " ('GO', 'CT_T_CONTAINER_IN_PORT_AREA', "+
//					 " 'CHIT_NO',6,sysdate) from dual " );
//
//			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//			
//			bean.setChit_no(resultList.get(0).toString());
//		
			em.persist(bean);
			em.flush();
			return new String[] { "success",bean.getContainer_move_id()};
			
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
	* Method Name:			lookupContainer
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@SuppressWarnings("unchecked")
	public Object lookupContainer(Object obj) {
		// TODO Auto-generated method stub
		
		String q= " select nvl(A.CONTAINER_NO,' '),nvl(A.CONTAINER_SIZE ||' '||LOADING_STATUS,' ') as STATUS,nvl(A.VESSEL_NO,' '), " +
				  " nvl(B.VESSEL_NAME,' '),nvl(A.IA_EA_NO,' '),nvl(A.CARGO_CODE,' '),nvl(C.CARGO_CD_DESC,' '), "+
			      " nvl(A.BAGS,' '),nvl(to_char(A.QUANTITY),' '),nvl(A.VEHICLE_NO,' '),nvl(A.FROM_LOC_ID,' '),nvl(A.TO_LOC_ID,' '),nvl(A.CHIT_NO,' '),nvl(A.PARTY_CD,' '),nvl(D.agent_nm,' ')," +
			      " nvl(A.SICAL_LINE_CODE,' '),nvl(A.SICAL_LINE_NAME,' ') "+
			      " from   CT_T_CONTAINER_IN_PORT_AREA A, vs_vsinfo_vw B, VS_M_CARGOMST_1VW C , PO_MH_AGENT D "+
			      " where  A.IN_PORT_STATUS = 'Y' "+
			      " and    A.PARTY_CD = D.PARTY_CD "+
			      " and    A.VESSEL_NO = B.VESSEL_NO(+) "+
			      " and    A.CARGO_CODE = C.CARGO_CD(+) ";
		
		Query query = em.createNativeQuery(q);
		//query.setParameter(1, "%"+obj+"%");
		ArrayList<Object> resultlist= (ArrayList<Object>) query.getResultList();
		ArrayList<ContainerMovementEBean> list =new ArrayList<ContainerMovementEBean>();
		for(int i=0;resultlist!=null && i<resultlist.size();i++)
		{
			ContainerMovementEBean bean = new ContainerMovementEBean();
			bean=(ContainerMovementEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultlist.get(i),new String[]{"container_no","containerStatus","vessel_no","vesselName","ia_ea_no","cargo_code","cargoDesc","bags","quantity","vehicle_no","from_loc_id","to_loc_id","chit_no","party_cd","party_name","sical_line_code","sical_line_name"},ContainerMovementEBean.class.getName());
			list.add(bean);	
			
		}
		return list;
	}
	
    /*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		ContainerMovementEBean eBean = (ContainerMovementEBean) obj;
		
//		contGateInEBean.setReffer_cont_flg("N");
//		contGateInEBean.setPort_out_through("G");
//		contGateInEBean.setIn_port_status("N");
		
		try {
			em.merge(eBean);
			em.flush();
			return new String[] { "success",eBean.getContainer_move_id()};
		}catch (Exception e) {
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
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete records 
	*
	********************************************************************/	

	@Override
	public Object delete(Object obj) {
			try{
				ContainerGateInEBean contGateInEBean=(ContainerGateInEBean) em.find(ContainerGateInEBean.class, obj.toString());
				em.remove(contGateInEBean);
				return new String[] {"success", obj.toString()};
			}
	   		catch (Exception e) {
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
	* Method Name:			show
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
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
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		ContainerMovementEBean eBean = new ContainerMovementEBean();
		eBean = em.find(ContainerMovementEBean.class,(String) obj);
		
		String fromloc = eBean.getFrom_location();
		String toloc = eBean.getTo_location();
		String cargocd = eBean.getCargo_code();
		if(cargocd==null)
		{
			cargocd=" ";
		}
		String s="SELECT loc.location_name FROM LocationEBean loc WHERE loc.del_flag='N' and loc.location_cd='"+fromloc+"' ";
		Query locquery = em.createQuery(s);
		
		ArrayList<Object> holder= (ArrayList<Object>) locquery.getResultList();

		eBean.setLocationName(holder.get(0).toString());
		
		
		s="SELECT loc.location_name FROM LocationEBean loc WHERE loc.del_flag='N' and loc.location_cd='"+toloc+"' ";
		Query locquery1 = em.createQuery(s);
		
		holder= (ArrayList<Object>) locquery1.getResultList();

		eBean.setToLocationName(holder.get(0).toString());
		
		s="SELECT c.cargo_cd_desc FROM VS_M_CARGOMST_1VW c WHERE c.active_flag='Y' and c.cargo_cd='"+cargocd+"' ";
		Query cargoquery1 = em.createNativeQuery(s);
		
		holder= (ArrayList<Object>) cargoquery1.getResultList();
        if(holder.size()!=0)
        {
			if( holder.get(0)==null)
			{
				eBean.setCargoDesc(" ");
			}
       
			else
				eBean.setCargoDesc(holder.get(0).toString());
        }
        else
        	eBean.setCargoDesc(" ");
		
//		contGateInEBean.setFrom_loc_id("LOC/10");
//		contGateInEBean.setFromLocationName("GATE IN(ADMISSION)");
//		contGateInEBean.setTo_loc_id("LOC/11");
//		contGateInEBean.setToLocationName("GATE OUT");
//		if(contGateInEBean.getEir()==null){
//				contGateInEBean.setEir("0");
//			}
		return eBean;
	}
	
//	/*********************************************************************
//	*
//	* Method Name:			getByContainerNo
//	* Date of Creation:		28-NOV-2012
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		Object
//	* Outputs:				Object
//	* Purpose:				To retrieve a particular record by primary key
//	*
//	********************************************************************/	
//	
//	@Override
//	public Object getByContainerNo(Object obj) {
//		// TODO Auto-generated method stub
//		
//		String params=(String) obj;
//		String q= " Select c from ContainerGateInEBean c where c.container_no=?1 and c.in_port_status = 'Y' ";
//		Query query = em.createQuery(q);
//		query.setParameter(1, params);
//		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//		if(holder.size()>0)
//		{
//			ContainerGateInEBean c = (ContainerGateInEBean) holder.get(0);
//			c.setGate_out_date_time(new Date());
//			c.setImp_exp_trns("I");
//			c.setTo_loc_id("LOC/11");
//			c.setToLocationName("Gate Out");
//			//c.setVehicle_no("T");
//			
//			return c;
//		}
//		else
//			return null;
//	}
	
	
	
	
	@SuppressWarnings("unchecked")
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];
		
//		 DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy HH:mm"); 
//         String currentdate = datetime.format(userLastLogindate);
//         System.out.println("currentdate : "+currentdate);
//     	try {
//     		userLastLogindate=(Date) datetime.parse(currentdate);
//			} catch (ParseException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}

		Query query = em
				.createQuery(" SELECT c FROM ContainerMovementEBean c "
						+ " WHERE c.created_on >= ?1 ");
		query.setParameter(1,userLastLogindate);

		
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	    String s="";
	    ContainerMovementEBean bean = new ContainerMovementEBean();
	    ArrayList<ContainerMovementEBean> list  = new ArrayList<ContainerMovementEBean>();
		for(int i=0;resultList!=null && i<resultList.size();i++ )
		{
			
			bean = (ContainerMovementEBean)resultList.get(i);
			String fromloc = bean.getFrom_location();
			String toloc = bean.getTo_location();
			String cargocd = bean.getCargo_code();
			if(cargocd==null)
			{
				cargocd=" ";
			}
			s="SELECT loc.location_name FROM LocationEBean loc WHERE loc.del_flag='N' and loc.location_cd='"+fromloc+"' ";
			Query locquery = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) locquery.getResultList();

			bean.setLocationName(holder.get(0).toString());
			
			
			s="SELECT loc.location_name FROM LocationEBean loc WHERE loc.del_flag='N' and loc.location_cd='"+toloc+"' ";
			Query locquery1 = em.createQuery(s);
			
			holder= (ArrayList<Object>) locquery1.getResultList();

			bean.setToLocationName(holder.get(0).toString());
			
			s="SELECT c.cargo_cd_desc FROM VS_M_CARGOMST_1VW c WHERE c.active_flag='Y' and c.cargo_cd='"+cargocd+"' ";
			Query cargoquery1 = em.createNativeQuery(s);
			
			holder= (ArrayList<Object>) cargoquery1.getResultList();
	        if(holder.size()!=0)
	        {
				if( holder.get(0)==null)
				{
					bean.setCargoDesc(" ");
				}
	       
				else
					bean.setCargoDesc(holder.get(0).toString());
	        }
	        else
	        	bean.setCargoDesc(" ");
			
			list.add(bean);
			
		}
		
		return list;
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		04-JUL-2012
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
		
		String queryStr ="Select c from ContainerMovementEBean c "
						+ " WHERE NVL(UPPER(c.chit_no),' ') LIKE ?1 "
						+ " AND NVL(UPPER(c.container_no),' ') LIKE ?2 ";
				
	
		Query query = em.createQuery(queryStr);
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
			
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
	
	@Override
	public Object validateContainer(Object ob) {
		
		String sql="SELECT PO_PROCESS_PKG.PO_VALIDATE_CONT_NO('"+ob.toString()+"') FROM DUAL";
		Query query=em.createNativeQuery(sql);
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String queryString="";
		
		if(!result.isEmpty())
			queryString=result.get(0).toString();
		
		return queryString;
	}
	/*********************************************************************
	*
	* Method Name:			lookupToLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupToLocation(Object obj) {
		
		String s="";
		
//		if(obj.toString().equals(""))
//		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' and loc.location_cd='LOC/11' ORDER BY LOCATION_NAME ASC";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
//		else
//		{
//			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' AND loc.location_cd!=?1 ";
//			Query query = em.createQuery(s);
//			query.setParameter(1, obj);
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//
//			return holder;
//		}
		
//	}
	
	/*********************************************************************
	*
	* Method Name:			lookupFromLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupFromLocation(Object obj) {
		
		String s="";
		
		if(obj.toString().equals(""))
		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' ORDER BY LOCATION_NAME ASC";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		else
		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' AND loc.location_cd!=?1 ORDER BY LOCATION_NAME ASC";
			Query query = em.createQuery(s);
			query.setParameter(1, obj);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		
	}
	/*********************************************************************
	*
	* Method Name:			lookupVslNo
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupVslNo(Object obj) {
		
		String s="";
		
		//s="SELECT vsl FROM VesselNoEBean vsl WHERE vsl.del_flag='N' ";
		s="SELECT vsl FROM ContainerVesselInfoEBean vsl ORDER BY VESSEL_NAME ASC";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupAgent(Object obj) {
		
		String s="";
		
		s="SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag='N' ORDER BY AGENT_NM ASC";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPort
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupPort(Object obj) {
		
		String s="";
		
		s="SELECT p FROM PortEBean p WHERE p.del_flag='N' ORDER BY PORT_NM ASC";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupCargo
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupCargo(Object obj) {
		
		String s="";
		
		s="SELECT c FROM CargoEBean c WHERE c.del_flag='N' ORDER BY CARGO_CD_DESC ASC";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLine
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupLine(Object obj) {
		
		String s="";
		
		s="SELECT s FROM SicalLineEBean s ORDER BY SICAL_LINE_NAME ASC";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-NOV-2012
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

	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To check container no is exsists in db or not
	*
	********************************************************************/	
	
	@Override
	public Boolean chkForExsistingContainerNo(Object ob) {
		
		ContainerGateInEBean obj = (ContainerGateInEBean)ob;
		
		Query query = em.createQuery(" SELECT c FROM ContainerGateInEBean c "
						+ " WHERE c.container_no = ?1 and c.in_port_status = ?2 ");
		
		query.setParameter(1, obj.getContainer_no());
		query.setParameter(2, "Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size()>0){
			return true;
		}else return false;
		
	}

	
}

