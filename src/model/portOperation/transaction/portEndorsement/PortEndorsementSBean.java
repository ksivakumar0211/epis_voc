package model.portOperation.transaction.portEndorsement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class PortEndorsementSBean
 */
@Stateless
public class PortEndorsementSBean implements PortEndorsementSBeanRemote, PortEndorsementSBeanLocal {

	
	@PersistenceContext 	
	EntityManager em;
    /**
     * Default constructor. 
     */
    public PortEndorsementSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		PortEndorsementHeaderEBean header=(PortEndorsementHeaderEBean) obj;
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		try {
			cs = conn.prepareCall("{call po_process_pkg.po_endorsement_gen(?,?,?,?,?,?,?)}");
			cs.setString(1, header.getEndorsement_date_s());
			cs.setString(2, header.getService_code());
			cs.setString(3, header.getIa_ea_no());
			cs.setString(4, header.getCreated_by());
			cs.setString(5, header.getStatus_flag());
			cs.setString(6, "A");
			cs.setString(7, null);
			cs.execute();
			cs.close();
			conn.close();
			return new String[] { "success", "" };
		} catch (SQLException ex) {
			try {
				cs.close();
				conn.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
			
			String eMsg=getErrorOracle(ex);
			if(eMsg==null)
				eMsg=ex.getMessage();
			return new String[] { "err", eMsg };
		} 
	}

	@Override
	public Object edit(Object obj) {
		PortEndorsementHeaderEBean header=(PortEndorsementHeaderEBean) obj;
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		try {
			cs = conn.prepareCall("{call po_process_pkg.po_endorsement_gen(?,?,?,?,?,?,?)}");
			cs.setString(1, header.getEndorsement_date_s());
			cs.setString(2, header.getService_code());
			cs.setString(3, header.getIa_ea_no());
			cs.setString(4, header.getCreated_by());
			cs.setString(5, header.getStatus_flag());
			cs.setString(6, "E");
			cs.setString(7, header.getEndorsement_no());
			
			cs.execute();
			cs.close();
			conn.close();
			return new String[] { "success", "" };
		} catch (SQLException ex) {
			try {
				cs.close();
				conn.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
			
			String eMsg=getErrorOracle(ex);
			if(eMsg==null)
				eMsg=ex.getMessage();
			return new String[] { "err", eMsg };
		} 
	}

	@Override
	public Object delete(Object obj) {
		try {
			String pk=obj.toString();
			PortEndorsementHeaderEBean header=(PortEndorsementHeaderEBean) em.find(PortEndorsementHeaderEBean.class, pk);
			em.remove(header);
			return new String[] {"success", pk};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object show(Object obj) {
		String s="SELECT p FROM PortEndorsementHeaderEBean p";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	@Override
	public Object filteredShow(Object obj) {
		String s="SELECT p FROM PortEndorsementHeaderEBean p";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object getByPK(Object obj) {
		try {
			String pk=obj.toString();
			PortEndorsementHeaderEBean header=(PortEndorsementHeaderEBean) em.find(PortEndorsementHeaderEBean.class, pk);
			
			ModelUtil.loadData(header.getDetail());
			return header;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
		
	}

	@Override
	public Object lookUpIaEa(Object ob) {
		String s=this.getQuery("194", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpService(Object ob) {
		String s=this.getQuery("195", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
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
	
	private String getQuery(String queryId,String queryType)
	{
		String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";
		Query query=em.createNativeQuery(sql);
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String queryString="";
		
		if(!result.isEmpty())
			queryString=result.get(0).toString();
		
		return queryString;
	}
}
