/******************************************************************************
 * Product: ADempiere ERP & CRM Smart Business Solution                       *
 * Copyright (C) 2006-2017 ADempiere Foundation, All Rights Reserved.         *
 * This program is free software, you can redistribute it and/or modify it    *
 * under the terms version 2 of the GNU General Public License as published   *
 * or (at your option) any later version.										*
 * by the Free Software Foundation. This program is distributed in the hope   *
 * that it will be useful, but WITHOUT ANY WARRANTY, without even the implied *
 * warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.           *
 * See the GNU General Public License for more details.                       *
 * You should have received a copy of the GNU General Public License along    *
 * with this program, if not, write to the Free Software Foundation, Inc.,    *
 * 59 Temple Place, Suite 330, Boston, MA 02111-1307 USA.                     *
 * For the text or an alternative of this public license, you may reach us    *
 * or via info@adempiere.net or http://www.adempiere.net/license.html         *
 *****************************************************************************/
/** Generated Model - DO NOT CHANGE */
package org.wipelectric.model;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.model.*;
import org.adempiere.core.domains.models.*;
import org.compiere.util.Env;

/** Generated Model for PP_MatControlLine
 *  @author Adempiere (generated) 
 *  @version Release 3.9.3 - $Id$ */
public class X_PP_MatControlLine extends PO implements I_PP_MatControlLine, I_Persistent 
{

	/**
	 *
	 */
	private static final long serialVersionUID = 25690716L;

    /** Standard Constructor */
    public X_PP_MatControlLine (Properties ctx, int PP_MatControlLine_ID, String trxName)
    {
      super (ctx, PP_MatControlLine_ID, trxName);
      /** if (PP_MatControlLine_ID == 0)
        {
			setPP_MatControl_ID (0);
			setPP_MatControlLine_ID (0);
			setPP_Order_ID (0);
			setQty (Env.ZERO);
        } */
    }

    /** Load Constructor */
    public X_PP_MatControlLine (Properties ctx, ResultSet rs, String trxName)
    {
      super (ctx, rs, trxName);
    }

    /** AccessLevel
      * @return 3 - Client - Org 
      */
    protected int get_AccessLevel()
    {
      return accessLevel.intValue();
    }

    /** Load Meta Data */
    protected POInfo initPO (Properties ctx)
    {
      POInfo poi = POInfo.getPOInfo (ctx, Table_ID, get_TrxName());
      return poi;
    }

    public String toString()
    {
      StringBuffer sb = new StringBuffer ("X_PP_MatControlLine[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	/** Set Line No.
		@param Line 
		Unique line for this document
	  */
	public void setLine (int Line)
	{
		set_Value (COLUMNNAME_Line, Integer.valueOf(Line));
	}

	/** Get Line No.
		@return Unique line for this document
	  */
	public int getLine () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_Line);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	public I_M_AttributeSetInstance getM_AttributeSetInstance() throws RuntimeException
    {
		return (I_M_AttributeSetInstance)MTable.get(getCtx(), I_M_AttributeSetInstance.Table_Name)
			.getPO(getM_AttributeSetInstance_ID(), get_TrxName());	}

	/** Set Attribute Set Instance.
		@param M_AttributeSetInstance_ID 
		Product Attribute Set Instance
	  */
	public void setM_AttributeSetInstance_ID (int M_AttributeSetInstance_ID)
	{
		throw new IllegalArgumentException ("M_AttributeSetInstance_ID is virtual column");	}

	/** Get Attribute Set Instance.
		@return Product Attribute Set Instance
	  */
	public int getM_AttributeSetInstance_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_M_AttributeSetInstance_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Product.
		@param M_Product_ID 
		Product, Service, Item
	  */
	public void setM_Product_ID (int M_Product_ID)
	{
		throw new IllegalArgumentException ("M_Product_ID is virtual column");	}

	/** Get Product.
		@return Product, Service, Item
	  */
	public int getM_Product_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_M_Product_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	public I_PP_MatControl getPP_MatControl() throws RuntimeException
    {
		return (I_PP_MatControl)MTable.get(getCtx(), I_PP_MatControl.Table_Name)
			.getPO(getPP_MatControl_ID(), get_TrxName());	}

	/** Set PP_MatControl.
		@param PP_MatControl_ID PP_MatControl	  */
	public void setPP_MatControl_ID (int PP_MatControl_ID)
	{
		if (PP_MatControl_ID < 1) 
			set_Value (COLUMNNAME_PP_MatControl_ID, null);
		else 
			set_Value (COLUMNNAME_PP_MatControl_ID, Integer.valueOf(PP_MatControl_ID));
	}

	/** Get PP_MatControl.
		@return PP_MatControl	  */
	public int getPP_MatControl_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_PP_MatControl_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set PP_MatControlLine.
		@param PP_MatControlLine_ID PP_MatControlLine	  */
	public void setPP_MatControlLine_ID (int PP_MatControlLine_ID)
	{
		if (PP_MatControlLine_ID < 1) 
			set_ValueNoCheck (COLUMNNAME_PP_MatControlLine_ID, null);
		else 
			set_ValueNoCheck (COLUMNNAME_PP_MatControlLine_ID, Integer.valueOf(PP_MatControlLine_ID));
	}

	/** Get PP_MatControlLine.
		@return PP_MatControlLine	  */
	public int getPP_MatControlLine_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_PP_MatControlLine_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	public org.adempiere.core.domains.models.I_PP_Order getPP_Order() throws RuntimeException
    {
		return (org.adempiere.core.domains.models.I_PP_Order)MTable.get(getCtx(), org.adempiere.core.domains.models.I_PP_Order.Table_Name)
			.getPO(getPP_Order_ID(), get_TrxName());	}

	/** Set Manufacturing Order.
		@param PP_Order_ID 
		Manufacturing Order
	  */
	public void setPP_Order_ID (int PP_Order_ID)
	{
		if (PP_Order_ID < 1) 
			set_Value (COLUMNNAME_PP_Order_ID, null);
		else 
			set_Value (COLUMNNAME_PP_Order_ID, Integer.valueOf(PP_Order_ID));
	}

	/** Get Manufacturing Order.
		@return Manufacturing Order
	  */
	public int getPP_Order_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_PP_Order_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set BOM & Formula MFG.
		@param PP_Product_BOM_MFG_ID 
		BOM & Formula MFG
	  */
	public void setPP_Product_BOM_MFG_ID (int PP_Product_BOM_MFG_ID)
	{
		throw new IllegalArgumentException ("PP_Product_BOM_MFG_ID is virtual column");	}

	/** Get BOM & Formula MFG.
		@return BOM & Formula MFG
	  */
	public int getPP_Product_BOM_MFG_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_PP_Product_BOM_MFG_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Quantity.
		@param Qty 
		Quantity
	  */
	public void setQty (BigDecimal Qty)
	{
		set_Value (COLUMNNAME_Qty, Qty);
	}

	/** Get Quantity.
		@return Quantity
	  */
	public BigDecimal getQty () 
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_Qty);
		if (bd == null)
			 return Env.ZERO;
		return bd;
	}

	/** Set Quantity.
		@param QtyEntered 
		The Quantity Entered is based on the selected UoM
	  */
	public void setQtyEntered (BigDecimal QtyEntered)
	{
		throw new IllegalArgumentException ("QtyEntered is virtual column");	}

	/** Get Quantity.
		@return The Quantity Entered is based on the selected UoM
	  */
	public BigDecimal getQtyEntered () 
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_QtyEntered);
		if (bd == null)
			 return Env.ZERO;
		return bd;
	}
}