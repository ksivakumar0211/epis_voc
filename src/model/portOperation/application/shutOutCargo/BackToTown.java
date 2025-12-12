package model.portOperation.application.shutOutCargo;

import java.io.Serializable;

public class BackToTown implements Serializable {
    public BackToTown() {
    }

    private ShutOutCargoHdr shutout;


    public void setShutout(ShutOutCargoHdr shutout) {
        this.shutout = shutout;
    }

    public ShutOutCargoHdr getShutout() {
        if(shutout==null) shutout = new ShutOutCargoHdr();  
        return shutout;
        
    }
}
