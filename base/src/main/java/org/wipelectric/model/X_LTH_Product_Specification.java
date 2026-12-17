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

import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.model.*;
import org.adempiere.core.domains.models.*;

/** Generated Model for LTH_Product_Specification
 *  @author Adempiere (generated) 
 *  @version Release 3.9.3 - $Id$ */
public class X_LTH_Product_Specification extends PO implements I_LTH_Product_Specification, I_Persistent 
{

	/**
	 *
	 */
	private static final long serialVersionUID = 25690716L;

    /** Standard Constructor */
    public X_LTH_Product_Specification (Properties ctx, int LTH_Product_Specification_ID, String trxName)
    {
      super (ctx, LTH_Product_Specification_ID, trxName);
      /** if (LTH_Product_Specification_ID == 0)
        {
			setLTH_Product_Specification_ID (0);
        } */
    }

    /** Load Constructor */
    public X_LTH_Product_Specification (Properties ctx, ResultSet rs, String trxName)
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
      StringBuffer sb = new StringBuffer ("X_LTH_Product_Specification[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	/** Set Copy From.
		@param CopyFrom 
		Copy From Record
	  */
	public void setCopyFrom (String CopyFrom)
	{
		set_Value (COLUMNNAME_CopyFrom, CopyFrom);
	}

	/** Get Copy From.
		@return Copy From Record
	  */
	public String getCopyFrom () 
	{
		return (String)get_Value(COLUMNNAME_CopyFrom);
	}

	/** Set DocApprove.
		@param DocApprove DocApprove	  */
	public void setDocApprove (String DocApprove)
	{
		set_Value (COLUMNNAME_DocApprove, DocApprove);
	}

	/** Get DocApprove.
		@return DocApprove	  */
	public String getDocApprove () 
	{
		return (String)get_Value(COLUMNNAME_DocApprove);
	}

	/** Set Document Note.
		@param DocumentNote 
		Additional information for a Document
	  */
	public void setDocumentNote (String DocumentNote)
	{
		set_Value (COLUMNNAME_DocumentNote, DocumentNote);
	}

	/** Get Document Note.
		@return Additional information for a Document
	  */
	public String getDocumentNote () 
	{
		return (String)get_Value(COLUMNNAME_DocumentNote);
	}

	/** Set DoSomething.
		@param DoSomething DoSomething	  */
	public void setDoSomething (String DoSomething)
	{
		set_Value (COLUMNNAME_DoSomething, DoSomething);
	}

	/** Get DoSomething.
		@return DoSomething	  */
	public String getDoSomething () 
	{
		return (String)get_Value(COLUMNNAME_DoSomething);
	}

	/** Set Comment/Help.
		@param Help 
		Comment or Hint
	  */
	public void setHelp (String Help)
	{
		throw new IllegalArgumentException ("Help is virtual column");	}

	/** Get Comment/Help.
		@return Comment or Hint
	  */
	public String getHelp () 
	{
		return (String)get_Value(COLUMNNAME_Help);
	}

	/** Set Approved_FM.
		@param IsApproved_FM Approved_FM	  */
	public void setIsApproved_FM (boolean IsApproved_FM)
	{
		set_Value (COLUMNNAME_IsApproved_FM, Boolean.valueOf(IsApproved_FM));
	}

	/** Get Approved_FM.
		@return Approved_FM	  */
	public boolean isApproved_FM () 
	{
		Object oo = get_Value(COLUMNNAME_IsApproved_FM);
		if (oo != null) 
		{
			 if (oo instanceof Boolean) 
				 return ((Boolean)oo).booleanValue(); 
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Approved_MK.
		@param IsApproved_MK Approved_MK	  */
	public void setIsApproved_MK (boolean IsApproved_MK)
	{
		set_Value (COLUMNNAME_IsApproved_MK, Boolean.valueOf(IsApproved_MK));
	}

	/** Get Approved_MK.
		@return Approved_MK	  */
	public boolean isApproved_MK () 
	{
		Object oo = get_Value(COLUMNNAME_IsApproved_MK);
		if (oo != null) 
		{
			 if (oo instanceof Boolean) 
				 return ((Boolean)oo).booleanValue(); 
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Approved_PC.
		@param IsApproved_PC Approved_PC	  */
	public void setIsApproved_PC (boolean IsApproved_PC)
	{
		set_Value (COLUMNNAME_IsApproved_PC, Boolean.valueOf(IsApproved_PC));
	}

	/** Get Approved_PC.
		@return Approved_PC	  */
	public boolean isApproved_PC () 
	{
		Object oo = get_Value(COLUMNNAME_IsApproved_PC);
		if (oo != null) 
		{
			 if (oo instanceof Boolean) 
				 return ((Boolean)oo).booleanValue(); 
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Approved_TN.
		@param IsApproved_TN Approved_TN	  */
	public void setIsApproved_TN (boolean IsApproved_TN)
	{
		set_Value (COLUMNNAME_IsApproved_TN, Boolean.valueOf(IsApproved_TN));
	}

	/** Get Approved_TN.
		@return Approved_TN	  */
	public boolean isApproved_TN () 
	{
		Object oo = get_Value(COLUMNNAME_IsApproved_TN);
		if (oo != null) 
		{
			 if (oo instanceof Boolean) 
				 return ((Boolean)oo).booleanValue(); 
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Product Specification.
		@param LTH_Product_Specification_ID Product Specification	  */
	public void setLTH_Product_Specification_ID (int LTH_Product_Specification_ID)
	{
		if (LTH_Product_Specification_ID < 1) 
			set_ValueNoCheck (COLUMNNAME_LTH_Product_Specification_ID, null);
		else 
			set_ValueNoCheck (COLUMNNAME_LTH_Product_Specification_ID, Integer.valueOf(LTH_Product_Specification_ID));
	}

	/** Get Product Specification.
		@return Product Specification	  */
	public int getLTH_Product_Specification_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_LTH_Product_Specification_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	public I_LTH_Specs_Group getLTH_Specs_Group() throws RuntimeException
    {
		return (I_LTH_Specs_Group)MTable.get(getCtx(), I_LTH_Specs_Group.Table_Name)
			.getPO(getLTH_Specs_Group_ID(), get_TrxName());	}

	/** Set Product Specs Group.
		@param LTH_Specs_Group_ID 
		Group of Specificaton 
	  */
	public void setLTH_Specs_Group_ID (int LTH_Specs_Group_ID)
	{
		if (LTH_Specs_Group_ID < 1) 
			set_Value (COLUMNNAME_LTH_Specs_Group_ID, null);
		else 
			set_Value (COLUMNNAME_LTH_Specs_Group_ID, Integer.valueOf(LTH_Specs_Group_ID));
	}

	/** Get Product Specs Group.
		@return Group of Specificaton 
	  */
	public int getLTH_Specs_Group_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_LTH_Specs_Group_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	public org.adempiere.core.domains.models.I_M_Product getM_Product() throws RuntimeException
    {
		return (org.adempiere.core.domains.models.I_M_Product)MTable.get(getCtx(), org.adempiere.core.domains.models.I_M_Product.Table_Name)
			.getPO(getM_Product_ID(), get_TrxName());	}

	/** Set Product.
		@param M_Product_ID 
		Product, Service, Item
	  */
	public void setM_Product_ID (int M_Product_ID)
	{
		if (M_Product_ID < 1) 
			set_Value (COLUMNNAME_M_Product_ID, null);
		else 
			set_Value (COLUMNNAME_M_Product_ID, Integer.valueOf(M_Product_ID));
	}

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

	/** Set Immutable Universally Unique Identifier.
		@param UUID 
		Immutable Universally Unique Identifier
	  */
	public void setUUID (String UUID)
	{
		set_Value (COLUMNNAME_UUID, UUID);
	}

	/** Get Immutable Universally Unique Identifier.
		@return Immutable Universally Unique Identifier
	  */
	public String getUUID () 
	{
		return (String)get_Value(COLUMNNAME_UUID);
	}
}