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

/** Generated Model for LTH_Product_Specs_List
 *  @author Adempiere (generated) 
 *  @version Release 3.9.3 - $Id$ */
public class X_LTH_Product_Specs_List extends PO implements I_LTH_Product_Specs_List, I_Persistent 
{

	/**
	 *
	 */
	private static final long serialVersionUID = 25690716L;

    /** Standard Constructor */
    public X_LTH_Product_Specs_List (Properties ctx, int LTH_Product_Specs_List_ID, String trxName)
    {
      super (ctx, LTH_Product_Specs_List_ID, trxName);
      /** if (LTH_Product_Specs_List_ID == 0)
        {
        } */
    }

    /** Load Constructor */
    public X_LTH_Product_Specs_List (Properties ctx, ResultSet rs, String trxName)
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
      StringBuffer sb = new StringBuffer ("X_LTH_Product_Specs_List[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	/** Set Description.
		@param Description 
		Optional short description of the record
	  */
	public void setDescription (String Description)
	{
		set_Value (COLUMNNAME_Description, Description);
	}

	/** Get Description.
		@return Optional short description of the record
	  */
	public String getDescription () 
	{
		return (String)get_Value(COLUMNNAME_Description);
	}

	/** Set Same Line.
		@param IsSameLine 
		Displayed on same line as previous field
	  */
	public void setIsSameLine (boolean IsSameLine)
	{
		set_Value (COLUMNNAME_IsSameLine, Boolean.valueOf(IsSameLine));
	}

	/** Get Same Line.
		@return Displayed on same line as previous field
	  */
	public boolean isSameLine () 
	{
		Object oo = get_Value(COLUMNNAME_IsSameLine);
		if (oo != null) 
		{
			 if (oo instanceof Boolean) 
				 return ((Boolean)oo).booleanValue(); 
			return "Y".equals(oo);
		}
		return false;
	}

	public I_LTH_Product_Specification getLTH_Product_Specification() throws RuntimeException
    {
		return (I_LTH_Product_Specification)MTable.get(getCtx(), I_LTH_Product_Specification.Table_Name)
			.getPO(getLTH_Product_Specification_ID(), get_TrxName());	}

	/** Set Product Specification.
		@param LTH_Product_Specification_ID Product Specification	  */
	public void setLTH_Product_Specification_ID (int LTH_Product_Specification_ID)
	{
		if (LTH_Product_Specification_ID < 1) 
			set_Value (COLUMNNAME_LTH_Product_Specification_ID, null);
		else 
			set_Value (COLUMNNAME_LTH_Product_Specification_ID, Integer.valueOf(LTH_Product_Specification_ID));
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

	/** Set Product Specs List.
		@param LTH_Product_Specs_List_ID 
		Product Specs List
	  */
	public void setLTH_Product_Specs_List_ID (int LTH_Product_Specs_List_ID)
	{
		if (LTH_Product_Specs_List_ID < 1) 
			set_ValueNoCheck (COLUMNNAME_LTH_Product_Specs_List_ID, null);
		else 
			set_ValueNoCheck (COLUMNNAME_LTH_Product_Specs_List_ID, Integer.valueOf(LTH_Product_Specs_List_ID));
	}

	/** Get Product Specs List.
		@return Product Specs List
	  */
	public int getLTH_Product_Specs_List_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_LTH_Product_Specs_List_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	public I_LTH_Specs getLTH_Specs() throws RuntimeException
    {
		return (I_LTH_Specs)MTable.get(getCtx(), I_LTH_Specs.Table_Name)
			.getPO(getLTH_Specs_ID(), get_TrxName());	}

	/** Set Specs.
		@param LTH_Specs_ID 
		Items of Specificaton
	  */
	public void setLTH_Specs_ID (int LTH_Specs_ID)
	{
		if (LTH_Specs_ID < 1) 
			set_Value (COLUMNNAME_LTH_Specs_ID, null);
		else 
			set_Value (COLUMNNAME_LTH_Specs_ID, Integer.valueOf(LTH_Specs_ID));
	}

	/** Get Specs.
		@return Items of Specificaton
	  */
	public int getLTH_Specs_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_LTH_Specs_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	public I_LTH_Specs_List getLTH_Specs_List() throws RuntimeException
    {
		return (I_LTH_Specs_List)MTable.get(getCtx(), I_LTH_Specs_List.Table_Name)
			.getPO(getLTH_Specs_List_ID(), get_TrxName());	}

	/** Set List of Specs.
		@param LTH_Specs_List_ID 
		List of Specificaton Items
	  */
	public void setLTH_Specs_List_ID (int LTH_Specs_List_ID)
	{
		if (LTH_Specs_List_ID < 1) 
			set_Value (COLUMNNAME_LTH_Specs_List_ID, null);
		else 
			set_Value (COLUMNNAME_LTH_Specs_List_ID, Integer.valueOf(LTH_Specs_List_ID));
	}

	/** Get List of Specs.
		@return List of Specificaton Items
	  */
	public int getLTH_Specs_List_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_LTH_Specs_List_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Name.
		@param Name 
		Alphanumeric identifier of the entity
	  */
	public void setName (String Name)
	{
		throw new IllegalArgumentException ("Name is virtual column");	}

	/** Get Name.
		@return Alphanumeric identifier of the entity
	  */
	public String getName () 
	{
		return (String)get_Value(COLUMNNAME_Name);
	}

	/** Set Name 2.
		@param Name2 
		Additional Name
	  */
	public void setName2 (String Name2)
	{
		throw new IllegalArgumentException ("Name2 is virtual column");	}

	/** Get Name 2.
		@return Additional Name
	  */
	public String getName2 () 
	{
		return (String)get_Value(COLUMNNAME_Name2);
	}

	/** Set Sequence.
		@param SeqNo 
		Method of ordering records; lowest number comes first
	  */
	public void setSeqNo (int SeqNo)
	{
		set_Value (COLUMNNAME_SeqNo, Integer.valueOf(SeqNo));
	}

	/** Get Sequence.
		@return Method of ordering records; lowest number comes first
	  */
	public int getSeqNo () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_SeqNo);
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