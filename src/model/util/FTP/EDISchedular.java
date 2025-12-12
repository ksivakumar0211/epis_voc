package model.util.FTP;

import java.util.Date;
import java.util.Map;

import org.apache.log4j.Logger;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SchedulerFactory;
import org.quartz.SimpleTrigger;
import org.quartz.impl.StdSchedulerFactory;



public class EDISchedular {
	
	private static final Logger logger = Logger.getLogger(EDISchedular.class);
	  public void task() throws SchedulerException
	    {
		  
	        // Initiate a Schedule Factory
	        SchedulerFactory schedulerFactory = new StdSchedulerFactory();
	        // Retrieve a scheduler from schedule factory
	        Scheduler scheduler = schedulerFactory.getScheduler();
	        
	        	        
	        // Initiate JobDetail with job name, job group, and executable job class
	        JobDetail jobDetail = 
	        	new JobDetail();
	        jobDetail.setName("ediSchedularJob");
	        jobDetail.setGroup("pos");
	        jobDetail.setJobClass(EDISchedularJob.class);
	        Map dataMap = jobDetail.getJobDataMap();
	        EDIftpClient ediftpClient = new EDIftpClient();
	    	dataMap.put("ediftpClient", ediftpClient);
	        // Initiate SimpleTrigger with its name and group name
	        SimpleTrigger simpleTrigger = 
	        	new SimpleTrigger();
	        simpleTrigger.setName("ediSchedularJobTesting");
	        simpleTrigger.setGroup("ediTriggerGroup");
	        // set its start up time
	        simpleTrigger.setStartTime(new Date(System.currentTimeMillis() + 1000));
	       /* Calendar cal = Calendar.getInstance();
		 	   cal.set(Calendar.HOUR_OF_DAY, 13);       
		 	   cal.clear(Calendar.MINUTE);       
		 	   cal.clear(Calendar.SECOND);       
		 	   cal.clear(Calendar.MILLISECOND);
		 	  simpleTrigger.setStartTime(cal.getTime());*/
	        // set the interval, how often the job should run (10 seconds here) 
	        simpleTrigger.setRepeatInterval(60000);
	        // 12 hours = 43200000 milliseconds 
	        // 24 hours = 86400000 milliseconds
	        // set the number of execution of this job, set indefinite time 
	        // It will not exhaust.
	        simpleTrigger.setRepeatCount(SimpleTrigger.REPEAT_INDEFINITELY);
	        // set the ending time of this job. 
	        // We set it for 60 seconds from its startup time here
	        // Even if we set its repeat count to 10, 
	        // this will stop its process after 6 repeats as it gets it endtime by then.
	        //simpleTrigger.setEndTime(new Date(ctime + 60000L));
	        // set priority of trigger. If not set, the default is 5
	        //simpleTrigger.setPriority(10);
	        // schedule a job with JobDetail and Trigger
	        scheduler.scheduleJob(jobDetail, simpleTrigger);
	 //       Date startDate = TriggerUtils.getEvenHourDate(new Date()); 
	        

	        System.out.println("#### Starting the Scehdular ###");
	        // start the scheduler
	        scheduler.start();
	    }
	  
	  public static void main (String args[]) 
	    {
	        try {
	        	EDISchedular ediSchedular = new EDISchedular();
	        	ediSchedular.task();
	        } catch (Exception e)
	        {
	            e.printStackTrace();
	        }
	    }

	      

}
