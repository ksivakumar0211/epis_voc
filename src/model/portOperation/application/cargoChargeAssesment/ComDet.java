package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;
import java.util.Vector;

public class ComDet implements Serializable{
	public ComDet(){
		
	}
	
	private Vector<CommodityDetailsPojo> Commodity;
	
	//For Vector CommodityDetails (starts)
	public CommodityDetailsPojo[] getCommodity() {
		CommodityDetailsPojo[] retThingies = new CommodityDetailsPojo[Commodity.size()];
        if (Commodity.size() > 0) Commodity.copyInto(retThingies);
        return retThingies;
	}

	public void setCommodity(CommodityDetailsPojo[] newThingies) {
		Commodity = new Vector<CommodityDetailsPojo>(newThingies.length);
          for (int i=0; i < newThingies.length; i++)
          {
        	  Commodity.addElement(newThingies[i]);
          }
	}
	
	public CommodityDetailsPojo getCommodity(int i)
    {
        return (CommodityDetailsPojo) Commodity.elementAt(i);
    }

    public void setCommodity(int index, CommodityDetailsPojo value)
    {
    	Commodity.setElementAt(value,index);
    }
	//For Vector CommodityDetails (ends)
}
