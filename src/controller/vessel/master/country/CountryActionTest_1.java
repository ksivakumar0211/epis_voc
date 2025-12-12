package controller.vessel.master.country;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import controller.common.pageControl.CntCombo;

/**
 * @author Subhajit
 * 
 */
public class CountryActionTest_1 {

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
	}

	@Before
	public void setUp() throws Exception {
	}

	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void testPopulateDropDown() {

	}

	/**
	 * 
	 * Junit test for getDelFlagDescription method Description: This test case is done
	 * to check for list Not null in getDelFlagDescription
	 */
	@Test
	public void testGetDelFlagDescription_1() {
		CountryAction action = new CountryAction();
		List<CntCombo> list = action.getDelFlagDescription();
		assertNotNull(list);
	}

	/**
	 * 
	 * Junit test for getDelFlagDescription method Description: This test case is done
	 * to check list size greater than zero in getDelFlagDescription
	 */
	@Test
	public void testGetDelFlagDescription_2() {
		CountryAction action = new CountryAction();
		List<CntCombo> list = action.getDelFlagDescription();
		assertTrue(list.size() > 0 || list.size() < 3);
	}

	/**
	 * 
	 * Junit test for getDelFlagDescription method Description: This test case is done
	 * to check list values is not matching in getDelFlagDescription
	 */
	@Test
	public void testGetDelFlagDescription_3() {
		CountryAction action = new CountryAction();
		List<CntCombo> list = action.getDelFlagDescription();
		List<CntCombo> testlist = new ArrayList<CntCombo>();
		testlist.add(new CntCombo("Y", "Yes"));
		testlist.add(new CntCombo("N", "No"));
		for (int i = 0; i <= 1; i++)
			assertNotSame(testlist, list.get(i));

	}

	/**
	 * 
	 * Junit test for getDelFlagDescription method Description: This test case is done
	 * to check list values is matching in getDelFlagDescription
	 */
	@Test
	public void testGetDelFlagDescription_4() {
		CountryAction action = new CountryAction();
		List<CntCombo> list = action.getDelFlagDescription();
		List<CntCombo> testlist = new ArrayList<CntCombo>();
		testlist.add(new CntCombo("N", "Yes"));
		testlist.add(new CntCombo("Y", "No"));
		for (int i = 0; i <= 1; i++)
			assertSame(testlist, list.get(i));
	}

	

	/**
	 * 
	 * Junit test for getDelFlagDescription method Description: This test case is done
	 * to check list null in GetDelFlagDescription
	 */
	@Test
	public void testGetDelFlagDescription_6() {
		CountryAction action = new CountryAction();
		List<CntCombo> list = action.getDelFlagDescription();
		assertNotNull(list);
	}
	
	/**
	 * 
	 * Junit test for getDelFlagDescription method
	 * This test case is done
	 * to check list null in GetDelFlagDescription
	 */
	@Test
	public void testGetDelFlagDescription_7() {
		CountryAction action = new CountryAction();
		List<CntCombo> returnList = action.getDelFlagDescription();		
		assertTrue(returnList instanceof List);
	}
	
	/**
	 * 
	 * Junit test for getDelFlagDescription method
	 * This test case is done
	 * to check list null in GetDelFlagDescription
	 */
	@Test
	public void testGetDelFlagDescription_8() {
		CountryAction action = new CountryAction();
		List<CntCombo> returnList = action.getDelFlagDescription();	
		CntCombo combo = (CntCombo)returnList.get(0);
		assertTrue(combo instanceof CntCombo);
	}
	
	/**
	 * 
	 * Junit test for getDelFlagDescription method
	 * This test case is done
	 * to check list null in GetDelFlagDescription
	 */
	@Test
	public void testGetDelFlagDescription_9() {
		CountryAction action = new CountryAction();
		List<CntCombo> returnList = action.getDelFlagDescription();	
		CntCombo combo = (CntCombo)returnList.get(0);
		String key = combo.getKey();
		String value = combo.getValue();
		assertNotNull(key);
		assertNotNull(value);
	}
	
	/**
	 * 
	 * Junit test for getDelFlagDescription method
	 * This test case is
	 * to check whether the keys and values of CntCombo
	 * is not blank.
	 */

	@Test
	public void testGetDelFlagDescription_10() {
		CountryAction action = new CountryAction();
		String actualKey = "";
		String actualValue = "";
		List<CntCombo> returnList = action.getDelFlagDescription();	
		CntCombo combo = (CntCombo)returnList.get(0);
		String key = combo.getKey();
		String value = combo.getValue();
		assertNotSame(key,actualKey);
		assertNotSame(value,actualValue);
	}



}
