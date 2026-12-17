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
 *                 Teo Sarca, www.arhipac.ro                                  *
 *****************************************************************************/
package org.wipelectric.process;


import java.util.logging.Level;

import org.adempiere.exceptions.AdempiereException;
import org.adempiere.exceptions.FillMandatoryException;
import org.compiere.model.MQuery;
import org.compiere.model.MTable;
import org.compiere.model.PrintInfo;
import org.compiere.print.MPrintFormat;
import org.compiere.print.ReportCtl;
import org.compiere.print.ReportEngine;
import org.compiere.process.ClientProcess;
import org.compiere.process.ProcessInfoParameter;
import org.compiere.process.SvrProcess;
import org.eevolution.manufacturing.model.MPPPeriod;
import org.compiere.util.DB;

/**
 * Complete & Print Manufacturing Order
 * @author prapon
 * 2026/06/18
 */
public class ROP_Recalculate extends SvrProcess
implements ClientProcess
{
	/** The Order */
	private int p_PP_Period_ID = 0;
	private boolean p_IsRecalculate = false;
	@SuppressWarnings("unused")

	/**
	 * Prepare - e.g., get Parameters.
	 */
	protected void prepare()
	{
		for (ProcessInfoParameter para : getParameter())
		{
			String name = para.getParameterName();
			if (para.getParameter() == null)
				;
			else if (name.equals("PP_Period_ID"))
				p_PP_Period_ID = para.getParameterAsInt();
			else if (name.equals("IsRecalculate"))
				p_IsRecalculate = para.getParameterAsBoolean();
			else
				log.log(Level.SEVERE, "prepare - Unknown Parameter: " + name);
		}
	} // prepare

	/**
	 * Perform process.
	 * 
	 * @return Message (clear text)
	 * @throws Exception
	 *             if not successful
	 */
	protected String doIt() throws Exception
	{

		if (p_PP_Period_ID == 0)
		{
			throw new FillMandatoryException(MPPPeriod.COLUMNNAME_PP_Period_ID);
		}

		if (p_IsRecalculate)
		{	// 
			String sql= "SELECT lth_rop_recal(" + p_PP_Period_ID +") as i";
    		int i2 = DB.getSQLValue("i", sql);
	    	System.out.println(" Return : " + i2);		    	
		}

		return "@OK@";

	} // doIt
	
} // 
