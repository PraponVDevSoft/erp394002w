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

/** Generated Model for LTH_LogSheet
 *  @author Adempiere (generated) 
 *  @version Release 3.9.3 - $Id$ */
public class X_LTH_LogSheet extends PO implements I_LTH_LogSheet, I_Persistent 
{

	/**
	 *
	 */
	private static final long serialVersionUID = 25680514L;

    /** Standard Constructor */
    public X_LTH_LogSheet (Properties ctx, int LTH_LogSheet_ID, String trxName)
    {
      super (ctx, LTH_LogSheet_ID, trxName);
      /** if (LTH_LogSheet_ID == 0)
        {
			setLogSheetType (null);
			setLTH_LogSheet_ID (0);
			setName (null);
			setValue (null);
        } */
    }

    /** Load Constructor */
    public X_LTH_LogSheet (Properties ctx, ResultSet rs, String trxName)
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
      StringBuffer sb = new StringBuffer ("X_LTH_LogSheet[")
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

	/** LogSheetType AD_Reference_ID=1000013 */
	public static final int LOGSHEETTYPE_AD_Reference_ID=1000013;
	/** BodySeries = BodySeries */
	public static final String LOGSHEETTYPE_BodySeries = "BodySeries";
	/** CRI = CRI */
	public static final String LOGSHEETTYPE_CRI = "CRI";
	/** Function = Function */
	public static final String LOGSHEETTYPE_Function = "Function";
	/** LEDs = LEDs */
	public static final String LOGSHEETTYPE_LEDs = "LEDs";
	/** Lens = Lens */
	public static final String LOGSHEETTYPE_Lens = "Lens";
	/** Lumen = Lumen */
	public static final String LOGSHEETTYPE_Lumen = "Lumen";
	/** Mode = Mode */
	public static final String LOGSHEETTYPE_Mode = "Mode";
	/** Model = Model */
	public static final String LOGSHEETTYPE_Model = "Model";
	/** Power = Power */
	public static final String LOGSHEETTYPE_Power = "Power";
	/** TC = TC */
	public static final String LOGSHEETTYPE_TC = "TC";
	/** THDi = THDi */
	public static final String LOGSHEETTYPE_THDi = "THDi";
	/** Tube = Tube */
	public static final String LOGSHEETTYPE_Tube = "Tube";
	/** Type = Type */
	public static final String LOGSHEETTYPE_Type = "Type";
	/** Wiring = Wiring */
	public static final String LOGSHEETTYPE_Wiring = "Wiring";
	/** Set Log Sheet Type.
		@param LogSheetType Log Sheet Type	  */
	public void setLogSheetType (String LogSheetType)
	{

		set_Value (COLUMNNAME_LogSheetType, LogSheetType);
	}

	/** Get Log Sheet Type.
		@return Log Sheet Type	  */
	public String getLogSheetType () 
	{
		return (String)get_Value(COLUMNNAME_LogSheetType);
	}

	/** Set Log Sheet.
		@param LTH_LogSheet_ID Log Sheet	  */
	public void setLTH_LogSheet_ID (int LTH_LogSheet_ID)
	{
		if (LTH_LogSheet_ID < 1) 
			set_ValueNoCheck (COLUMNNAME_LTH_LogSheet_ID, null);
		else 
			set_ValueNoCheck (COLUMNNAME_LTH_LogSheet_ID, Integer.valueOf(LTH_LogSheet_ID));
	}

	/** Get Log Sheet.
		@return Log Sheet	  */
	public int getLTH_LogSheet_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_LTH_LogSheet_ID);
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