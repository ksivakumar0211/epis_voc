package model.util.FTP;

import java.util.Map;

import model.util.FTP.EDIftpClient;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;



public class EDISchedularJob implements Job{
	
	public void execute(JobExecutionContext context)
			throws JobExecutionException {
		 
				Map dataMap = context.getJobDetail().getJobDataMap();
				EDIftpClient task = (EDIftpClient)dataMap.get("ediftpClient");
				task.processFTPService();
			}

}
