package model.portOperation.transaction.igmManifestation;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.igm.IGMContainerDetailEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.portOperation.transaction.igm.IGMHeaderPK;
import model.portOperation.transaction.igm.IGMSBeanLocal;
import model.portOperation.transaction.igm.IGMSBeanRemote;
import model.util.ModelUtil;

/**
 * Session Bean implementation class IGMManifestationSBean
 */
@Stateless
public class IGMManifestationSBean implements IGMManifestationSBeanRemote, IGMManifestationSBeanLocal {

    /**
     * Default constructor. 
     */
	 @PersistenceContext
	 EntityManager em;
	 
    public IGMManifestationSBean() {
        // TODO Auto-generated constructor stub
    }
    
   

    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
/*		String[] ob = (String[])obj;
		
		String user = (String)ob[0];
		Query query = em
				.createQuery(" SELECT b FROM IGMManifestationCargoDetailEBean b"
						+ " WHERE b.created_by = ?1 AND b.cargo_cd IS NULL "
						+ " ORDER BY b.created_on DESC");
		query.setParameter(1, user);
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> filteredResultList = new ArrayList<Object>();
		
		//Looping done to select the igmManifest objects only in the submit mode 
		for(int i = 0;i <resultList.size(); i++){
			IGMManifestationCargoDetailEBean detailObj = (IGMManifestationCargoDetailEBean) resultList.get(i);
			String sf = detailObj.getIgmManifestHeader().getStatus_flag();
			
			
			if(sf != null){
				if(sf.equals("S")){
					filteredResultList.add(detailObj);
				}
			}else{
				filteredResultList = resultList;
			}
		}

		return filteredResultList;*/
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		String[] pkValArry=(String[])obj;
		
		IGMManifestationHeaderEBean headerEBean = new IGMManifestationHeaderEBean();
		headerEBean = em.find(IGMManifestationHeaderEBean.class,new IGMManifestationHeaderPK(pkValArry[0],pkValArry[1]));

		ModelUtil.loadData(headerEBean.getCargo());
		
		ModelUtil.loadData(headerEBean.getContainer());
		return headerEBean ;
	}



	/*********************************************************************
	*
	* Method Name:			getPKMaxVal
	* Date of Creation:		09-MAY-2012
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
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		09-MAY-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		IGMManifestationHeaderEBean headerEBean = (IGMManifestationHeaderEBean) obj;
		headerEBean.setChpoi03_amendment_number("0");
		//headerEBean.setStatus_flag("D");
		headerEBean.setMessage_type("F");
		headerEBean.setIgm_closure("N");
		headerEBean.setIgm_activity("N");
		try {
		
            // Container Details
			if(headerEBean.getContainer() != null)
			{								
				ArrayList containerList = (ArrayList)headerEBean.getContainer();
				for(int ctr = 0;containerList != null && ctr < containerList.size();ctr++)
				{
					IGMManifestationContainerDetailEBean containerDetailEBean = (IGMManifestationContainerDetailEBean)containerList.get(ctr);
					int maxSrlNo = getPKMaxVal("","PO_TD_CHPOI03_IGM_CARGO_PCS","CHPOI03_SRL_NO");
					if((containerDetailEBean.getChpoi03_document_number() == null || containerDetailEBean.getChpoi03_document_number().equals("")) && (containerDetailEBean.getChpoi03_amendment_number() == null || containerDetailEBean.getChpoi03_amendment_number().equals("")))
					{
						containerDetailEBean.setChpoi03_document_number(headerEBean.getChpoi03_document_number());
						containerDetailEBean.setChpoi03_amendment_number(headerEBean.getChpoi03_amendment_number());
						containerDetailEBean.setChpoi03_cont_srl_no(Integer.toString(++maxSrlNo));
					}
					containerDetailEBean.setCreated_by(headerEBean.getCreated_by());
					containerDetailEBean.setCreated_on(headerEBean.getCreated_on());
					containerDetailEBean.setIgm_date(headerEBean.getIgm_date());
					containerDetailEBean.setIgm_no(headerEBean.getIgm_no());
					containerDetailEBean.setMessage_type("F");
					containerDetailEBean.setCustom_house_code(headerEBean.getCustom_house_code());
				}
			}
			
			// Cargo Details
			if(headerEBean.getCargo()!= null)
			{
				int maxSrlNo = getPKMaxVal("","PO_TD_CHPOI03_IGM_CARGO_PCS","CHPOI03_SRL_NO");
				
				ArrayList cargoList = (ArrayList)headerEBean.getCargo();
				
				for(int ctr = 0;cargoList != null && ctr < cargoList.size();ctr++)
				{
					IGMManifestationCargoDetailEBean cargoEBean = (IGMManifestationCargoDetailEBean)cargoList.get(ctr);
	
					if((cargoEBean.getChpoi03_document_number() == null || cargoEBean.getChpoi03_document_number().equals("")) && (cargoEBean.getChpoi03_amendment_number() == null || cargoEBean.getChpoi03_amendment_number().equals("")))
					{
						cargoEBean.setChpoi03_document_number(headerEBean.getChpoi03_document_number());
						cargoEBean.setChpoi03_amendment_number(headerEBean.getChpoi03_amendment_number());
						cargoEBean.setChpoi03_srl_no(Integer.toString(++maxSrlNo));
					}					
					cargoEBean.setMessage_type("F");
					cargoEBean.setCreated_by(headerEBean.getCreated_by());
					cargoEBean.setCreated_on(headerEBean.getCreated_on());
					cargoEBean.setIgm_date(headerEBean.getIgm_date());
					cargoEBean.setIgm_no(headerEBean.getIgm_no());
					cargoEBean.setCustom_house_code(headerEBean.getCustom_house_code());
				}
			}
            
            
            em.merge(headerEBean);
			em.flush();
			
			return new String[] { "success",headerEBean.getChpoi03_document_number()};	
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.

	}
	
	/*********************************************************************
	*
	* Method Name:			populatePortOfArrivalLookup
	* Date of Creation:		10-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePortOfArrivalLookup(Object obj) {
		Query query = em
				.createQuery("SELECT p "
						+ " FROM PortEBean p where p.del_flag=?1 )"
						+ "ORDER BY p.cmb_srl_no");
		query.setParameter(1, "N");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		System.out.println("size : "+resultList.size());
		return resultList;
	}
	
	@Override
	public Object lookUpShippingAgent(Object ob) {
		Query query = em.createQuery("SELECT u FROM AgentRegistrationEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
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
	public Object lookUpPcpllpc(Object ob) {
		Query query = em.createQuery("SELECT u FROM PortEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpVesselType(Object ob) {
		Query query = em.createQuery("SELECT u FROM VesselTypeEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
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
		Query query = em.createQuery("SELECT u FROM PortEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpCargoNature(Object ob) {
		Query query = em.createQuery("SELECT u FROM POScargoTypeEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpCargo(Object ob) {
		Query query = em.createQuery("SELECT u FROM CargoEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateVCNLookup
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateVCNLookup(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("13", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private String getQuery(String queryID,String type)
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		String query = null;
		try {
			cs = conn.prepareCall("{? = call PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR(?,?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, queryID);
			cs.setString(3, type);		
			cs.execute();
			query = cs.getString(1);
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
		}
		
		return query;
	}// End of Method.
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
		
		String line_no = "%" + (String)ob[0].toUpperCase() + "%";
		String igm_no = "%" + (String)ob[1].toUpperCase() + "%";
		String igm_date_s = "%" + (String)ob[2].toUpperCase() + "%";
		String marks_of_numbers = "%" + (String)ob[3].toUpperCase() + "%";
		String goods_description = "%" + (String)ob[4].toUpperCase() + "%";
		String user = "%" + (String)ob[5].toUpperCase() + "%";
				
		Query query = em
				.createQuery("SELECT b FROM IGMManifestationCargoDetailEBean b"
						+" WHERE UPPER(NVL(b.line_no,'-99999')) LIKE ?1"
						+" AND UPPER(NVL(b.igm_no,'-99999')) LIKE ?2"
						+" AND UPPER(NVL(TO_CHAR(b.igm_date,'DD-MM-YYYY'),' ')) LIKE ?3"
						+" AND UPPER(NVL(b.marks_of_numbers,' ')) LIKE ?4"
						+" AND UPPER(NVL(b.goods_description,' ')) LIKE ?5"
						+" AND b.created_by LIKE ?6"
						+" AND b.cargo_cd IS NULL"
						+" ORDER BY b.created_on DESC");
		
		query.setParameter(1, line_no);
		query.setParameter(2, igm_no);
		query.setParameter(3, igm_date_s);
		query.setParameter(4, marks_of_numbers);
		query.setParameter(5, goods_description);
		query.setParameter(6, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}	
	
}
