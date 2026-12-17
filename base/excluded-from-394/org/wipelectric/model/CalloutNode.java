package org.wipelectric.model;

import java.util.ArrayList;
import java.util.Properties;

import org.compiere.model.CalloutEngine;
import org.compiere.model.GridField;
import org.compiere.model.GridTab;
import org.eevolution.model.MPPOrderNode;

import org.compiere.util.DB;

public class CalloutNode extends CalloutEngine 
{
   public String orderNode (Properties ctx, int WindowNo, GridTab mTab, GridField mField, Object value)
   {	
		String AttributeName = (String)AttributeName;
		String AttributeValue = (String)AttributeValue;
		if (AttributeValue.isEmpty()) {
			Integer PP_Order_ID = (Integer)mTab.getValue("PP_Order_ID");
			String sql= "SELECT lth_ppordernode( " + PP_Order_ID + " ) as i";
			int i2 = DB.getSQLValue("i", sql);
			System.out.println(" Return : " + i2);
		}
   }
}
   