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

/** Generated Model for LTH_Approve_Users
 *  @author Adempiere (generated) 
 *  @version Release 3.9.3 - $Id$ */
public class X_LTH_Approve_Users extends PO implements I_LTH_Approve_Users, I_Persistent 
{

	/**
	 *
	 */
	private static final long serialVersionUID = 25690716L;

    /** Standard Constructor */
    public X_LTH_Approve_Users (Properties ctx, int LTH_Approve_Users_ID, String trxName)
    {
      super (ctx, LTH_Approve_Users_ID, trxName);
      /** if (LTH_Approve_Users_ID == 0)
        {
			setAD_User_ID (0);
			setLTH_Approve_Users_ID (0);
        } */
    }

    /** Load Constructor */
    public X_LTH_Approve_Users (Properties ctx, ResultSet rs, String trxName)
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
      StringBuffer sb = new StringBuffer ("X_LTH_Approve_Users[")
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

	public org.adempiere.core.domains.models.I_C_DocType getC_DocTypeTarget() throws RuntimeException
    {
		return (org.adempiere.core.domains.models.I_C_DocType)MTable.get(getCtx(), org.adempiere.core.domains.models.I_C_DocType.Table_Name)
			.getPO(getC_DocTypeTarget_ID(), get_TrxName());	}

	/** Set Target Document Type.
		@param C_DocTypeTarget_ID 
		Target document type for conversing documents
	  */
	public void setC_DocTypeTarget_ID (int C_DocTypeTarget_ID)
	{
		if (C_DocTypeTarget_ID < 1) 
			set_Value (COLUMNNAME_C_DocTypeTarget_ID, null);
		else 
			set_Value (COLUMNNAME_C_DocTypeTarget_ID, Integer.valueOf(C_DocTypeTarget_ID));
	}

	/** Get Target Document Type.
		@return Target document type for conversing documents
	  */
	public int getC_DocTypeTarget_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_C_DocTypeTarget_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Document Type.
		@param DocumentType 
		Document Type
	  */
	public void setDocumentType (String DocumentType)
	{
		set_Value (COLUMNNAME_DocumentType, DocumentType);
	}

	/** Get Document Type.
		@return Document Type
	  */
	public String getDocumentType () 
	{
		return (String)get_Value(COLUMNNAME_DocumentType);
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

	public I_LTH_Approve getLTH_Approve() throws RuntimeException
    {
		return (I_LTH_Approve)MTable.get(getCtx(), I_LTH_Approve.Table_Name)
			.getPO(getLTH_Approve_ID(), get_TrxName());	}

	/** Set Approve ID.
		@param LTH_Approve_ID Approve ID	  */
	public void setLTH_Approve_ID (int LTH_Approve_ID)
	{
		if (LTH_Approve_ID < 1) 
			set_ValueNoCheck (COLUMNNAME_LTH_Approve_ID, null);
		else 
			set_ValueNoCheck (COLUMNNAME_LTH_Approve_ID, Integer.valueOf(LTH_Approve_ID));
	}

	/** Get Approve ID.
		@return Approve ID	  */
	public int getLTH_Approve_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_LTH_Approve_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Approve Users.
		@param LTH_Approve_Users_ID Approve Users	  */
	public void setLTH_Approve_Users_ID (int LTH_Approve_Users_ID)
	{
		if (LTH_Approve_Users_ID < 1) 
			set_ValueNoCheck (COLUMNNAME_LTH_Approve_Users_ID, null);
		else 
			set_ValueNoCheck (COLUMNNAME_LTH_Approve_Users_ID, Integer.valueOf(LTH_Approve_Users_ID));
	}

	/** Get Approve Users.
		@return Approve Users	  */
	public int getLTH_Approve_Users_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_LTH_Approve_Users_ID);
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

	public org.adempiere.core.domains.models.I_AD_User getSignature_User() throws RuntimeException
    {
		return (org.adempiere.core.domains.models.I_AD_User)MTable.get(getCtx(), org.adempiere.core.domains.models.I_AD_User.Table_Name)
			.getPO(getSignature_User_ID(), get_TrxName());	}

	/** Set Signature User.
		@param Signature_User_ID Signature User	  */
	public void setSignature_User_ID (int Signature_User_ID)
	{
		if (Signature_User_ID < 1) 
			set_Value (COLUMNNAME_Signature_User_ID, null);
		else 
			set_Value (COLUMNNAME_Signature_User_ID, Integer.valueOf(Signature_User_ID));
	}

	/** Get Signature User.
		@return Signature User	  */
	public int getSignature_User_ID () 
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_Signature_User_ID);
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