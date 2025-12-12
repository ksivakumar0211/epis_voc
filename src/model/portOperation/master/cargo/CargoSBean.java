package model.portOperation.master.cargo;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.SystemException;


import model.portOperation.agent.application.importExportApplication.ImportExportApplicationContainerDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationContainerDetailPK;
import model.portOperation.master.containerLoad.ContainerLoadEBean;
import model.portOperation.master.posCargoType.GroupDescViewEBean;
import model.portOperation.transaction.gateIn.GateInEBean;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.igm.IGMCargoDetailPK;
import model.portOperation.transaction.igm.IGMContainerDetailEBean;
import model.portOperation.transaction.igm.IGMContainerDetailPK;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.portOperation.transaction.igm.IGMHeaderPK;
import model.util.ModelUtil;

/**
 * Session Bean implementation class CargoSBean
 */
@Stateless
public class CargoSBean implements CargoSBeanRemote, CargoSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public CargoSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-APR-2012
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
				.createQuery(" SELECT c FROM CargoEBean c "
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
	* Method Name:			add
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		CargoEBean cargoEBean = (CargoEBean) obj;
				
		try {
			//String cargoCd = ModelUtil.getMaxValPK("VS_M_CARGOMST","CARGO_CD","CRG/",9);
			
			//cargoEBean.setCargo_cd(cargoCd);
			cargoEBean.setDel_flag("N");
			ArrayList<CargoDetailEBean> cargo=
					(ArrayList<CargoDetailEBean>) cargoEBean.getDetailList();
			if(cargo != null){
				for(int i=0;i<cargo.size();i++)
				{
					CargoDetailEBean cargoDetEbean=(CargoDetailEBean) cargo.get(i);
					
					cargoDetEbean.setCargo_cd(cargoEBean.getCargo_cd());
					cargoDetEbean.setCreated_by(cargoEBean.getCreated_by());
					cargoDetEbean.setCreated_on(cargoEBean.getCreated_on());
					
				}
			}
			
			em.persist(cargoEBean);
			
			em.flush();
			return new String[] { "success",cargoEBean.getCargo_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	@Override
	public Object delete(Object obj) {

		// TODO Auto-generated method stub
		
		try {
			CargoEBean headerBean = em.find(CargoEBean.class, (String)obj);
				if(headerBean != null)
				{
				  em.remove(headerBean);
				}
			 if(((String[])obj).length == 3) /* Detail Delete Section */
			{
				String detailBeanName = ((String[])obj)[2];
				
				if(detailBeanName.equals("CargoDetailEBean")) /* Cargo Detail */
				{
					CargoDetailEBean cargoDtlEBean = em.find(CargoDetailEBean.class,new CargoDetailPk(
		                        ((String[])obj)[0],((String[])obj)[1]));
					if(cargoDtlEBean != null)
					{
					  em.remove(cargoDtlEBean);
					}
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
	* Method Name:			show
	* Date of Creation:		27-APR-2012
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
				.createQuery(" SELECT c FROM CargoEBean c "						
						+ " ORDER BY c.cargo_cd DESC");
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		//CargoEBean cargoEBean = new CargoEBean();
		CargoEBean cargoEBean = em.find(CargoEBean.class,(String) obj);
			
		String q="SELECT c FROM GroupDescViewEBean c " +
				 "WHERE c.short_name=?1" ;
		
		Query query = em.createQuery(q);
		query.setParameter(1, cargoEBean.getMan_cargo_cd());
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList(); 
		GroupDescViewEBean groupDescViewObj = (GroupDescViewEBean)resultList.get(0);
		cargoEBean.setGroup_desc(groupDescViewObj.getDescript())	;
		
		ModelUtil.loadData(cargoEBean.getDetailList());
		
		return cargoEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		CargoEBean cargoEBean = (CargoEBean) obj;
		
		try {
			if(cargoEBean.getDetailList() != null){
				ArrayList cargoList = (ArrayList)cargoEBean.getDetailList();
				for(int i = 0;i<cargoEBean.getDetailList().size();i++){
					CargoDetailEBean detail = (CargoDetailEBean)cargoList.get(i);
					if(detail.getCargo_cd() == null || detail.getCargo_uom() == null){
						detail.setCargo_cd(cargoEBean.getCargo_cd());
						detail.setCreated_by(cargoEBean.getCreated_by());
						detail.setCreated_on(cargoEBean.getCreated_on());
						detail.setModified_by(cargoEBean.getModified_by());
						detail.setModified_on(cargoEBean.getModified_on());
					}
					detail.setCreated_by(cargoEBean.getCreated_by());
					detail.setCreated_on(cargoEBean.getCreated_on());
					detail.setModified_by(cargoEBean.getModified_by());
					detail.setModified_on(cargoEBean.getModified_on());
				}
			}
			em.merge(cargoEBean);
			em.flush();
			return new String[] { "success",cargoEBean.getCargo_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateCargoTypeLookup
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateCargoTypeLookup(Object obj) {
		Query query = em
				.createQuery("SELECT ct "
						+ " FROM POScargoTypeEBean ct where ct.del_flag=?1 ");
					//	+ "ORDER BY ct.cargo_type_desc");
		query.setParameter(1, "N");

		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}

	@Override
	public Object lookUpGroupDesc(Object obj) {
		//Query query = em.createQuery("SELECT c FROM TabDetPCSEBean c WHERE c.tabtype='CC' ORDER BY c.short_name ");
		Query query = em.createQuery("SELECT c FROM GroupDescViewEBean c ORDER BY c.short_name ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	@Override
	public Object lookUpSubGroupDesc(Object obj) {
		//Query query = em.createQuery("SELECT c FROM TabDetPCSEBean c WHERE c.tabtype='CC' ORDER BY c.short_name ");
		Query query = em.createQuery("SELECT c FROM POScargoTypeEBean c ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	@Override
	public Object lookUpUOMCargo(Object obj) {
		//Query query = em.createQuery("SELECT c FROM TabDetPCSEBean c WHERE c.tabtype='CC' ORDER BY c.short_name ");
		Query query = em.createQuery("SELECT c FROM UOMEBean c ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	
}
