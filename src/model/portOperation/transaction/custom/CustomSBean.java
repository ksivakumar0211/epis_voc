package model.portOperation.transaction.custom;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.cargoOccupancy.CargoOccupancyDetailEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyEquipmentDetailEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyHeaderEBean;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.igm.IGMCargoDetailPK;
import model.portOperation.transaction.igm.IGMContainerDetailEBean;
import model.portOperation.transaction.igm.IGMContainerDetailPK;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.portOperation.transaction.igm.IGMHeaderPK;
import model.util.ModelUtil;

/**
 * Session Bean implementation class CustomSBean
 */
@Stateless
public class CustomSBean implements CustomSBeanRemote, CustomSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
    public CustomSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	

	@Override
	public Object add(Object obj) 
	{
		// TODO Auto-generated method stub
		try
		{
			String custom_doc_id = ModelUtil.getMaxValPK("PO_TH_CUSTOM_DOC","CUSTOM_DOC_ID","CUST/",10);
			
			CustomHeaderEBean header=(CustomHeaderEBean) obj;
			header.setCustom_doc_id(custom_doc_id);
			header.setCustom_dec_activity("F");
			header.setCustom_dec_closure("N");
			//em.persist(header);
			
			ArrayList<CustomCargoDetailEBean> cargo=
				(ArrayList<CustomCargoDetailEBean>) header.getCustomCargo();
			
			//Cargo
			if(cargo != null)
			{
				for(int i=0;i<cargo.size();i++)
				{
					CustomCargoDetailEBean cargoEbean=(CustomCargoDetailEBean) cargo.get(i);
					
					cargoEbean.setCustom_doc_id(header.getCustom_doc_id());
					String srlNo = Integer.toString(i+1);
					cargoEbean.setSrl_no(srlNo);
				}
			}
			
			//Container
			ArrayList<CustomContDetailEBean> container=
				(ArrayList<CustomContDetailEBean>) header.getCustomContainer();
			if(container != null)
			
			{
				for(int i=0;i<container.size();i++)
				{
					CustomContDetailEBean contEBean=(CustomContDetailEBean) container.get(i);
					
					contEBean.setCustom_doc_id(header.getCustom_doc_id());
					String srlNo = Integer.toString(i+1);
					contEBean.setSrl_no(srlNo);
				}
			}
			
			em.persist(header);
			return new String[] { "success",header.getCustom_doc_id()};
					}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		
		return null;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}



	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		22-SEPTEMBER-2012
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
		
		String custom_doc_id = "%" + (String)ob[0].toUpperCase() + "%";
		String custom_doc_no ="%" + (String)ob[1].toUpperCase() + "%";		
		String custom_doc_app_dt_s = "%" + (String)ob[2].toUpperCase() + "%";
		String custom_house_id = "%" + (String)ob[3].toUpperCase() + "%";
		String purposeDesc = "%" + (String)ob[4].toUpperCase() + "%";
		String vcn_no = "%" + (String)ob[5].toUpperCase() + "%";
		String user = "%" + (String)ob[6].toUpperCase() + "%";
		
				
		Query query = em
				.createQuery("SELECT b FROM CustomHeaderEBean b"
						+" WHERE UPPER(NVL(b.custom_doc_id,' ')) LIKE ?1"
						+" AND UPPER(NVL(b.custom_doc_no,' ')) LIKE ?2"
						+" AND UPPER(NVL(TO_CHAR(b.custom_doc_app_dt, 'DD-MM-YYYY'),' ')) LIKE ?3"
						+" AND UPPER(NVL(b.custom_house_id,' ')) LIKE ?4"
						+" AND UPPER(DECODE(b.purpose,'I','Import','E','Export')) LIKE ?5"
						+" AND UPPER(NVL(b.vcn_no,' ')) LIKE ?6"
						+" AND b.created_by LIKE ?7"
						+" ORDER BY b.created_on DESC");
		
		query.setParameter(1, custom_doc_id);
		query.setParameter(2, custom_doc_no);
		query.setParameter(3, custom_doc_app_dt_s);
		query.setParameter(4, custom_house_id);
		query.setParameter(5, purposeDesc);
		query.setParameter(6, vcn_no);
		query.setParameter(7, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		String pk=obj.toString();
		
		CustomHeaderEBean headerEBean = new CustomHeaderEBean();
		headerEBean = em.find(CustomHeaderEBean.class,pk);

		ModelUtil.loadData(headerEBean.getCustomCargo());
		
		ModelUtil.loadData(headerEBean.getCustomContainer());
		return headerEBean ;
	}
	
	@Override
	public Object edit(Object obj) {
		
		try {
			CustomHeaderEBean header=(CustomHeaderEBean) obj;
			header.setCustom_dec_activity("F");
			header.setCustom_dec_closure("N");
			
			// CARGO DETAIL
			if(header.getCustomCargo() != null)
			{
				
				@SuppressWarnings("rawtypes")
				ArrayList cargoList= (ArrayList) header.getCustomCargo();
				for(int i=0;i<cargoList.size();i++)
				{
					CustomCargoDetailEBean cargo=(CustomCargoDetailEBean) cargoList.get(i);
					int maxSrlNo = getPKMaxVal("","PO_TD_CUSTOM_DOC_CAR","SRL_NO");
					if(cargo.getCustom_doc_id()==null || cargo.getCustom_doc_id().length() < 1)
					{
						
						//int srl=i+1;
						//String srlStr=Integer.toString(srl);
						cargo.setCustom_doc_id(header.getCustom_doc_id());
						cargo.setSrl_no(Integer.toString(maxSrlNo));
						cargo.setCreated_by(header.getCreated_by());
						cargo.setCreated_on(header.getCreated_on());
					}
					cargo.setModified_by(header.getModified_by());
					cargo.setModified_on(header.getModified_on());
					
					
				}
			}
			
			// CONTAINER DETAIL
			if(header.getCustomContainer() != null)
			{
				
				@SuppressWarnings("rawtypes")
				ArrayList containerList= (ArrayList) header.getCustomContainer();
				for(int i=0;i<containerList.size();i++)
				{
					CustomContDetailEBean cont=(CustomContDetailEBean) containerList.get(i);
					int maxSrlNo = getPKMaxVal("","PO_TD_CUSTOM_DOC_CONT","SRL_NO");
					if(cont.getCustom_doc_id()==null || cont.getCustom_doc_id().length() < 1)
					{
						
						//int srl=i+1;
						//String srlStr=Integer.toString(srl);
						cont.setCustom_doc_id(header.getCustom_doc_id());
						cont.setSrl_no(Integer.toString(++maxSrlNo));
						cont.setCreated_by(header.getCreated_by());
						cont.setCreated_on(header.getCreated_on());
					}
					cont.setModified_by(header.getModified_by());
					cont.setModified_on(header.getModified_on());
					
					
				}
			}
			
			em.merge(header);
			em.flush();
			return new String[] {"success", header.getCustom_doc_id()};
			
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}
	
	@Override
	public Object delete(Object obj) {
		try{
			if(((String[])obj).length == 1){
			String pk=obj.toString();
			CustomHeaderEBean header=(CustomHeaderEBean) em.find(CustomHeaderEBean.class, pk);
			em.remove(header);
			//return new String[] {"success", pk};
			}
			else if(((String[])obj).length == 3) /* Detail Delete Section */
			{
				String detailBeanName = ((String[])obj)[2];
				
				if(detailBeanName.equals("CustomCargoDetailEBean")) /* Cargo Detail */
				{
					CustomCargoDetailEBean cargoDtlEBean = em.find(CustomCargoDetailEBean.class,new CustomCargoDetailPK(
		                        ((String[])obj)[0],((String[])obj)[1]));
					if(cargoDtlEBean != null)
					{
					  em.remove(cargoDtlEBean);
					}
				}				
				else if(detailBeanName.equals("CustomContDetailEBean")) /* Container Detail */
				{
					CustomContDetailEBean containerDtlEBean = em.find(CustomContDetailEBean.class,new CustomContDetailPK(
		                        ((String[])obj)[0],((String[])obj)[1]));
					if(containerDtlEBean != null)
					{
					  em.remove(containerDtlEBean);
					}
				}				
			}
			return new String[] { "success"};
			}
			catch (Exception e) {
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
	@Override
	public Object lookUpPortOfArrival(Object ob) {
		Query query = em.createQuery("SELECT u FROM PortEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpLastPortCalled(Object ob) {
		Query query = em.createQuery("SELECT u FROM PortEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpPcpl(Object ob) {
		Query query = em.createQuery("SELECT u FROM PortEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	

	@Override
	public Object lookUpVCN(Object ob) {
		Query query = em.createQuery("SELECT i FROM IgmVCNViewEBean i");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}

	@Override
	public Object lookUpLoadPort(Object ob) {
		Query query = em.createQuery("SELECT u FROM PortEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpDestPort(Object ob) {
		String loadPort = ob.toString();
		Query query = em.createQuery("SELECT u FROM PortEBean u WHERE u.del_flag!='Y' AND u.port_cd != '" +loadPort+ "' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpUOMWt(Object ob) {
		Query query = em.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag!='Y' AND u.uom_class_cd = 'UT/2'");
		//Query query = em.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag!='Y' AND u.uom_class_cd in (select s.pval from SystemParamsEBean s where s.pkey = 'uom.class.code.for.weight')");
		//Query query = em.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpUOMVol(Object ob) {
		Query query = em.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag!='Y' AND u.uom_class_cd = 'UT/7'");
		//Query query = em.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpCargo(Object ob) {
		Query query = em.createQuery("SELECT u FROM CargoEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}

	@Override
	public Object lookUpCarrierAgencyCd(Object ob) {
		Query query = em.createQuery("SELECT u FROM AgentRegistrationEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpMLO(Object ob) {
		Query query = em.createQuery("SELECT u FROM AgentRegistrationEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpContainerAgent(Object ob) {
		Query query = em.createQuery("SELECT u FROM AgentRegistrationEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getPKMaxVal
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve the Maximum Value of PK Field (Excluding prefix, if any)
	*
	********************************************************************/
	private int getPKMaxVal(String prefix,String table,String column)
    {
    	String result=null;
    	ResultSet rs1 = null; 
		Connection conn = ModelUtil.getDSConnection();

		PreparedStatement pstmt = null;
        String sql = "SELECT (NVL(MAX(TO_NUMBER(SUBSTR("+column+","+(prefix.length()+1)+"))),0)+1) FROM "+table+" WHERE "+column+" LIKE '"+prefix+"%' ";
     	try {
     		pstmt = conn.prepareStatement(sql);
     		boolean r = pstmt.execute();
     		if(r)
     		{ // that is if(r==true)
     			rs1 = pstmt.getResultSet();
	     		while(rs1!=null && rs1.next())
	     		{
	     			result = rs1.getString(1);							
				}
     		}
			if(rs1!=null)
			{
				rs1.close();
				pstmt.close();
			}
	        }
     	catch (SQLException e1)
     	{
     		e1.printStackTrace();
     	}
     	try {
     		conn.close();
     		}
     	catch (SQLException e) {
     		e.printStackTrace();
     		}        
		return Integer.parseInt(result);
    }

}
