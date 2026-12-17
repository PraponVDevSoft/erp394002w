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
import org.compiere.util.KeyNamePair;

/** Generated Model for LTH_Specs_List
 *  @author Adempiere (generated) 
 *  @version Release 3.9.3 - $Id$ */
public class X_LTH_Specs_List extends PO implements I_LTH_Specs_List, I_Persistent 
{

	/**
	 *
	 */
	private static final long serialVersionUID = 25690716L;

    /** Standard Constructor */
    public X_LTH_Specs_List (Properties ctx, int LTH_Specs_List_ID, String trxName)
    {
      super (ctx, LTH_Specs_List_ID, trxName);
      /** if (LTH_Specs_List_ID == 0)
        {
        } */
    }

    /** Load Constructor */
    public X_LTH_Specs_List (Properties ctx, ResultSet rs, String trxName)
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
      StringBuffer sb = new StringBuffer ("X_LTH_Specs_List[")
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

	/** Set List of Specs.
		@param LTH_Specs_List_ID 
		List of Specificaton Items
	  */
	public void setLTH_Specs_List_ID (int LTH_Specs_List_ID)
	{
		if (LTH_Specs_List_ID < 1) 
			set_ValueNoCheck (COLUMNNAME_LTH_Specs_List_ID, null);
		else 
			set_ValueNoCheck (COLUMNNAME_LTH_Specs_List_ID, Integer.valueOf(LTH_Specs_List_ID));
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
		set_Value (COLUMNNAME_Name, Name);
	}

	/** Get Name.
		@return Alphanumeric identifier of the entity
	  */
	public String getName () 
	{
		return (String)get_Value(COLUMNNAME_Name);
	}

    /** Get Record ID/ColumnName
        @return ID/ColumnName pair
      */
    public KeyNamePair getKeyNamePair() 
    {
        return new KeyNamePair(get_ID(), getName());
    }

	/** Set Name 2.
		@param Name2 
		Additional Name
	  */
	public void setName2 (String Name2)
	{
		set_Value (COLUMNNAME_Name2, Name2);
	}

	/** Get Name 2.
		@return Additional Name
	  */
	public String getName2 () 
	{
		return (String)get_Value(COLUMNNAME_Name2);
	}

	/** Set Note.
		@param Note 
		Optional additional user defined information
	  */
	public void setNote (String Note)
	{
		set_Value (COLUMNNAME_Note, Note);
	}

	/** Get Note.
		@return Optional additional user defined information
	  */
	public String getNote () 
	{
		return (String)get_Value(COLUMNNAME_Note);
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

	/** Set Search Key.
		@param Value 
		Search key for the record in the format required - must be unique
	  */
	public void setValue (String Value)
	{
		set_Value (COLUMNNAME_Value, Value);
	}

	/** Get Search Key.
		@return Search key for the record in the format required - must be unique
	  */
	public String getValue () 
	{
		return (String)get_Value(COLUMNNAME_Value);
	}
}