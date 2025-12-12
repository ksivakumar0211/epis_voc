package model.portOperation.application.vesselDocumentUpload;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.agent.master.vesselProfile.GearEBean;
import model.agent.master.vesselProfile.InsurenceEBean;
import model.agent.master.vesselProfile.VesselProfileEBean;
import model.agent.master.vesselProfile.VesselProfilePK;
import model.portOperation.application.letExportOrderApplication.LetExportOrderApplicationEBean;
import model.portOperation.application.letExportOrderApplication.LetExportOrderApplicationPK;
import model.util.ModelUtil;

/**
 * Session Bean implementation class VesselDocumentUploadSBean
 */
@Stateless
public class VesselDocumentUploadSBean implements VesselDocumentUploadSBeanRemote, VesselDocumentUploadSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	
	/**
     * Default constructor. 
     */
    public VesselDocumentUploadSBean() {
        // TODO Auto-generated constructor stub
    }
    @Override
	public Object add(Object obj) {
    	VesselDocumentUploadEBean vesselDoc=(VesselDocumentUploadEBean)obj;
		try {
			
			String tranNo = this.generateTranNo();
			vesselDoc.setTran_no(tranNo);
			String slNo = this.generateSlNo();
			vesselDoc.setSrl_no(slNo);
			
			
			
			// File Upload Coding Start
			
			try
			{
				String key=tranNo;
				
				//Vessel Document Upload
				if(vesselDoc.getUploadDocumentPathFileName() != null)
				{
					try
					{
						ModelUtil.storeUploadedFile
						(vesselDoc.getUploadDocumentPathFileName(),vesselDoc.getUploadDocumentPath(),key,"proj.server.fileupload.dir","#");
					}
					catch (Exception e) {
						e.printStackTrace();
						throw e;
					}
					vesselDoc.setUpload_document_path(vesselDoc.getUploadDocumentPathFileName());
				}
				
				
			
			}catch (Exception e) {
				e.printStackTrace();
				
			}
			
			
			// File Upload Coding End
			
			
			
			
			
			em.persist(vesselDoc);
			em.flush();
			return new String[] {"success", tranNo};
			
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
    
    
    @Override
	public Object edit(Object obj) {
    	VesselDocumentUploadEBean vesselDoc=(VesselDocumentUploadEBean)obj;
		try {
			
			
			// File Handeling Start

			String key=vesselDoc.getTran_no();
			
			if(vesselDoc.getUploadDocumentPath() != null)
			{
				try
				{
					if(vesselDoc.getUpload_document_path() != null)
						ModelUtil.removeUploadedFile(vesselDoc.getUpload_document_path(), key,"proj.server.fileupload.dir","#");
					ModelUtil.storeUploadedFile
					(vesselDoc.getUploadDocumentPathFileName(),vesselDoc.getUploadDocumentPath(),key,"proj.server.fileupload.dir","#");
				}
				catch (Exception e) {
					e.printStackTrace();
					throw e;
				  }
				vesselDoc.setUpload_document_path(vesselDoc.getUploadDocumentPathFileName());
			}
			
			// File Handeling End
			
		
			
			em.merge(vesselDoc);
			em.flush();
			return new String[] {"success", vesselDoc.getTran_no()};
			
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
    
    
    @Override
	public Object show(Object obj) {
//		String s="SELECT v FROM VesselProfileEBean v ORDER BY v.created_on DESC";
//		Query query = em.createQuery(s);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//		return resultList;
		return null;
	}
    
    @Override
	public Object delete(Object obj) {
		try{
			String pk=(String)obj;
			VesselDocumentUploadEBean vesselDoc=
					(VesselDocumentUploadEBean) em.find(VesselDocumentUploadEBean.class, pk);
			em.remove(vesselDoc);
			return new String[] {"success", pk};
		}
		catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
    
    @Override
	public Object getByPK(Object obj) {
    	
    	
    	VesselDocumentUploadEBean vesselDoc = new VesselDocumentUploadEBean();
		//letExpOrderAppEBean = em.find(LetExportOrderApplicationEBean.class, new LetExportOrderApplicationPK(pkValArry[0],pkValArry[1]));
    	//VesselDocumentUploadEBean vesselDoc=null;
    	try{
    		
    	
    	String pk=(String)obj;
    	vesselDoc = em.find(VesselDocumentUploadEBean.class, pk);
    	//vesselDoc=(VesselDocumentUploadEBean) em.find(VesselDocumentUploadEBean.class, pk);
		// File Reading Code : Start
		
		String key=pk;
		
		
		String vslUpload=vesselDoc.getUpload_document_path();
		System.out.println("vslUpload=================="+vslUpload+"=="+pk+"==");
		//Vessel Upload Doc
		if(vslUpload !=null){
			
			try {
			      // vesselDoc.setUploadDocumentPath(ModelUtil.getUploadFile(vslUpload,key,"proj.server.fileupload.dir","#"));
				
			} catch (Exception e) {
					e.printStackTrace();
			}
			
		}
		
		
    	}catch(Exception e) {
			e.printStackTrace();
	}
		// File Reading Code : End
    	return vesselDoc;
	}
    
    /********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		18-MAY-2012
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
		
		String tranNo = "%" + (String)ob[0].toUpperCase() + "%";
		String vesselNo = "%" + (String)ob[1] + "%";		
		String vesselName = "%" + (String)ob[2].toUpperCase() + "%";	
		String vesselDate = "%" + (String)ob[3] + "%";
		String docRefNo = "%" + (String)ob[4].toUpperCase() + "%";
		String reqstId= "%" + (String)ob[5] + "%";
		String service = "%" + (String)ob[6] + "%";
		String documentType = "%" + (String)ob[7].toUpperCase() + "%";
		String user = (String)ob[8];
		
		String p_val = this.generateFilterSearch(user);
		System.out.println("SBean"+p_val);
		
		 
		
		if(p_val.equals("I")){
		
			String queryStr = " SELECT l  FROM VesselDocumentUploadEBean l "
						+ " WHERE NVL(UPPER(l.tran_no),' ') LIKE ?1 "
						+ " AND NVL(UPPER(l.vessel_no),' ') LIKE ?2 "
						+ " AND NVL(UPPER(l.vsl_name),' ') LIKE ?3 "
						+ " AND NVL(TO_CHAR(l.upload_date,'DD-MM-YYYY'),' ') LIKE ?4 "
						+ " AND NVL(UPPER(l.document_ref_no),' ') LIKE ?5 "
						+ " AND NVL(UPPER(l.request_id_cfs_no),' ') LIKE ?6 "
						+ " AND NVL(UPPER(l.service),' ') LIKE ?7 "	
						+ " AND NVL(UPPER(l.document_type),' ') LIKE ?8 "	
						//+ " OR NVL(UPPER(l.created_by),' ') LIKE ?9 "
						+ " ORDER BY l.created_on DESC";
		 
		 Query query = em
					.createQuery(queryStr);
				
			query.setParameter(1, tranNo);
			query.setParameter(2, vesselNo);
			query.setParameter(3, vesselName);
			query.setParameter(4, vesselDate);
			query.setParameter(5, docRefNo);
			query.setParameter(6, reqstId);
			query.setParameter(7, service);
			query.setParameter(8, documentType);
			//query.setParameter(8, p_val);
			
			/*query.setParameter(7, "Y");*/
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			System.out.println(resultList);
			
			return resultList;
			
		}else{
			
			String queryStr = " SELECT l  FROM VesselDocumentUploadEBean l "
					+ " WHERE NVL(UPPER(l.tran_no),' ') LIKE ?1 "
					+ " AND NVL(UPPER(l.vessel_no),' ') LIKE ?2 "
					+ " AND NVL(UPPER(l.vsl_name),' ') LIKE ?3 "
					+ " AND NVL(TO_CHAR(l.upload_date,'DD-MM-YYYY'),' ') LIKE ?4 "
					+ " AND NVL(UPPER(l.document_ref_no),' ') LIKE ?5 "
					+ " AND NVL(UPPER(l.request_id_cfs_no),' ') LIKE ?6 "
					+ " AND NVL(UPPER(l.service),' ') LIKE ?7 "	
					+ " AND NVL(UPPER(l.document_type),' ') LIKE ?8 "	
					+ " AND NVL(UPPER(l.created_by),' ') LIKE ?9 "
					+ " ORDER BY l.created_on DESC";
			 
			 Query query = em
						.createQuery(queryStr);
					
				query.setParameter(1, tranNo);
				query.setParameter(2, vesselNo);
				query.setParameter(3, vesselName);
				query.setParameter(4, vesselDate);
				query.setParameter(5, docRefNo);
				query.setParameter(6, reqstId);
				query.setParameter(7, service);
				query.setParameter(8, documentType);
				query.setParameter(9, p_val);
				
				/*query.setParameter(7, "Y");*/
				
				@SuppressWarnings("unchecked")
				ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				System.out.println(resultList);
				
				return resultList;
		}
			
		
		
		/*String queryStr = this.getQuery("80", "EQL");*/
		
		

		
	}
    
    @Override
	public Object showForAdd(Object obj) {
		// TODO Auto-generated method stub
		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT l FROM VesselDocumentUploadEBean l "
						+ " WHERE l.created_by=?1 and l.created_on >=?2"
						+ " ORDER BY l.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
		

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
		
	}
    
    
    /*********************************************************************
	*
	* Method Name:			generateTranNo()
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To generate TranNo.
	*
	********************************************************************/
	
	private String generateTranNo() {
	
		try {
			//String query="select VS_VESSEL_DOC_TRAN_NO_GEN_FN ('"+vesselNo+"') from dual";//logic changed
			String query="select VS_VESSEL_DOC_PK_GEN_FN () from dual";
			
			Query q=em.createNativeQuery(query);
			@SuppressWarnings("rawtypes")
			
			ArrayList valueList=(ArrayList) q.getResultList();
			
			return valueList.get(0).toString();
			
		} catch (Exception e) {
			e.printStackTrace();
			
			return null;
			
		}	
  }
	
	
	 /*********************************************************************
		*
		* Method Name:			generateSlNo()
		* Date of Creation:		27-APR-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To generate SlNo.
		*
		********************************************************************/
		
		private String generateSlNo() {
		
			try {
				//String query="select VS_VESSEL_DOC_SRL_NO_GEN_FN ('"+vesselNo+"') from dual"; //logic changed
				String query="select VS_VESSEL_DOC_SRL_GEN_FN () from dual";
				   
				Query q=em.createNativeQuery(query);
				@SuppressWarnings("rawtypes")
				
				ArrayList valueList=(ArrayList) q.getResultList();
				
				return valueList.get(0).toString();
				
			} catch (Exception e) {
				e.printStackTrace();
				
				return null;
				
			}	
	  }
		
		private String generateFilterSearch(String login_id) {
			
			try {
				String query="select data_filter_userwise_fn ('"+login_id+"') from dual";
				
				Query q=em.createNativeQuery(query);
				@SuppressWarnings("rawtypes")
				
				ArrayList valueList=(ArrayList) q.getResultList();
				
				return valueList.get(0).toString();
				
			} catch (Exception e) {
				e.printStackTrace();
				
				return null;
				
			}	
	  }
		
		
		@Override
		public String lookupVessel(Map<?,?> param){
			String sql = 
			" select distinct(a.VESSEL_NO), b.VESSEL_NAME, b.CALINV_VCN from DOCUMENT_UPLOAD_LOV a, VS_VSINFO_ALL_VW b "+
			" WHERE ( a.VESSEL_NO like :sl_txt or upper(b.VESSEL_NAME) like upper(:sl_txt) or b.CALINV_VCN LIKE :sl_txt ) "+
			" AND a.vessel_no = b.vessel_no AND a.vessel_no is not null ";
			
			return ModelUtil.getLookupDataFromNativeSql(em,sql,param,"Vessel No:100,,Vessel Name:200,,CALINV No:100");
		}
		
		@Override
		public String lookupReqIdCfsNbl(Map<?,?> param,String vesselno){
			String sql = 
			" select ref_cfs_no,service_type from document_upload_lov  "+
			" WHERE ( ref_cfs_no like :sl_txt or upper(service_type) like upper(:sl_txt)  ) "+
			" AND vessel_no = '"+vesselno+"' ";
			
			       /* String sql = 
					" select ref_cfs_no,service_type,service_desc from document_upload_lov  "+
					" WHERE ( ref_cfs_no like :sl_txt or upper(service_type) like upper(:sl_txt) or upper(service_desc) LIKE upper(:sl_txt) ) "+
					" AND vessel_no = '"+vesselno+"' ";
                  */			
			return ModelUtil.getLookupDataFromNativeSql(em,sql,param,"Request ID /CFS No :200,,Service:200");
		}
		
		@Override
		public String lookupReqIdCfsBl(Map<?,?> param){
			String sql = 
			" select ref_cfs_no,service_type from document_upload_lov  "+
			" WHERE ( ref_cfs_no like :sl_txt or upper(service_type) like upper(:sl_txt)  ) "+
			" AND REF_CFS_NO is not null AND vessel_no is null ";
			
			/*String sql = 
					" select ref_cfs_no,service_type,service_desc from document_upload_lov  "+
					" WHERE ( ref_cfs_no like :sl_txt or upper(service_type) like upper(:sl_txt) or upper(service_desc) LIKE upper(:sl_txt) ) "+
					" AND REF_CFS_NO is not null AND vessel_no is null ";*/
			//System.out.println("query-----"+sql);
			return ModelUtil.getLookupDataFromNativeSql(em,sql,param,"Request ID /CFS No:200,,Service:200");
		}
		
		@Override
		public String lookupDocmentType(Map<?,?> param){
			String sql = 
					" select DOC_TYPE,'x' from VS_M_DOCUMENT_TYPE "+
					" WHERE upper(DOC_TYPE) LIKE upper(:sl_txt) ";
				
			
			/*String sql = 
			" select service_desc,service_type from document_upload_lov "+
			" WHERE ( upper(service_desc) LIKE upper(:sl_txt) or upper(service_type) like upper(:sl_txt)  ) "+
			" AND REF_CFS_NO is null AND vessel_no is null ";*/
			
			
					//" AND REF_CFS_NO is null AND vessel_no is null ";
			//select DOC_TYPE  from VS_M_DOCUMENT_TYPE; 
			
			//System.out.println("lookupDocmentType: "+sql);
			
			return ModelUtil.getLookupDataFromNativeSql(em,sql,param,"Document type:200");
		}

}
