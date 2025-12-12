package model.portOperation.master.containerLoad;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.master.pcsCargoTransportType.PCSCargoTransportTypeEBean;
import model.util.ModelUtil;
import model.vessel.master.country.CountryEBean;

/**
 * Session Bean implementation class ContainerLoadSBean
 */
@Stateless
public class ContainerLoadSBean implements ContainerLoadSBeanRemote, ContainerLoadSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	/**
     * Default constructor. 
     */
	public ContainerLoadSBean() {
        // TODO Auto-generated constructor stub
    }
	
	 /*********************************************************************
		*
		* Method Name:			add
		* Date of Creation:		26-APR-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To add a record in DataBase.
		*
		********************************************************************/
		@Override
		public Object add(Object obj) {
			// TODO Auto-generated method stub
			
			ContainerLoadEBean containerLoadEBean = (ContainerLoadEBean) obj;
					
			try {
				//String ctrLoadCd = ModelUtil.getMaxValPK("CT_M_CONTAINER_LOAD","CTR_LOAD_CD","CLT/",8);
				
				//containerLoadEBean.setCtr_load_cd(ctrLoadCd);
				containerLoadEBean.setDel_flag("N");
				
				em.persist(containerLoadEBean);
				em.flush();
				return new String[] { "success",containerLoadEBean.getCtr_load_cd()};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}//end of try-catch block.
		}
		
		/*********************************************************************
		*
		* Method Name:			showForAdd
		* Date of Creation:		26-APR-2012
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

			Query query = em
					.createQuery(" SELECT c FROM ContainerLoadEBean c "
							+ " WHERE c.created_by=?1 and c.created_on >=?2 "
							+ " ORDER BY c.created_on DESC ");
			query.setParameter(1, user);
			query.setParameter(2, userLastLogindate);

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();

			return resultList;
		}

		/*********************************************************************
		*
		* Method Name:			show
		* Date of Creation:		26-APR-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To display records based on query
		*
		********************************************************************/	
		@Override
		public Object show(Object obj) {
			// TODO Auto-generated method stub

			Query query = em
					.createQuery(" SELECT c FROM ContainerLoadEBean c "
							//+ " WHERE c.del_flag =?1 " 
//							+ " c.created_by=?2 "
							+ "ORDER BY c.created_on DESC ");
			
//			query.setParameter(1, "N");
//			query.setParameter(2, obj);
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

			return resultList;
		}
		
		/*********************************************************************
		*
		* Method Name:			getByPK
		* Date of Creation:		26-APR-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To retrieve a particular record by primary key
		*
		********************************************************************/	
		@Override
		public Object getByPK(Object obj) {
			// TODO Auto-generated method stub
			
			ContainerLoadEBean containerLoadEBean = new ContainerLoadEBean();
			containerLoadEBean = em.find(ContainerLoadEBean.class,(String) obj);
						
			return containerLoadEBean;
		}
		
		/*********************************************************************
		*
		* Method Name:			edit
		* Date of Creation:		26-APR-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To update/edit a record in DataBase.
		*
		********************************************************************/
		@Override
		public Object edit(Object obj) {
			// TODO Auto-generated method stub
			ContainerLoadEBean containerLoadEBean = (ContainerLoadEBean) obj;
			
			try {
				em.merge(containerLoadEBean);
				em.flush();
				return new String[] { "success",containerLoadEBean.getCtr_load_cd()};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}//end of try-catch block.
			
		}
		
		/*********************************************************************
		*
		* Method Name:			duplicatePK
		* Date of Creation:		26-APR-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Boolean
		* Purpose:				To check duplicate pk in DataBase.
		*
		********************************************************************/
		public Boolean duplicatePK(Object obj){
			
			ContainerLoadEBean containerLoadEBean = (ContainerLoadEBean) obj;
			
			Query query = em
					.createQuery(" SELECT c FROM ContainerLoadEBean c "+
									"WHERE c.ctr_load_cd = ?1 ");
			query.setParameter(1, containerLoadEBean.getCtr_load_cd());
							
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			if(resultList.size() > 0){
				return true;
			}
			else 
				return false;
		}


		/*********************************************************************
		*
		* Method Name:			delete
		* Date of Creation:		01-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To delete a record from DataBase.
		*
		********************************************************************/	
		@Override
		public Object delete(Object obj) {
			// TODO Auto-generated method stub
			
			try {
				if(((String[])obj).length == 1)
				{
					ContainerLoadEBean containerLoadEBean = em.find(ContainerLoadEBean.class, ((String[])obj)[0]);
					if(containerLoadEBean != null)
					{
					     em.remove(containerLoadEBean);
						
					}
				}
				return new String[] { "success"};
			} catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}// end of try-catch block;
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
			
			String ctr_load_cd = "%" + (String)ob[0].toUpperCase() + "%";
			String ctr_load_desc ="%" + (String)ob[1].toUpperCase() + "%";		
			String delFlagDesc = "%" + (String)ob[2].toUpperCase() + "%";
			String user = "%" + (String)ob[3].toUpperCase() + "%";
			
			Query query = em
					.createQuery("SELECT b FROM ContainerLoadEBean b"
							+" WHERE UPPER(b.ctr_load_cd) LIKE ?1"
							+" AND UPPER(b.ctr_load_desc) LIKE ?2"
							+" AND UPPER(DECODE(b.del_flag,'Y','No','N','Yes')) LIKE ?3"
							+" AND b.created_by LIKE ?4"
							+" ORDER BY b.created_on DESC");
			
			query.setParameter(1, ctr_load_cd);
			query.setParameter(2, ctr_load_desc);
			query.setParameter(3, delFlagDesc);
			query.setParameter(4, user);
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

			return resultList;
		}	
	

}
