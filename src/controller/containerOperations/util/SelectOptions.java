package controller.containerOperations.util;

import java.util.ArrayList;

import controller.common.pageControl.CntCombo;

public class SelectOptions {
	
	public static ArrayList <CntCombo> containerLengthList(){
		ArrayList<CntCombo> list = new ArrayList<CntCombo>();
		list.add(new CntCombo("20", "20"));
		list.add(new CntCombo("40", "40"));
		list.add(new CntCombo("45", "45"));
		list.add(new CntCombo("48", "48"));
		list.add(new CntCombo("53", "53"));
		return list;
	}
	
	public static ArrayList <CntCombo> containerLengthList204045(){
		ArrayList<CntCombo> list = new ArrayList<CntCombo>();
		list.add(new CntCombo("20", "20"));
		list.add(new CntCombo("40", "40"));
		list.add(new CntCombo("45", "40 Plus"));
		return list;
	}
	
	public static ArrayList <CntCombo> containerLengthList20(){
		ArrayList<CntCombo> list = new ArrayList<CntCombo>();
		list.add(new CntCombo("20", "20"));
		list.add(new CntCombo("40", "20 Plus"));
		return list;
	}
	
	public static ArrayList <CntCombo> vesselTypeList(){
		ArrayList<CntCombo> list = new ArrayList<CntCombo>();
		list.add(new CntCombo("F", "Foreign"));
		list.add(new CntCombo("C", "Coastal"));
		return list;
	}
	
	public static ArrayList <CntCombo> movementTypeList(){
		ArrayList<CntCombo> list = new ArrayList<CntCombo>();
		list.add(new CntCombo("E", "Export"));
		list.add(new CntCombo("I", "Import"));
		list.add(new CntCombo("T", "Transhipment"));
		return list;
	}
	
	public static ArrayList <CntCombo> loadingStatusList(){
		ArrayList<CntCombo> list = new ArrayList<CntCombo>();
		list.add(new CntCombo("E", "Empty"));
		list.add(new CntCombo("F", "Full"));
		return list;
	}
	
	public static ArrayList <CntCombo> daySlabList(){
		ArrayList<CntCombo> list = new ArrayList<CntCombo>();
		
		//for out side security wall 0 used
		//Import
		list.add(new CntCombo("1", "6  to 15 Days Import Export"));
		list.add(new CntCombo("2", "16 to 22 Days Import Export"));
		list.add(new CntCombo("3", "23 to -- Days Import Export"));
		list.add(new CntCombo("1", "3 to 7 Days Import Export"));
		list.add(new CntCombo("2", "8 to 15 Days Import Export"));
		list.add(new CntCombo("3", "16 to -- Days Import Export"));
		list.add(new CntCombo("4", "5 to 7 Days Import Export"));
		
		
		//Transhipment
		list.add(new CntCombo("6", "16 to 30 Days Transhipment"));
		list.add(new CntCombo("7", "31 to -- Days Transhipment"));
		
		
		return list;
	}
	
	public static ArrayList <CntCombo> securityTypeList(){
		ArrayList<CntCombo> list = new ArrayList<CntCombo>();
		list.add(new CntCombo("I", "In side"));
		list.add(new CntCombo("O", "Out side"));
		return list;
	}
	
	public static ArrayList <CntCombo> currencyList(){
		ArrayList<CntCombo> list = new ArrayList<CntCombo>();
		list.add(new CntCombo("USD", "USD"));
		list.add(new CntCombo("INR", "INR"));
		return list;
	}
	
	public static ArrayList <CntCombo> yesNoList(){
		ArrayList<CntCombo> list = new ArrayList<CntCombo>();
		list.add(new CntCombo("Yes", "Yes"));
		list.add(new CntCombo("No", "No"));
		return list;
	}
	
	public static ArrayList <CntCombo> noYesList(){
		ArrayList<CntCombo> list = new ArrayList<CntCombo>();
		list.add(new CntCombo("No", "No"));
		list.add(new CntCombo("Yes", "Yes"));
		return list;
	}
	public static ArrayList <CntCombo> yesNoBlankList(){
		ArrayList<CntCombo> list = new ArrayList<CntCombo>();
		list.add(new CntCombo("", ""));
		list.add(new CntCombo("Yes", "Yes"));
		list.add(new CntCombo("No", "No"));
		return list;
	}
	
	public static ArrayList <CntCombo> entryTypeList(){
		ArrayList<CntCombo> list = new ArrayList<CntCombo>();
		list.add(new CntCombo("GATE", "GATE"));
		list.add(new CntCombo("VESSEL", "VESSEL"));
		list.add(new CntCombo("RAIL", "RAIL"));
		return list;
	}
	
	public static ArrayList <CntCombo> handlingOpeartionTypeList(){
		ArrayList<CntCombo> list = new ArrayList<CntCombo>();
		list.add(new CntCombo("LDGorULD", "Loading or Unloading"));
		list.add(new CntCombo("TtBOrBtT", "Trailer(T) to Berth(B) or B to T -ICD"));
		return list;
	}
	
	public static ArrayList <CntCombo> zoneList(){
		ArrayList<CntCombo> list = new ArrayList<CntCombo>();
		list.add(new CntCombo("A", "A"));
		//list.add(new CntCombo("B", "B"));
		
		return list;
	}
	
	
	
		
}
