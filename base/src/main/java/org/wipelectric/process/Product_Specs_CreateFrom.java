/******************************************************************************
 * Product: Adempiere ERP & CRM Smart Business Solution                       *
 * This program is free software; you can redistribute it and/or modify it    *
 * under the terms version 2 of the GNU General Public License as published   *
 * by the Free Software Foundation. This program is distributed in the hope   *
 * that it will be useful, but WITHOUT ANY WARRANTY; without even the implied *
 * warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.           *
 * See the GNU General Public License for more details.                       *
 * You should have received a copy of the GNU General Public License along    *
 * with this program; if not, write to the Free Software Foundation, Inc.,    *
 * 59 Temple Place, Suite 330, Boston, MA 02111-1307 USA.                     *
 * For the text or an alternative of this public license, you may reach us    *
 * Copyright (C) 2003-2007 e-Evolution,SC. All Rights Reserved.               *
 * Contributor(s): Victor Perez www.e-evolution.com                           *
 *****************************************************************************/

package org.wipelectric.process;

import java.math.BigDecimal;
import java.util.Properties;
import java.util.logging.Level;

import org.compiere.process.ProcessInfoParameter;
import org.compiere.process.SvrProcess;
// import org.compiere.util.AdempiereSystemError;
import org.compiere.util.DB;
import org.compiere.util.Env;
// import org.eevolution.manufacturing.model.MPPProductBOM;
// import org.eevolution.manufacturing.model.MPPProductBOMLine;


/**
 *	Product_Specs_CopyFrom Process
 *	
 *	  
 *	
 *  @author Prapon Thavornkaew 
 *  @version v 1.0 2024/11/27 
 *  Call from : 
 */
public class Product_Specs_CreateFrom extends SvrProcess {
	/**					*/
	private int p_product_specification_id = 0;  
	private int p_specs_group_id  = 0;
	private int p_ad_user_id  = 0;
	private int no = 0;
	private Properties ctx = Env.getCtx();

	/**
	 *  Prepare - e.g., get Parameters.
	 */
	protected void prepare()
	{
		ProcessInfoParameter[] para = getParameter();

		for (int i = 0; i < para.length; i++) {
			String name = para[i].getParameterName();
			if (para[i].getParameter() == null)
				;
			else if (name.equals("LTH_Product_Specification_ID")) 
				p_product_specification_id = ((BigDecimal)para[i].getParameter()).intValue();
			else if (name.equals("LTH_Specs_Group_ID")) 
				p_specs_group_id = para[i].getParameterAsInt();
			else if (name.equals("AD_User_ID")) 
				p_ad_user_id = para[i].getParameterAsInt();
			else
				log.log(Level.SEVERE, "prepare - Unknown Parameter: " + name);
		}
	} //	prepare

	protected String doIt() throws Exception
	{
		//log.info("PP_Product_BOM_ID=" + p_PP_Product_BOM_ID);
		String sql= "SELECT lth_product_specs_list_import(" + p_product_specification_id + ", " + p_specs_group_id +", " + p_ad_user_id +") as i";
    	int i2 = DB.getSQLValue("i", sql);
	    System.out.println(" Return : " + i2);		
	    no=i2;
		return "";	    
	}
	
	@Override
	protected void postProcess(boolean success)
	{
		this.addLog("@Imported@=" + no);
	}
}
