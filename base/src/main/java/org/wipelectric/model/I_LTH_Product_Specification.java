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
package org.wipelectric.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.*;
import org.adempiere.core.domains.models.*;
import org.compiere.util.KeyNamePair;

/** Generated Interface for LTH_Product_Specification
 *  @author Adempiere (generated) 
 *  @version Release 3.9.3
 */
public interface I_LTH_Product_Specification 
{

    /** TableName=LTH_Product_Specification */
    public static final String Table_Name = "LTH_Product_Specification";

    /** AD_Table_ID=1000113 */
    public static final int Table_ID = MTable.getTable_ID(Table_Name);

    KeyNamePair Model = new KeyNamePair(Table_ID, Table_Name);

    /** AccessLevel = 3 - Client - Org 
     */
    BigDecimal accessLevel = BigDecimal.valueOf(3);

    /** Load Meta Data */

    /** Column name AD_Client_ID */
    public static final String COLUMNNAME_AD_Client_ID = "AD_Client_ID";

	/** Get Client.
	  * Client/Tenant for this installation.
	  */
	public int getAD_Client_ID();

    /** Column name AD_Org_ID */
    public static final String COLUMNNAME_AD_Org_ID = "AD_Org_ID";

	/** Set Organization.
	  * Organizational entity within client
	  */
	public void setAD_Org_ID (int AD_Org_ID);

	/** Get Organization.
	  * Organizational entity within client
	  */
	public int getAD_Org_ID();

    /** Column name CopyFrom */
    public static final String COLUMNNAME_CopyFrom = "CopyFrom";

	/** Set Copy From.
	  * Copy From Record
	  */
	public void setCopyFrom (String CopyFrom);

	/** Get Copy From.
	  * Copy From Record
	  */
	public String getCopyFrom();

    /** Column name Created */
    public static final String COLUMNNAME_Created = "Created";

	/** Get Created.
	  * Date this record was created
	  */
	public Timestamp getCreated();

    /** Column name CreatedBy */
    public static final String COLUMNNAME_CreatedBy = "CreatedBy";

	/** Get Created By.
	  * User who created this records
	  */
	public int getCreatedBy();

    /** Column name DocApprove */
    public static final String COLUMNNAME_DocApprove = "DocApprove";

	/** Set DocApprove	  */
	public void setDocApprove (String DocApprove);

	/** Get DocApprove	  */
	public String getDocApprove();

    /** Column name DocumentNote */
    public static final String COLUMNNAME_DocumentNote = "DocumentNote";

	/** Set Document Note.
	  * Additional information for a Document
	  */
	public void setDocumentNote (String DocumentNote);

	/** Get Document Note.
	  * Additional information for a Document
	  */
	public String getDocumentNote();

    /** Column name DoSomething */
    public static final String COLUMNNAME_DoSomething = "DoSomething";

	/** Set DoSomething	  */
	public void setDoSomething (String DoSomething);

	/** Get DoSomething	  */
	public String getDoSomething();

    /** Column name Help */
    public static final String COLUMNNAME_Help = "Help";

	/** Set Comment/Help.
	  * Comment or Hint
	  */
	public void setHelp (String Help);

	/** Get Comment/Help.
	  * Comment or Hint
	  */
	public String getHelp();

    /** Column name IsActive */
    public static final String COLUMNNAME_IsActive = "IsActive";

	/** Set Active.
	  * The record is active in the system
	  */
	public void setIsActive (boolean IsActive);

	/** Get Active.
	  * The record is active in the system
	  */
	public boolean isActive();

    /** Column name IsApproved_FM */
    public static final String COLUMNNAME_IsApproved_FM = "IsApproved_FM";

	/** Set Approved_FM	  */
	public void setIsApproved_FM (boolean IsApproved_FM);

	/** Get Approved_FM	  */
	public boolean isApproved_FM();

    /** Column name IsApproved_MK */
    public static final String COLUMNNAME_IsApproved_MK = "IsApproved_MK";

	/** Set Approved_MK	  */
	public void setIsApproved_MK (boolean IsApproved_MK);

	/** Get Approved_MK	  */
	public boolean isApproved_MK();

    /** Column name IsApproved_PC */
    public static final String COLUMNNAME_IsApproved_PC = "IsApproved_PC";

	/** Set Approved_PC	  */
	public void setIsApproved_PC (boolean IsApproved_PC);

	/** Get Approved_PC	  */
	public boolean isApproved_PC();

    /** Column name IsApproved_TN */
    public static final String COLUMNNAME_IsApproved_TN = "IsApproved_TN";

	/** Set Approved_TN	  */
	public void setIsApproved_TN (boolean IsApproved_TN);

	/** Get Approved_TN	  */
	public boolean isApproved_TN();

    /** Column name LTH_Product_Specification_ID */
    public static final String COLUMNNAME_LTH_Product_Specification_ID = "LTH_Product_Specification_ID";

	/** Set Product Specification	  */
	public void setLTH_Product_Specification_ID (int LTH_Product_Specification_ID);

	/** Get Product Specification	  */
	public int getLTH_Product_Specification_ID();

    /** Column name LTH_Specs_Group_ID */
    public static final String COLUMNNAME_LTH_Specs_Group_ID = "LTH_Specs_Group_ID";

	/** Set Product Specs Group.
	  * Group of Specificaton 
	  */
	public void setLTH_Specs_Group_ID (int LTH_Specs_Group_ID);

	/** Get Product Specs Group.
	  * Group of Specificaton 
	  */
	public int getLTH_Specs_Group_ID();

	public I_LTH_Specs_Group getLTH_Specs_Group() throws RuntimeException;

    /** Column name M_Product_ID */
    public static final String COLUMNNAME_M_Product_ID = "M_Product_ID";

	/** Set Product.
	  * Product, Service, Item
	  */
	public void setM_Product_ID (int M_Product_ID);

	/** Get Product.
	  * Product, Service, Item
	  */
	public int getM_Product_ID();

	public org.adempiere.core.domains.models.I_M_Product getM_Product() throws RuntimeException;

    /** Column name Updated */
    public static final String COLUMNNAME_Updated = "Updated";

	/** Get Updated.
	  * Date this record was updated
	  */
	public Timestamp getUpdated();

    /** Column name UpdatedBy */
    public static final String COLUMNNAME_UpdatedBy = "UpdatedBy";

	/** Get Updated By.
	  * User who updated this records
	  */
	public int getUpdatedBy();

    /** Column name UUID */
    public static final String COLUMNNAME_UUID = "UUID";

	/** Set Immutable Universally Unique Identifier.
	  * Immutable Universally Unique Identifier
	  */
	public void setUUID (String UUID);

	/** Get Immutable Universally Unique Identifier.
	  * Immutable Universally Unique Identifier
	  */
	public String getUUID();
}
