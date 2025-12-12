package model.vessel.transaction.vesselAllowBerthProg;

import java.util.ArrayList;


import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;


import model.util.ModelUtil;
import model.vessel.common.VesselAllowBerthProgViewEBean;
import model.vessel.master.vesselNo.VesselNoEBean;


/**
 * Session Bean implementation class VesselAllowBerthProgSBean
 */
@Stateless
public class VesselAllowBerthProgSBean implements VesselAllowBerthProgSBeanRemote, VesselAllowBerthProgSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
    public VesselAllowBerthProgSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	*********************************************************************/	
    @SuppressWarnings("rawtypes")
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
    	
    	VesselAllowBerthProgViewEBean view = (VesselAllowBerthProgViewEBean) obj;
    	try {
			
////////// adding this vessel no to vessel no table after berth prog of that particular vessel:Starts //////////
				String vcn=view.getCalinv_vcn();
				String flag=view.getFlagVslAllowWithoutAsst();
				String remarks=view.getAllowRemarks();
				String zone=view.getZone_id();
				String updateQuery="UPDATE VesselNoEBean set flag_vsl_allow_without_asst='"+flag+"',allow_remarks ='"+remarks+"' where calinv_vcn='"+vcn+"' and zone_id=NVL('"+zone+"','ZONE/1') ";
				em.createQuery(updateQuery).executeUpdate();
////////// adding this vessel no to berth plan table after berth meeting of that particular vessel:Ends //////////	
			em.flush();
		
			return new String[] { "success",vcn};	
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			String s=getErrorOracle(e);	
			return new String[] { "err", s };
//			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.    		
	}
    
    /********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	*********************************************************************/	
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object show(Object obj) {
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object getByPK(Object obj) {
		String flag="";
		String remark="";
			VesselAllowBerthProgViewEBean view=(VesselAllowBerthProgViewEBean) em.find(VesselAllowBerthProgViewEBean.class,obj.toString());
			if(view!=null) //Priyanka added for resolving bug @ 03.04.2013 //
			{
				String q=" Select v.flag_vsl_allow_without_asst,v.allow_remarks from VesselNoEBean v where v.calinv_vcn=?1 ";
				Query query = em.createQuery(q);
				query.setParameter(1, view.getCalinv_vcn());
				ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				if(resultList != null || !resultList.isEmpty())
				{
					Object[] ob=(Object[])resultList.get(0);
					if(ob!=null)
					{
						if(ob[0]==null)
						{
							flag="N";
							
						}else
						{
							flag=ob[0].toString();
						}
						
						if(ob[1]==null)
						{
							remark="";
						}else
						{
						remark=ob[1].toString();
						}
						
						view.setFlagVslAllowWithoutAsst(flag);
						view.setAllowRemarks(remark);
					}
				}
			}
			return view;
		}
	
	
	/*********************************************************************
	*
	* Method Name:			lookupVslNo
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object lookupVslNo(Object obj)
	{
		Object[] param=(Object[]) obj;
		
		Query query = em.createQuery(" Select view from VesselAllowBerthProgViewEBean view " +
				" WHERE NVL(view.zone_id,'ZONE/1') = '"+param[1]+"')"+
				" order by view.vessel_no desc ");
		
//	Query query = em.createQuery(" Select v.vessel_no,v.calinv_vcn,v.vessel_name,v.party_cd,v.agent_name,v.voyage_number,v.imo_number,v.vessel_type, "+
//			" v.vsl_type_nm,v.status_foreign_coastal,DECODE(v.status_foreign_coastal,'F','Foreign','C','Coastal')a ,v.departure_port,v.dept_port_nm,v.last_port, "+  
//			" v.last_port_nm,v.expected_draft,v.purpose_of_visit,v.expected_arrival_date,v.expected_departure_date,v.call_sign,v.tot_num_20_ft_import, "+  
//			" v.tot_num_20_ft_export,v.tot_num_40_ft_import,v.tot_num_40_ft_export,v.tot_container_tonnage,v.cargo_desc, "+  
//			" v.cargo_tonnage,v.ship_operation_type,v.berthing,DECODE(v.berth_type,'N','Normal','P','Priority','O','Outsting Priority')b "+
//			" v.voyage_type,v.deck_cargo_tonnage,DECODE(v.ballast_cargo_bc,'B','Ballast','C','Cargo')c "+  
//			" From VesselAllowBerthProgViewEBean v ");
																				
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		21-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
	
	@Override
	public Object filteredShow(Object obj)
	{
	String[] ob = (String[])obj;
	
	String vslNm = "%" + (String)ob[0].toUpperCase() + "%";
	String vcn = "%" + (String)ob[1].toUpperCase() + "%";
	String flag = "%" + (String)ob[2].toUpperCase() + "%";
	String zoneID= ob[4].toString(); //Priyanka added as per instruction of suvashish da @ 03.04.2013// 
	Query query = null;
	
	String 	q = (" SELECT v " +
				 " from VesselNoEBean v,VesselAllowBerthProgViewEBean vw " +
				 " WHERE NVL(UPPER(v.vessel_no),' ') LIKE ?1 "+
				 " AND NVL(UPPER(v.calinv_vcn),' ') LIKE ?2 "+
				 " AND NVL(UPPER(DECODE(v.flag_vsl_allow_without_asst,'Y','Yes','N','No')),' ') LIKE ?3" +
				 " AND v.flag_vsl_allow_without_asst='Y'" +
				 " AND NVL(v.zone_id,'ZONE/1') = '"+zoneID+"' "+ //Priyanka added as per instruction of suvashish da @ 03.04.2013 //
				 " AND v.zone_id=vw.zone_id "+
				 " AND v.calinv_vcn=vw.calinv_vcn "+
				 " ORDER BY v.vessel_no DESC ");
		
		query = em.createQuery(q);
	
	query.setParameter(1, vslNm);
	query.setParameter(2, vcn );
	query.setParameter(3, flag);
	
	@SuppressWarnings("unchecked")
	ArrayList<VesselNoEBean> resultList = (ArrayList<VesselNoEBean>) query.getResultList();
	ArrayList<Object> newList = new ArrayList<Object>();
	for(int i=0;i<resultList.size();i++)
	{
		VesselAllowBerthProgViewEBean view=new VesselAllowBerthProgViewEBean();
		VesselNoEBean vsl=(VesselNoEBean) resultList.get(i);
		
		view.setVessel_no(vsl.getVessel_no());
		view.setCalinv_vcn(vsl.getCalinv_vcn());
		view.setFlagVslAllowWithoutAsst(vsl.getFlag_vsl_allow_without_asst());
		
		
		newList.add(view);
	}
	return newList;
	
}

	/*********************************************************************
	*
	* Method Name:			populateCargoDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Cargo Detail according to VCN
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object populateCargoDtl(Object ob)
	{
		String param=(String) ob;
		String qc= " Select a.SV_AGENT,a.IMP_EXP,a.CARGO_DESC,a.TOT_CAR_TONN  from VS_BERMAN_CAR_RPTVW a "+
	               "  where a.vcn=?1 ";
		System.out.println("sql01--"+qc);
		Query queryc = em.createNativeQuery(qc);
		queryc.setParameter(1, param);
		ArrayList<Object> cargoList= (ArrayList<Object>) queryc.getResultList();
		ArrayList<VesselNoEBean> list = new ArrayList<VesselNoEBean>();
		
		for(int i=0;i<cargoList.size();i++){
			
			VesselNoEBean vEBean = new VesselNoEBean();
			vEBean=(VesselNoEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])cargoList.get(i),new String[]{"svagent","imp_exp","cargodesc","ton"},VesselNoEBean.class.getName());

		    list.add(vEBean);
		}
		
		return list;
	}
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-MAY-2012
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

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

}
