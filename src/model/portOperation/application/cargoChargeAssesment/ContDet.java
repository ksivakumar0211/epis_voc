package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;
import java.util.Vector;

public class ContDet implements Serializable{
	public ContDet(){
		
	}
	
	private Vector<ContainerDetailsPojo> Container;
	
	//For Vector ContainerDetails (starts)
	public ContainerDetailsPojo[] getContainer() {
		ContainerDetailsPojo[] retThingies = new ContainerDetailsPojo[Container.size()];
        if (Container.size() > 0) Container.copyInto(retThingies);
        return retThingies;
	}

	public void setContainer(ContainerDetailsPojo[] newThingies) {
		Container = new Vector<ContainerDetailsPojo>(newThingies.length);
          for (int i=0; i < newThingies.length; i++)
          {
        	  Container.addElement(newThingies[i]);
          }
	}
	
	public ContainerDetailsPojo getContainer(int i)
    {
        return (ContainerDetailsPojo) Container.elementAt(i);
    }

    public void setContainer(int index, ContainerDetailsPojo value)
    {
    	Container.setElementAt(value,index);
    }
	//For Vector ContainerDetails (ends)
}
