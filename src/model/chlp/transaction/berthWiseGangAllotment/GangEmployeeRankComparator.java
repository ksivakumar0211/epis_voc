package model.chlp.transaction.berthWiseGangAllotment;

import java.util.Comparator;

/**
 * @author Dipanrc
 *
 */
public class GangEmployeeRankComparator implements Comparator<BerthWiseGangAllotmetRoleEBean> {


	@Override
	public int compare(BerthWiseGangAllotmetRoleEBean o1, BerthWiseGangAllotmetRoleEBean o2) {

		int priorityFirst = Integer.parseInt(o1.getPriority_desg());
		int priorityLast = Integer.parseInt(o2.getPriority_desg());
          return priorityFirst - priorityLast;
	}

}
