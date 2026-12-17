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

/** Generated Interface for LTH_Product_Specs_List
 *  @author Adempiere (generated) 
 *  @version Release 3.9.3
 */
public interface I_LTH_Product_Specs_List 
{

    /** TableName=LTH_Product_Specs_List */
    public static final String Table_Name = "LTH_Product_Specs_List";

    /** AD_Table_ID=1000126 */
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

    /** Column name Description */
    public static final String COLUMNNAME_Description = "Description";

	/** Set Description.
	  * Optional short description of the record
	  */
	public void setDescription (String Description);

	/** Get Description.
	  * Optional short description of the record
	  */
	public String getDescription();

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

    /** Column name IsSameLine */
    public static final String COLUMNNAME_IsSameLine = "IsSameLine";

	/** Set Same Line.
	  * Displayed on same line as previous field
	  */
	public void setIsSameLine (boolean IsSameLine);

	/** Get Same Line.
	  * Displayed on same line as previous field
	  */
	public boolean isSameLine();

    /** Column name LTH_Product_Specification_ID */
    public static final String COLUMNNAME_LTH_Product_Specification_ID = "LTH_Product_Specification_ID";

	/** Set Product Specification	  */
	public void setLTH_Product_Specification_ID (int LTH_Product_Specification_ID);

	/** Get Product Specification	  */
	public int getLTH_Product_Specification_ID();

	public I_LTH_Product_Specification getLTH_Product_Specification() throws RuntimeException;

    /** Column name LTH_Product_Specs_List_ID */
    public static final String COLUMNNAME_LTH_Product_Specs_List_ID = "LTH_Product_Specs_List_ID";

	/** Set Product Specs List.
	  * Product Specs List
	  */
	public void setLTH_Product_Specs_List_ID (int LTH_Product_Specs_List_ID);

	/** Get Product Specs List.
	  * Product Specs List
	  */
	public int getLTH_Product_Specs_List_ID();

    /** Column name LTH_Specs_ID */
    public static final String COLUMNNAME_LTH_Specs_ID = "LTH_Specs_ID";

	/** Set Specs.
	  * Items of Specificaton
	  */
	public void setLTH_Specs_ID (int LTH_Specs_ID);

	/** Get Specs.
	  * Items of Specificaton
	  */
	public int getLTH_Specs_ID();

	public I_LTH_Specs getLTH_Specs() throws RuntimeException;

    /** Column name LTH_Specs_List_ID */
    public static final String COLUMNNAME_LTH_Specs_List_ID = "LTH_Specs_List_ID";

	/** Set List of Specs.
	  * List of Specificaton Items
	  */
	public void setLTH_Specs_List_ID (int LTH_Specs_List_ID);

	/** Get List of Specs.
	  * List of Specificaton Items
	  */
	public int getLTH_Specs_List_ID();

	public I_LTH_Specs_List getLTH_Specs_List() throws RuntimeException;

    /** Column name Name */
    public static final String COLUMNNAME_Name = "Name";

	/** Set Name.
	  * Alphanumeric identifier of the entity
	  */
	public void setName (String Name);

	/** Get Name.
	  * Alphanumeric identifier of the entity
	  */
	public String getName();

    /** Column name Name2 */
    public static final String COLUMNNAME_Name2 = "Name2";

	/** Set Name 2.
	  * Additional Name
	  */
	public void setName2 (String Name2);

	/** Get Name 2.
	  * Additional Name
	  */
	public String getName2();

    /** Column name SeqNo */
    public static final String COLUMNNAME_SeqNo = "SeqNo";

	/** Set Sequence.
	  * Method of ordering records;
 lowest number comes first
	  */
	public void setSeqNo (int SeqNo);

	/** Get Sequence.
	  * Method of ordering records;
 lowest number comes first
	  */
	public int getSeqNo();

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
