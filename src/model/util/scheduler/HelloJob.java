package model.util.scheduler;
import java.util.Date;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.SimpleTrigger;

public class HelloJob implements Job {

    public void execute(JobExecutionContext context)
        throws JobExecutionException {

        System.out.println("Hello World! - " + ((SimpleTrigger)context.getTrigger()).getRepeatInterval() + ":" + new Date());
        
    }

}
