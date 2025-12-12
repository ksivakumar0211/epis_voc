package model.agent.master.vesselProfile.vesselProfileXML;

import java.io.Serializable;

import java.util.Vector;

public class InsDet implements Serializable{
    public InsDet() {
    }
        private Vector Insurance;
    
        public InsurancePojo[] getInsurance()
        {
            InsurancePojo[] retThingies = new InsurancePojo[Insurance.size()];
            if (Insurance.size() > 0) Insurance.copyInto(retThingies);
            return retThingies;
        }

        public void setInsurance(InsurancePojo[] newThingies)
        {
            Insurance = new Vector(newThingies.length);
            for (int i=0; i < newThingies.length; i++)
            {
                Insurance.addElement(newThingies[i]);
            }
        }

        public InsurancePojo getInsuranceGear(int i)
        {
            return (InsurancePojo) Insurance.elementAt(i);
        }

        public void setInsurance(int index, InsurancePojo value)
        {
            Insurance.setElementAt(value,index);
        }
}
