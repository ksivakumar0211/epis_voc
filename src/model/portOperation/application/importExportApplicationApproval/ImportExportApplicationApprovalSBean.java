package model.portOperation.application.importExportApplicationApproval;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderPK;
import model.util.ModelUtil;

/**
 * Session Bean implementation class ImportExportApplicationApprovalSBean
 */
@Stateless
public class ImportExportApplicationApprovalSBean implements ImportExportApplicationApprovalSBeanRemote, ImportExportApplicationApprovalSBeanLocal {

	/**
     * Default constructor. 
     */
	@PersistenceContext 	
	EntityManager em;
	
    public ImportExportApplicationApprovalSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) 
	{
		return null;
	}

	@Override
	public Object edit(Object obj) {
		ImportExportApplicationHeaderEBean importExport=(ImportExportApplicationHeaderEBean) obj;
		try
		{	
			em.merge(importExport);
			em.flush();
			return new String[] {"success", importExport.getIa_ea_no()};
		}
		catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
	
	@Override
	public Object delete(Object obj) {
		return null;
	}
	@Override
	public Object show(Object obj) 
	{
		String s="SELECT i FROM ImportExportApplicationHeaderEBean i WHERE i.status_flag NOT IN('D','B') ORDER BY i.application_date";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	@Override
	public Object getByPK(Object obj) 
	{
		String[] pk=(String[]) obj;
		
		ImportExportApplicationHeaderEBean importExport=
				(ImportExportApplicationHeaderEBean) em.find(ImportExportApplicationHeaderEBean.class, 
						new ImportExportApplicationHeaderPK(pk[0],pk[1]));
		ModelUtil.loadData(importExport.getConventional());
		ModelUtil.loadData(importExport.getContainer());
		
/********************************************************** DOD PART BLOCKED ************************************************************		
		for(int ctr = 0;importExport.getContainer() !=null && ctr < importExport.getContainer().size();ctr++)
		{
			ModelUtil.loadData(((ImportExportApplicationContainerDetailEBean)importExport.getContainer().get(ctr)).getContainerDOD());
		}//End of For loop
*****************************************************************************************************************************************/
		
		return importExport;
	}

	@Override
	public Object filteredShow(Object ob) {
String[] param = (String[])ob;
		
		String iaEaNumber= param[0].toString();
		iaEaNumber="%"+iaEaNumber.toUpperCase()+"%";
		
		String vesselName= param[1].toString();
		vesselName="%"+vesselName.toUpperCase()+"%";
		
		String vesselNo= param[2].toString();
		vesselNo="%"+vesselNo.toUpperCase()+"%";
		
		String cargoType= param[3].toString();
		cargoType="%"+cargoType.toUpperCase()+"%";
		
		String appDateString= param[4].toString();
		appDateString="%"+appDateString.toUpperCase()+"%";
		
		String party= param[5].toString();
		party="%"+party.toUpperCase()+"%";
		
		String status= param[6].toString();
		status="%"+status.toUpperCase()+"%";
		
		Query query = null;
		String q="SELECT i.ia_ea_no,i.ia_ea_amend_srl_no,p.vessel_name,i.vessel_no," +
				"i.manifest_cargo_type," +
				"i.application_date,a.agent_nm," +
				"i.status_flag," +
				"i.status_flag,b.edi_payment " +
				"FROM ImportExportApplicationHeaderEBean i,AgentRegistrationEBean a,AgentBankDetailsEBean b,PortVesselInfoViewEBean p " +
				"WHERE i.party_cd=a.party_cd " +
				"AND a.party_cd=b.party_cd " +
				"AND b.agent_category='CH' " +
				"AND i.status_flag NOT IN('D','B') " +
				"AND i.vcn=p.calinv_vcn " +
				"AND UPPER(i.ia_ea_no) LIKE ?1 " +
				"AND UPPER(p.vessel_name) LIKE ?2 " +
				"AND UPPER(i.vessel_no) LIKE ?3 " +
				"AND UPPER(DECODE(i.manifest_cargo_type,'CON','Conventional','CNT','Container','COM','Combi')) LIKE ?4 " +
				"AND UPPER(TO_CHAR(i.application_date,'dd-MM-yyyy HH24:mi')) LIKE ?5 " +
				"AND UPPER(a.agent_nm) LIKE ?6 " +
				"AND UPPER(DECODE(i.status_flag,'D','Draft','S','Submit','A','Approved','B','Return','N','Rejected')) LIKE ?7 " +
				"AND NVL(i.ia_ea_closure,'N') !='Y' " +
				"ORDER BY i.vcn,i.vessel_no,i.application_date,i.ia_ea_no DESC";
		
			query = em.createQuery(q);
			query.setParameter("1", iaEaNumber);
			query.setParameter("2", vesselName);
			query.setParameter("3", vesselNo);
			query.setParameter("4", cargoType);
			query.setParameter("5", appDateString);
			query.setParameter("6", party);
			query.setParameter("7", status);

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			ArrayList<Object> newList=new ArrayList<Object>();
			for(int i=0;i<resultList.size();i++)
			{
				Object[] result=(Object[]) resultList.get(i);
				ImportExportApplicationHeaderEBean imp=new ImportExportApplicationHeaderEBean();
				
				if(result[0] != null)
					imp.setIa_ea_no(result[0].toString());
				if(result[1] != null)
					imp.setIa_ea_amend_srl_no(result[1].toString());
				if(result[2] != null)
					imp.setVessel_name(result[2].toString());
				if(result[3] != null)
					imp.setVessel_no(result[3].toString());
				if(result[4] != null)
					imp.setManifest_cargo_type(result[4].toString());
				if(result[5] != null)
					imp.setApplication_date((Date)result[5]);
				if(result[6] != null)
					imp.setParty_name(result[6].toString());
				if(result[7] != null)
					imp.setStatus_flag_desc(result[7].toString());
				if(result[8] != null)
					imp.setStatus_flag(result[8].toString());
				if(result[9] != null)
					imp.setEdi_enabled(result[9].toString());
				
				newList.add(imp);
			}
			
			return newList;
	}

}
