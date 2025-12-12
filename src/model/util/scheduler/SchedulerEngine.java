package model.util.scheduler;

import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SchedulerFactory;
import org.quartz.SimpleTrigger;
import org.quartz.impl.StdSchedulerFactory;


public class SchedulerEngine {
	
	private static SchedulerFactory sf = null;
	private static Scheduler sched = null;

	static{
		
        try{
    		System.out.println("------- Initializing ----------------------");
            // First we must get a reference to a scheduler
            sf = new StdSchedulerFactory();
            sched = sf.getScheduler();
            System.out.println("------- Initialization Complete -----------");
            // Start up the scheduler (nothing can actually run until the 
            // scheduler has been started)
            //sched.start();
        }
        catch(Exception e){
        	e.printStackTrace();
        }
	}
	

	public static void createJob(Class<?> jobCls, int seconds){
		  
		long id = new java.util.Date().getTime();
		try {
			Thread.sleep(10);
		} catch (InterruptedException e1) {
			e1.printStackTrace();
		}
		JobDetail job = new JobDetail("Job_"+id,"ePIS_SCG",jobCls);
		SimpleTrigger trigger = new SimpleTrigger("Trigger_"+id,"ePIS_SCG");
		trigger.setRepeatInterval(seconds*1000L) ;
		trigger.setRepeatCount(SimpleTrigger.REPEAT_INDEFINITELY);
		  try {
			sched.scheduleJob(job, trigger);
		} catch (SchedulerException e) {
			e.printStackTrace();
		}
	}

}
