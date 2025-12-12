package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;
import java.util.Vector;

public class CargoServDet implements Serializable{
	public CargoServDet(){
		
	}
	
	private Vector Service;

	//For Vector Service (starts)
  	public ServicePojo[] getService() {
  		ServicePojo[] retThingies = new ServicePojo[Service.size()];
          if (Service.size() > 0) Service.copyInto(retThingies);
          return retThingies;
  	}

  	public void setService(ServicePojo[] newThingies) {
  		Service = new Vector(newThingies.length);
            for (int i=0; i < newThingies.length; i++)
            {
            	Service.addElement(newThingies[i]);
            }
  	}
  	
  	public ServicePojo getService(int i)
      {
          return (ServicePojo) Service.elementAt(i);
      }

      public void setService(int index, ServicePojo value)
      {
    	  Service.setElementAt(value,index);
      }
  	//For Vector Service (ends)

}
