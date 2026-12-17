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

/** Generated Model for LTH_Approve
 *  @author Adempiere (generated) 
 *  @version Release 3.9.3 - $Id$ */
public class X_LTH_Approve extends PO implements I_LTH_Approve, I_Persistent 
{

	/**
	 *
	 */
	private static final long serialVersionUID = 25690716L;

    /** Standard Constructor */
    public X_LTH_Approve (Properties ctx, int LTH_Approve_ID, String trxName)
    {
      super (ctx, LTH_Approve_ID, trxName);
      /** if (LTH_Approve_ID == 0)
        {
			setIsApproved (false);
			setLTH_Approve_ID (0);
        } */
    }

    /** Load Constructor */
    public X_LTH_Approve (Properties ctx, ResultSet rs, String trxName)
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
      StringBuffer sb = new StringBuffer ("X_LTH_Approve[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	public org.adempiere.core.domains.models.I_AD_User getAD_User() throws RuntimeException
    {
		return (org.adempiere.core.domains.models.I_AD_User)MTable.get(getCtx(), org.adempiere.core.domains.models.I_AD_User.Table_Name)
			.getPO(getAD_User_ID(), get_TrxName());	}

	/** Set User/Contact.
		@param AD_User_ID 
		User within the system - Internal or Business Partner Contact
	  */
	public void setAD_User_ID (int AD_User_ID)
	{
		if (AD_User_ID < 1) 
			set_Value (COLUMNNAME_AD_User_ID, null);
		else 
			set_Value (COLUMNNAME_AD_User_ID, Integer.valueOf(AD_User_ID));
	}

	/** Get User/Contact.
		@return User within the system - Internal or Business Partner Contact
	  */
	public int getAD_User_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_AD_User_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Approve Role.
		@param Approve_Role 
		กลุ่มงานการอนุมัติ
	  */
	public void setApprove_Role (String Approve_Role)
	{
		set_Value (COLUMNNAME_Approve_Role, Approve_Role);
	}

	/** Get Approve Role.
		@return กลุ่มงานการอนุมัติ
	  */
	public String getApprove_Role () 
	{
		return (String)get_Value(COLUMNNAME_Approve_Role);
	}

	/** Set Date Approved.
		@param DateApproved 
		Date Approved
	  */
	public void setDateApproved (int DateApproved)
	{
		set_Value (COLUMNNAME_DateApproved, Integer.valueOf(DateApproved));
	}

	/** Get Date Approved.
		@return Date Approved
	  */
	public int getDateApproved () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_DateApproved);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Approved.
		@param IsApproved 
		Indicates if this document requires approval
	  */
	public void setIsApproved (boolean IsApproved)
	{
		set_Value (COLUMNNAME_IsApproved, Boolean.valueOf(IsApproved));
	}

	/** Get Approved.
		@return Indicates if this document requires approval
	  */
	public boolean isApproved () 
	{
		Object oo = get_Value(COLUMNNAME_IsApproved);
		if (oo != null) 
		{
			 if (oo instanceof Boolean) 
				 return ((Boolean)oo).booleanValue(); 
			return "Y".equals(oo);
		}
		return false;
	}

	public I_LTH_Approve_Category getLTH_Approve_Category() throws RuntimeException
    {
		return (I_LTH_Approve_Category)MTable.get(getCtx(), I_LTH_Approve_Category.Table_Name)
			.getPO(getLTH_Approve_Category_ID(), get_TrxName());	}

	/** Set Approve Category.
		@param LTH_Approve_Category_ID Approve Category	  */
	public void setLTH_Approve_Category_ID (int LTH_Approve_Category_ID)
	{
		if (LTH_Approve_Category_ID < 1) 
			set_Value (COLUMNNAME_LTH_Approve_Category_ID, null);
		else 
			set_Value (COLUMNNAME_LTH_Approve_Category_ID, Integer.valueOf(LTH_Approve_Category_ID));
	}

	/** Get Approve Category.
		@return Approve Category	  */
	public int getLTH_Approve_Category_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_LTH_Approve_Category_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Approve.
		@param LTH_Approve_ID Approve	  */
	public void setLTH_Approve_ID (int LTH_Approve_ID)
	{
		if (LTH_Approve_ID < 1) 
			set_ValueNoCheck (COLUMNNAME_LTH_Approve_ID, null);
		else 
			set_ValueNoCheck (COLUMNNAME_LTH_Approve_ID, Integer.valueOf(LTH_Approve_ID));
	}

	/** Get Approve.
		@return Approve	  */
	public int getLTH_Approve_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_LTH_Approve_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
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

	public org.adempiere.core.domains.models.I_PP_Product_BOM getPP_Product_BOM() throws RuntimeException
    {
		return (org.adempiere.core.domains.models.I_PP_Product_BOM)MTable.get(getCtx(), org.adempiere.core.domains.models.I_PP_Product_BOM.Table_Name)
			.getPO(getPP_Product_BOM_ID(), get_TrxName());	}

	/** Set BOM & Formula.
		@param PP_Product_BOM_ID 
		BOM & Formula
	  */
	public void setPP_Product_BOM_ID (int PP_Product_BOM_ID)
	{
		if (PP_Product_BOM_ID < 1) 
			set_Value (COLUMNNAME_PP_Product_BOM_ID, null);
		else 
			set_Value (COLUMNNAME_PP_Product_BOM_ID, Integer.valueOf(PP_Product_BOM_ID));
	}

	/** Get BOM & Formula.
		@return BOM & Formula
	  */
	public int getPP_Product_BOM_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_PP_Product_BOM_ID);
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