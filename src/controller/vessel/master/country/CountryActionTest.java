/**
 * 
 */
package controller.vessel.master.country;
import org.apache.struts2.StrutsTestCase;

import com.opensymphony.xwork2.ActionProxy;



/**
 * @author Siddhartha
 *
 */
public class CountryActionTest extends StrutsTestCase {
	/**
	 * @throws Exception
	 */
	public void testUserNoFieldFilledMessage() throws Exception {
        ActionProxy proxy = getActionProxy("/add");       
        CountryAction countryAction = (CountryAction) proxy.getAction();
        proxy.execute();
        assertNotNull(countryAction);
    }
}
