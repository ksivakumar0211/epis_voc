package model.rsm.transaction.iftdgnBasic;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.rsm.transaction.dgShiftingEBean.DGShiftingEBean;
import model.rsm.transaction.dgShiftingEBean.DGShiftingEBeanPK;
import model.rsm.transaction.iftdgnConsignment.IFTDGNConsignmentEBean;
import model.rsm.transaction.iftdgnConsignment.IFTDGNConsignmentXml;
import model.rsm.util.FilteredSql;
import model.rsm.util.JaxbUtil;
import model.util.EjbProperties;
import model.util.ModelUtil;

@Stateless
public class IFTDGNBasicSBean implements IFTDGNBasicSBeanLocal, IFTDGNBasicSBeanRemote{
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public IFTDGNBasicSBean() {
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
   		IFTDGNBasicEBean iftdgnBasicEBean = (IFTDGNBasicEBean) obj;
   		String fileName = iftdgnBasicEBean.getIftdgn().getPath();
   		
   		String username = iftdgnBasicEBean.getCreated_by();
   		Date date = iftdgnBasicEBean.getCreated_on();
   		String caCodeNotFoundError = "";
   		try {
	   		IFTDGNBasicXml iftdgnBasicXml = (IFTDGNBasicXml)JaxbUtil.xmlToObjects(fileName, "IFTDGNHeader", IFTDGNBasicXml.class).get(0);
	   		iftdgnBasicEBean = IFTDGNBasicXml.toIFTDGNBasicEBean(iftdgnBasicXml);
	   		iftdgnBasicEBean.setCreated_by(username);
	   		iftdgnBasicEBean.setCreated_on(date);
	   		
	   		if(iftdgnBasicEBean.getVcn()!= null && iftdgnBasicEBean.getVcn().trim().length() == 0){
	   			return new String[] { "err", "no VCN in IFTDGN xml"};
	   		}
	   		
	   		if(iftdgnBasicEBean.getVcn()== null){
	   			return new String[] { "err", "no VCN in IFTDGN xml"};
	   		}
	   		
	   		ArrayList<Object> consignObjList = JaxbUtil.xmlToObjects(fileName, "Consignment", IFTDGNConsignmentXml.class);
	   		Set <String> caCodeSet = new HashSet <String>();
	   		
	   		
	   		for(int i = 0; i < consignObjList.size(); i++){
	   			IFTDGNConsignmentXml iftdgnConsignmentXml = (IFTDGNConsignmentXml)consignObjList.get(i);
	   			IFTDGNConsignmentEBean iftdgnConsignmentEBean = iftdgnConsignmentXml.toIFTDGNConsignmentEBean(iftdgnConsignmentXml);
	   			iftdgnConsignmentEBean.setVcn(iftdgnBasicEBean.getVcn());
	   			iftdgnConsignmentEBean.setIgm_number(iftdgnBasicEBean.getIgm_number());
	   			
		    			
		   		DGShiftingEBeanPK dgShiftingEBeanPK = new DGShiftingEBeanPK(iftdgnConsignmentEBean.getVcn(), iftdgnConsignmentEBean.getUn_imdg_number());
		   		DGShiftingEBean	dgShiftingEBean = em.find(DGShiftingEBean.class, dgShiftingEBeanPK);
		   		
		   		if(iftdgnConsignmentEBean.getCa_code() != null && iftdgnConsignmentEBean.getCa_code().trim().length() == 0){
		   			return new String[] { "err", "No ca code in Consignment(s) of IFTDGN xml i.e. an error in IFTDGN (PCS)"};
		   		}
		   		
		   		if(iftdgnConsignmentEBean.getCa_code() == null){
		   			return new String[] { "err", "No ca code in Consignment(s) of IFTDGN xml i.e. an error in IFTDGN (PCS)"};
		   		}
		   		caCodeSet.add(iftdgnConsignmentEBean.getCa_code());
		   		   		
		   		
		   		if(dgShiftingEBean == null){
		   			dgShiftingEBean = new DGShiftingEBean();
		   			dgShiftingEBean.setVcn(iftdgnConsignmentEBean.getVcn());
		   	   		dgShiftingEBean.setImdg_un_no(iftdgnConsignmentEBean.getUn_imdg_number());
		   	   		dgShiftingEBean.setCa_code_pcs(iftdgnConsignmentEBean.getCa_code());
		   	    	em.persist(dgShiftingEBean);
		   		}
		   		else{
		   			dgShiftingEBean.setCa_code_pcs(iftdgnConsignmentEBean.getCa_code());
		   			em.merge(dgShiftingEBean);
		   		}
	   			em.persist(iftdgnConsignmentEBean);
	   		}
	   		
	   		if(caCodeSet.size() != consignObjList.size()){
	   			return new String[] { "err", "Duplicate ca code in IFTDGN xml"};
	   		}
   			em.persist(iftdgnBasicEBean);
   			em.flush();
   			return new String[] { "success", "..."};
   		} catch (Exception e) {
    			e.printStackTrace();
    			em.clear();
   			return new String[] { "err", caCodeNotFoundError + e.getMessage() };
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
   		IFTDGNBasicEBean iftdgnBasicEBean = (IFTDGNBasicEBean) obj;
   		
   		try {
   			em.merge(iftdgnBasicEBean);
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
   			String pk = (String)obj;
 			IFTDGNBasicEBean iftdgnBasicEBean = em.find(IFTDGNBasicEBean.class, pk);
			if(iftdgnBasicEBean != null)
			{
			    em.remove(iftdgnBasicEBean);
			    //Remove consignments
			    //Query query = em.createQuery("Delete from SELECT p FROM IFTDGNConsignmentEBean p where p.vcn=" + pk);
			    //IFTDGNConsignmentEBean iftdgnConsignmentEBean = new IFTDGNConsignmentEBean();
			    //iftdgnConsignmentEBean.setVcn(pk);
			    //em.remove(iftdgnConsignmentEBean);
			    
			    Query query = em.createQuery("Delete from IFTDGNConsignmentEBean p where p.vcn like :vcnValue");
			    query.setParameter("vcnValue", pk);
			    query.executeUpdate();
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
   				.createQuery(" SELECT p FROM IFTDGNBasicEBean p "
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
   		
   		IFTDGNBasicEBean iftdgnBasicEBean = new IFTDGNBasicEBean();
   		iftdgnBasicEBean = em.find(IFTDGNBasicEBean.class, pk);
   					
   		return iftdgnBasicEBean;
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
   		
   		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT c FROM IFTDGNBasicEBean c "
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
	* Method Name:			duplicatePK
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Boolean
	* Purpose:				To check duplicate pk in DataBase.
	*
	********************************************************************/
	public Boolean duplicatePK(Object obj){
		IFTDGNBasicEBean bean = (IFTDGNBasicEBean)obj;
		IFTDGNBasicEBean iftdgnBasicEBean = em.find(IFTDGNBasicEBean.class, bean.getVcn());
		if(iftdgnBasicEBean != null){
			return true;
		}
		return false;
	}
	
	@Override
	public String duplicateVCN(Object obj){
		IFTDGNBasicEBean bean = (IFTDGNBasicEBean)obj;
		
		IFTDGNBasicEBean iftdgnBasicEBean = (IFTDGNBasicEBean) obj;
   		String fileName = iftdgnBasicEBean.getIftdgn().getPath();

   		try {
	   		IFTDGNBasicXml iftdgnBasicXml = (IFTDGNBasicXml)JaxbUtil.xmlToObjects(fileName, "IFTDGNHeader", IFTDGNBasicXml.class).get(0);
	   		iftdgnBasicEBean = IFTDGNBasicXml.toIFTDGNBasicEBean(iftdgnBasicXml);
		
	   		IFTDGNBasicEBean iftdgnBasicEBeanOld = em.find(IFTDGNBasicEBean.class, iftdgnBasicEBean.getVcn());
	   		if(iftdgnBasicEBeanOld != null){
	   			return iftdgnBasicEBean.getVcn();
	   		}
		}catch(Exception ex){
			ex.printStackTrace();
		}
		return "Not Found";
	}
	

	@Override
	public Object filteredShow(String[] columnsName, String[] columnsValue) {
		return FilteredSql.filteredShow(columnsName, columnsValue, "IFTDGNBasicEBean", em);
	}

}
