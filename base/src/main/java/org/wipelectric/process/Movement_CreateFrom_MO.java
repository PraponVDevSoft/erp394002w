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

//import java.math.BigDecimal;
//import java.util.Properties;
import java.util.logging.Level;

import org.compiere.process.ProcessInfoParameter;
import org.compiere.process.SvrProcess;
// import org.compiere.util.AdempiereSystemError;
import org.compiere.util.DB;
import org.compiere.util.Env;
// import org.eevolution.manufacturing.model.MPPProductBOM;
// import org.eevolution.manufacturing.model.MPPProductBOMLine;


/**
 *	MatControl_CreateFrom_MO
 *  @author Prapon Thavornkaew 
 *  @version v 1.0 2025/11/13, 2026/01/29
 *  Call from :
 *   
 *  get data from M_MovementLine into T_MovementLine
 */
public class Movement_CreateFrom_MO extends SvrProcess {
	/**					*/
	private int p_movement_id = 0;  
	private int no = 0;
	// private Properties ctx = Env.getCtx();

	/**
	 *  Prepare - e.g., get Parameters.
	 */
	protected void prepare()
	{
		ProcessInfoParameter[] para = getParameter();
		p_movement_id = getRecord_ID();
		System.out.println(" Get Record is = " + p_movement_id);		
		for (int i = 0; i < para.length; i++) {
			String name = para[i].getParameterName();
			if (para[i].getParameter() == null)
				;
			else if (name.equals("M_Movement_ID")) 
				//p_movement_id = para[i].getParameterAsInt(); 
				//((BigDecimal)para[i].getParameter()).intValue();
				System.out.println(" Parameter is : " + para[i].getParameterName());
			else
				log.log(Level.SEVERE, "prepare - Unknown Parameter: " + name);
		}				
	} //	prepare

	protected String doIt() throws Exception
	{
		//log.info("_ID=" + p_movement_id);
		// 	step-1 insert into T_MovementLine for edit, select and filter
		if (p_movement_id>0) {
			String sql= "SELECT lth_movement_createfrom_mo(" + p_movement_id +") as i";
    		int i2 = DB.getSQLValue("i", sql);
    		System.out.println(" Return : " + i2);		
    		no=i2;
		} else {
			System.out.println(" Parameter is " + p_movement_id);
		}    		
		return "";	    
	}
	
	@Override
	protected void postProcess(boolean success)
	{
		this.addLog("@Imported@=" + no);
	}
}
