package model.equipment.master.equipdetails;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import model.util.ModelUtil;

/**
 * Session Bean implementation class EquipmentDetailsSBean
 */
@Stateless
public class EquipmentDetailsSBean implements EquipmentDetailsSBeanRemote, EquipmentDetailsSBeanLocal {

	
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
    /**
     * Default constructor. 
     */
    public EquipmentDetailsSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		10-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
    
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		     EquipmentDetailsHeaderEBean  equipHeaderEBean = (EquipmentDetailsHeaderEBean)obj;
		
       try {
			
//			String equpTypeCd = ModelUtil.getMaxValPK("EQ_MH_EQUIP_TYPE","EQUIP_TYPE_CD","EQT/",10);
//			
//			equipHeaderEBean.setEquip_type_cd(equpTypeCd);
	
			equipHeaderEBean.setDel_flag("N");
						
			// Detail
			
			if(equipHeaderEBean.getEquipmentDeatil() != null)
			{
				ArrayList equipDetaillList = (ArrayList)equipHeaderEBean.getEquipmentDeatil();
				for(int srl = 0;equipDetaillList != null && srl < equipDetaillList.size();srl++)
				{
					EquipmentDetailsDetailEBean equipDetailEBean = (EquipmentDetailsDetailEBean)equipDetaillList.get(srl);					
					equipDetailEBean.setEquip_type_cd(equipHeaderEBean.getEquip_type_cd());					
					equipDetailEBean.setDel_flag("N");
					/* Hard Code Start */
					equipDetailEBean.setStatus("A");         //?????
					equipDetailEBean.setCreated_by("A0001");
					equipDetailEBean.setCreated_on(new Date());
					/* Hard Code End */
					
				}
			}
			em.persist(equipHeaderEBean);
			em.flush();
			
			return new String[] { "success",equipHeaderEBean.getEquip_type_cd()};	
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	
	  /*********************************************************************
		*
		* Method Name:			edit
		* Date of Creation:		10-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To edit a record in DataBase.
		*
		********************************************************************/	
	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		EquipmentDetailsHeaderEBean  equipHeaderEBean = (EquipmentDetailsHeaderEBean) obj;
		
		try{			
			String equipTypeCd = equipHeaderEBean.getEquip_type_cd();			
			
			//Details
			ArrayList equipmentDetailslList = (ArrayList)equipHeaderEBean.getEquipmentDeatil();
			if(equipmentDetailslList != null)
			{	
				for(int srl = 0;equipmentDetailslList !=null && srl < equipmentDetailslList.size();srl++)
				{					
					EquipmentDetailsDetailEBean equipDetailEBean = (EquipmentDetailsDetailEBean)equipmentDetailslList.get(srl);
					
					if(equipDetailEBean.getEquip_type_cd() == null || equipDetailEBean.getEquip_type_cd().equals(""))
					{					
						equipDetailEBean.setEquip_type_cd(equipTypeCd);						
						/* Hard Code Start */
						equipDetailEBean.setStatus("A");
						equipDetailEBean.setDel_flag("N");
						equipDetailEBean.setCreated_by("A0001");
						equipDetailEBean.setCreated_on(new Date());
						/* Hard Code End */
					}else{
						if(equipHeaderEBean.getDel_flag().equals("Y"))
						{
							equipDetailEBean.setDel_flag("Y");
						}
					}
				}// end of for loop.
			}// end of if block.
			
			em.merge(equipHeaderEBean);
			em.flush();

			return new String[] { "success", equipTypeCd};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.		
	}

	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		10-MAY-2012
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
				EquipmentDetailsHeaderEBean  equipHeaderEBean = em.find(EquipmentDetailsHeaderEBean.class, ((String[])obj)[0]);
				
				if(equipHeaderEBean != null)
				{
				  em.remove(equipHeaderEBean);
				}
			}
			else 
			{
				EquipmentDetailsDetailEBean equipDetailEBean = em.find(EquipmentDetailsDetailEBean.class,new EquipmentDetailsDetailPK(
	                        ((String[])obj)[0],((String[])obj)[1])
				                            	);
				if(equipDetailEBean != null)
				{
					em.remove(equipDetailEBean);
				}
			}		
			// end of outer most if-else block.
			
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;		
	}

	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		10-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
        String ob = (String)obj;	

		Query query = em.createQuery(" SELECT d FROM EquipmentDetailsHeaderEBean d WHERE d.del_flag = 'N' ORDER BY d.created_on DESC ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}

	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		10-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		EquipmentDetailsHeaderEBean  equipHeaderEBean  = new EquipmentDetailsHeaderEBean();
		equipHeaderEBean = em.find(EquipmentDetailsHeaderEBean.class, (String) obj);
		
		ModelUtil.loadData(equipHeaderEBean.getEquipmentDeatil());
	
		return equipHeaderEBean;		
	}	

	@Override
	public Object populateUOMLookup() {
		Query query = em.createQuery(" SELECT u FROM UOMEBean u WHERE u.del_flag = ?1 " );
	    query.setParameter(1, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}


}
