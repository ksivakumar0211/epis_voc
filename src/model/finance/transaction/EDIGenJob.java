package model.finance.transaction;

import java.util.List;

import javax.naming.InitialContext;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

public class EDIGenJob  implements Job {

	private Object getGenericSessionBean(String sessionBeanClassName)
	{
		try
		{
			InitialContext ic = new InitialContext();
			String lookupStr = "epis_voc_ee"+"/"+sessionBeanClassName+"/"+"local";
			Object obj = ic.lookup(lookupStr);
			return obj;
		}
		catch(Exception e){
			return null;	
		}
	}	
	
	@SuppressWarnings("unchecked")
    public void execute(JobExecutionContext context)
        throws JobExecutionException {

    	IEdiGenSBeanGeneric sbean = (IEdiGenSBeanGeneric)getGenericSessionBean("EdiGenSBean");
    	
		List<CounterPaymentEBean> list = (List<CounterPaymentEBean>)sbean.filteredShow(new String[]{"","","","","","",""});
    	for(CounterPaymentEBean bean:list){
    		List<CounterPaymentEBean> clist = (List<CounterPaymentEBean>)sbean.getObjectForEDI(bean.getRef_tran_no());
    		sbean.edit(clist.get(0));
    	}
    }

}
