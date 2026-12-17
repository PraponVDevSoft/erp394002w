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

/** Generated Model for LTH_Specs_Group_List
 *  @author Adempiere (generated) 
 *  @version Release 3.9.3 - $Id$ */
public class X_LTH_Specs_Group_List extends PO implements I_LTH_Specs_Group_List, I_Persistent 
{

	/**
	 *
	 */
	private static final long serialVersionUID = 25690716L;

    /** Standard Constructor */
    public X_LTH_Specs_Group_List (Properties ctx, int LTH_Specs_Group_List_ID, String trxName)
    {
      super (ctx, LTH_Specs_Group_List_ID, trxName);
      /** if (LTH_Specs_Group_List_ID == 0)
        {
        } */
    }

    /** Load Constructor */
    public X_LTH_Specs_Group_List (Properties ctx, ResultSet rs, String trxName)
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
      StringBuffer sb = new StringBuffer ("X_LTH_Specs_Group_List[")
        .append(get_ID()).append("]");
      return sb.toString();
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

	/** Set Specs Group List ID.
		@param LTH_Specs_Group_List_ID Specs Group List ID	  */
	public void setLTH_Specs_Group_List_ID (int LTH_Specs_Group_List_ID)
	{
		if (LTH_Specs_Group_List_ID < 1) 
			set_ValueNoCheck (COLUMNNAME_LTH_Specs_Group_List_ID, null);
		else 
			set_ValueNoCheck (COLUMNNAME_LTH_Specs_Group_List_ID, Integer.valueOf(LTH_Specs_Group_List_ID));
	}

	/** Get Specs Group List ID.
		@return Specs Group List ID	  */
	public int getLTH_Specs_Group_List_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_LTH_Specs_Group_List_ID);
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