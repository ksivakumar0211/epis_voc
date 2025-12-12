package model.rsm.transaction.safetyEquipments;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.rsm.master.equipmentRequired.EquipmentRequiredEBean;
import model.rsm.transaction.dgShiftingEBean.DGShiftingEBean;
import model.rsm.transaction.dgShiftingEBean.DGShiftingEBeanPK;
import model.rsm.util.FilteredSql;

@Stateless
public class SafetyEquipmentsSBean implements SafetyEquipmentsSBeanLocal, SafetyEquipmentsSBeanRemote{
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public SafetyEquipmentsSBean() {
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		04-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
   		SafetyEquipmentsEBean safetyEquipmentsEBean = (SafetyEquipmentsEBean) obj;
			
   		try {
   			em.persist(safetyEquipmentsEBean);
   			em.flush();
   			return new String[] { "success", "..."};
   		} catch (Exception e) {
    			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}
   	}

   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		SafetyEquipmentsEBean safetyEquipmentsEBean = (SafetyEquipmentsEBean) obj;
   		
   		try {
   			em.merge(safetyEquipmentsEBean);
   			em.flush();
   			return new String[] { "success", "?"};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   		
   	}

   	@Override
   	public Object delete(Object obj) {
   		try {
   			String[] strSp = ((String)obj).split(",");
  			SafetyEquipmentsEBeanPK pk = new SafetyEquipmentsEBeanPK(strSp[0], strSp[1], strSp[2]);
   			SafetyEquipmentsEBean safetyEquipmentsEBean = em.find(SafetyEquipmentsEBean.class, pk);
			if(safetyEquipmentsEBean != null)
			{
			    em.remove(safetyEquipmentsEBean);
	//		    Query query = em.createQuery("Delete from SafetyEquipmentsEBean p where p.vcn like :vcnValue");
	//		    query.setParameter("vcnValue", pk);
	//		    query.executeUpdate();
			    em.flush();
				return new String[] { "success"};
			}
			return new String[] { "unsuccess"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;

   	}

   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {
 
   		Query query = em
   				.createQuery("SELECT p FROM SafetyEquipmentsEBean p order by p.vcn"
   						//+ " WHERE p.modified_by = '" + (String)obj+ "'"
   						);
   		
     		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		04-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		String pk = (String) obj;
   		
   		SafetyEquipmentsEBean safetyEquipmentsEBean = new SafetyEquipmentsEBean();
   		safetyEquipmentsEBean = em.find(SafetyEquipmentsEBean.class, pk);
   					
   		return safetyEquipmentsEBean;
   	}
   	
   	public Object getByValues(Object obj) {
 	
   		SafetyEquipmentsEBean safetyEquipmentsEBean = (SafetyEquipmentsEBean) obj;
   		
   		String sql = "SELECT p FROM SafetyEquipmentsEBean p Where p.vcn = '"+ safetyEquipmentsEBean.getVcn()+ "'";
    			
   		if(safetyEquipmentsEBean.getImdg_un_no().length() > 0)
   			sql = sql + " AND p.imdg_un_no = '"+ safetyEquipmentsEBean.getImdg_un_no()+ "'";
   			   			
   		if(safetyEquipmentsEBean.getVcn().length() > 0)
   			sql = sql + " AND p.vcn = '"+ safetyEquipmentsEBean.getVcn()+ "'";
   		
   		if(safetyEquipmentsEBean.getEquipment_type_cd().length() > 0)
   			sql = sql + " AND p.equipment_type_cd = '"+ safetyEquipmentsEBean.getEquipment_type_cd()+ "'";
   					
   		Query query = em.createQuery(sql);
   		ArrayList<Object> resultList = (ArrayList<Object>)query.getResultList();
   		SafetyEquipmentsEBean dgShiftingEBean = (SafetyEquipmentsEBean)resultList.get(0);
   		return dgShiftingEBean;
   	}
   	
   	public ArrayList<Object> getEquipmentRequiredByValues(Object obj) {
   	 	
   		SafetyEquipmentsEBean safetyEquipmentsEBean = (SafetyEquipmentsEBean) obj;
   		
   		String sql = "SELECT p FROM SafetyEquipmentsEBean p where ";
   			
   		if(safetyEquipmentsEBean.getImdg_un_no().length() > 0)
   			sql = sql + " p.imdg_un_no = '"+ safetyEquipmentsEBean.getImdg_un_no()+ "'";
   		
   		if(safetyEquipmentsEBean.getVcn().length() > 0)
   			sql = sql + " AND p.vcn = '"+ safetyEquipmentsEBean.getVcn()+ "'";
   		
   		if(safetyEquipmentsEBean.getEquipment_type_cd().length() > 0)
   			sql = sql + " AND p.equipment_id = '"+ safetyEquipmentsEBean.getEquipment_type_cd()+ "'";

   		Query query = em.createQuery(sql);
   		ArrayList<Object> resultList = (ArrayList<Object>)query.getResultList();
   		return resultList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		04-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	@Override
   	public Object showForAdd(Object obj) {
   		Query query = em
   				.createQuery("SELECT p FROM SafetyEquipmentsEBean p");
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query
   				.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
	*
	* Method Name:			duplicatePK
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Boolean
	* Purpose:				To check duplicate pk in DataBase.
	*
	********************************************************************/
	public Boolean duplicatePK(Object obj){
		SafetyEquipmentsEBean bean = (SafetyEquipmentsEBean)obj;
		SafetyEquipmentsEBean safetyEquipmentsEBean = em.find(SafetyEquipmentsEBean.class, bean.getVcn());
		if(safetyEquipmentsEBean != null){
			return true;
		}
		return false;
	}
	
	@Override
	public Object filteredShow(String[] columnsName, String[] columnsValue) {
		return FilteredSql.filteredShow(columnsName, columnsValue, "SafetyEquipmentsEBean", em);
	}

	@Override
	public Object lookUpLocation(Object obj) {
		// TODO Auto-generated method stub
		
		String s="SELECT l FROM LocationEBean l ORDER BY l.location_name";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpVcn(Object obj) {
		String s="SELECT c FROM CalinvVCNViewEBean c ORDER BY c.vessel_name";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpUnNo(Object obj) {
		String s="SELECT p FROM DGDescriptionEBean p ";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpEquipmentType(Object obj) {
		Query query = em.createQuery(" SELECT e FROM EquipmentDetailsHeaderEBean e WHERE e.del_flag = ?1 " );
	    query.setParameter(1, "N");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

}
