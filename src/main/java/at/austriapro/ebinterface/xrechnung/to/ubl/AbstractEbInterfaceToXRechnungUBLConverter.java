/*
 * Copyright (c) 2019-2026 AUSTRIAPRO - www.austriapro.at
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package at.austriapro.ebinterface.xrechnung.to.ubl;

import java.math.BigDecimal;
import java.util.Locale;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.helger.base.numeric.BigHelper;
import com.helger.base.string.StringHelper;
import com.helger.base.string.StringImplode;
import com.helger.base.trait.IGenericImplTrait;
import com.helger.collection.commons.CommonsArrayList;
import com.helger.datetime.format.PDTToString;
import com.helger.datetime.xml.XMLOffsetDate;

import at.austriapro.ebinterface.ubl.AbstractEbInterfaceUBLConverter;
import at.austriapro.ebinterface.xrechnung.EXRechnungVersion;
import at.austriapro.ebinterface.xrechnung.to.AbstractEbInterfaceToXRechnungConverter;
import oasis.names.specification.ubl.schema.xsd.commonaggregatecomponents_21.CustomerPartyType;
import oasis.names.specification.ubl.schema.xsd.commonaggregatecomponents_21.DocumentReferenceType;
import oasis.names.specification.ubl.schema.xsd.commonaggregatecomponents_21.InvoiceLineType;
import oasis.names.specification.ubl.schema.xsd.commonaggregatecomponents_21.ItemType;
import oasis.names.specification.ubl.schema.xsd.commonaggregatecomponents_21.OrderLineReferenceType;
import oasis.names.specification.ubl.schema.xsd.commonaggregatecomponents_21.PartyLegalEntityType;
import oasis.names.specification.ubl.schema.xsd.commonaggregatecomponents_21.PartyNameType;
import oasis.names.specification.ubl.schema.xsd.commonaggregatecomponents_21.PartyTaxSchemeType;
import oasis.names.specification.ubl.schema.xsd.commonaggregatecomponents_21.PartyType;
import oasis.names.specification.ubl.schema.xsd.commonaggregatecomponents_21.PaymentMeansType;
import oasis.names.specification.ubl.schema.xsd.commonaggregatecomponents_21.PaymentTermsType;
import oasis.names.specification.ubl.schema.xsd.commonaggregatecomponents_21.PriceType;
import oasis.names.specification.ubl.schema.xsd.commonaggregatecomponents_21.SupplierPartyType;
import oasis.names.specification.ubl.schema.xsd.commonbasiccomponents_21.AllowanceChargeReasonType;
import oasis.names.specification.ubl.schema.xsd.commonbasiccomponents_21.DescriptionType;
import oasis.names.specification.ubl.schema.xsd.commonbasiccomponents_21.DocumentCurrencyCodeType;
import oasis.names.specification.ubl.schema.xsd.commonbasiccomponents_21.DocumentTypeCodeType;
import oasis.names.specification.ubl.schema.xsd.commonbasiccomponents_21.InvoiceTypeCodeType;
import oasis.names.specification.ubl.schema.xsd.commonbasiccomponents_21.NameType;
import oasis.names.specification.ubl.schema.xsd.commonbasiccomponents_21.NoteType;
import oasis.names.specification.ubl.schema.xsd.commonbasiccomponents_21.PackSizeNumericType;
import oasis.names.specification.ubl.schema.xsd.commonbasiccomponents_21.PaymentChannelCodeType;
import oasis.names.specification.ubl.schema.xsd.commonbasiccomponents_21.UBLVersionIDType;
import oasis.names.specification.ubl.schema.xsd.invoice_21.InvoiceType;

/**
 * Base class for converting an ebInterface invoice to an XRechnung UBL.
 *
 * @author Philip Helger
 * @param <IMPLTYPE>
 *        The implementation type.
 */
public abstract class AbstractEbInterfaceToXRechnungUBLConverter <IMPLTYPE extends AbstractEbInterfaceToXRechnungUBLConverter <IMPLTYPE>>
                                                                 extends
                                                                 AbstractEbInterfaceToXRechnungConverter implements
                                                                 IGenericImplTrait <IMPLTYPE>
{
  private String m_sSupplierEndpointIDScheme;
  private String m_sSupplierEndpointID;
  private String m_sCustomerEndpointIDScheme;
  private String m_sCustomerEndpointID;

  /**
   * Constructor.
   *
   * @param aDisplayLocale
   *        The display locale, e.g. used for the error message. May not be <code>null</code>.
   * @param aContentLocale
   *        The content locale of the invoice. May not be <code>null</code>.
   * @param eXRechnungVersion
   *        The target XRechnung version. May not be <code>null</code>.
   */
  protected AbstractEbInterfaceToXRechnungUBLConverter (@NonNull final Locale aDisplayLocale,
                                                        @NonNull final Locale aContentLocale,
                                                        @NonNull final EXRechnungVersion eXRechnungVersion)
  {
    super (aDisplayLocale, aContentLocale, eXRechnungVersion);
  }

  /**
   * @return The supplier EndpointID schemeID. May be <code>null</code>.
   * @since 2.1.1
   */
  @Nullable
  public final String getSupplierEndpointIDScheme ()
  {
    return m_sSupplierEndpointIDScheme;
  }

  /**
   * Set the supplier EndpointID schemeID. This is required for XRechnung 3.0 onwards.
   *
   * @param s
   *        Endpoint ID scheme ID
   * @return this for chaining
   * @since 2.1.1
   */
  @NonNull
  public final IMPLTYPE setSupplierEndpointIDScheme (@Nullable final String s)
  {
    m_sSupplierEndpointIDScheme = s;
    return thisAsT ();
  }

  /**
   * @return The supplier EndpointID. May be <code>null</code>.
   * @since 2.1.1
   */
  @Nullable
  public final String getSupplierEndpointID ()
  {
    return m_sSupplierEndpointID;
  }

  /**
   * Set the supplier EndpointID. This is required for XRechnung 3.0 onwards.
   *
   * @param s
   *        Endpoint ID
   * @return this for chaining
   * @since 2.1.1
   */
  @NonNull
  public final IMPLTYPE setSupplierEndpointID (@Nullable final String s)
  {
    m_sSupplierEndpointID = s;
    return thisAsT ();
  }

  /**
   * @return The customer EndpointID schemeID. May be <code>null</code>.
   * @since 2.1.1
   */
  @Nullable
  public final String getCustomerEndpointIDScheme ()
  {
    return m_sCustomerEndpointIDScheme;
  }

  /**
   * Set the customer EndpointID schemeID. This is required for XRechnung 3.0 onwards.
   *
   * @param s
   *        Endpoint ID scheme ID
   * @return this for chaining
   * @since 2.1.1
   */
  @NonNull
  public final IMPLTYPE setCustomerEndpointIDScheme (@Nullable final String s)
  {
    m_sCustomerEndpointIDScheme = s;
    return thisAsT ();
  }

  /**
   * @return The customer EndpointID. May be <code>null</code>.
   * @since 2.1.1
   */
  @Nullable
  public final String getCustomerEndpointID ()
  {
    return m_sCustomerEndpointID;
  }

  /**
   * Set the customer EndpointID. This is required for XRechnung 3.0 onwards.
   *
   * @param s
   *        Endpoint ID
   * @return this for chaining
   * @since 2.1.1
   */
  @NonNull
  public final IMPLTYPE setCustomerEndpointID (@Nullable final String s)
  {
    m_sCustomerEndpointID = s;
    return thisAsT ();
  }

  private static void _removePartyDetailsNotRecommended (@Nullable final PartyType aParty)
  {
    if (aParty == null)
      return;

    // UBL-CR-166, UBL-CR-229: PostalAddress/Country/Name
    if (aParty.getPostalAddress () != null && aParty.getPostalAddress ().getCountry () != null)
      aParty.getPostalAddress ().getCountry ().setName ((NameType) null);

    // UBL-CR-652: PartyTaxScheme/CompanyID/@schemeID
    for (final PartyTaxSchemeType aPTS : aParty.getPartyTaxScheme ())
      if (aPTS.getCompanyID () != null)
        aPTS.getCompanyID ().setSchemeID (null);
  }

  /**
   * Remove the elements and attributes created by the ebInterface to UBL conversion, that the UBL
   * syntax binding of EN 16931 advises against (UBL-CR-* and UBL-DT-* warnings of the respective
   * XRechnung version).
   *
   * @param aInvoice
   *        The invoice to modify. May not be <code>null</code>.
   */
  @SuppressWarnings ("deprecation")
  private void _removeElementsNotRecommended (@NonNull final InvoiceType aInvoice)
  {
    // UBL-CR-002: UBLVersionID (only reported by XRechnung 1.2)
    if (m_eXRechnungVersion == EXRechnungVersion.V12)
      aInvoice.setUBLVersionID ((UBLVersionIDType) null);

    // UBL-CR-656, UBL-DT-18, UBL-DT-28: InvoiceTypeCode/@listID, @name and @listAgencyID
    final InvoiceTypeCodeType aInvoiceTypeCode = aInvoice.getInvoiceTypeCode ();
    if (aInvoiceTypeCode != null)
    {
      aInvoiceTypeCode.setListID (null);
      aInvoiceTypeCode.setName (null);
      aInvoiceTypeCode.setListAgencyID (null);
    }

    // UBL-CR-657, UBL-DT-18, UBL-DT-28: DocumentCurrencyCode/@listID, @name and @listAgencyID
    final DocumentCurrencyCodeType aDocumentCurrencyCode = aInvoice.getDocumentCurrencyCode ();
    if (aDocumentCurrencyCode != null)
    {
      aDocumentCurrencyCode.setListID (null);
      aDocumentCurrencyCode.setName (null);
      aDocumentCurrencyCode.setListAgencyID (null);
    }

    if (aInvoice.getAccountingSupplierParty () != null)
      _removePartyDetailsNotRecommended (aInvoice.getAccountingSupplierParty ().getParty ());
    if (aInvoice.getAccountingCustomerParty () != null)
      _removePartyDetailsNotRecommended (aInvoice.getAccountingCustomerParty ().getParty ());
    _removePartyDetailsNotRecommended (aInvoice.getTaxRepresentativeParty ());

    for (final PaymentMeansType aPaymentMeans : aInvoice.getPaymentMeans ())
    {
      // UBL-CR-413: PaymentMeans/PaymentChannelCode
      aPaymentMeans.setPaymentChannelCode ((PaymentChannelCodeType) null);

      // UBL-CR-654: PayeeFinancialAccount/ID/@schemeID
      if (aPaymentMeans.getPayeeFinancialAccount () != null &&
          aPaymentMeans.getPayeeFinancialAccount ().getID () != null)
        aPaymentMeans.getPayeeFinancialAccount ().getID ().setSchemeID (null);
    }

    for (final InvoiceLineType aInvoiceLine : aInvoice.getInvoiceLine ())
    {
      // UBL-CR-564: InvoiceLine/Item/PackSizeNumeric
      if (aInvoiceLine.getItem () != null)
        aInvoiceLine.getItem ().setPackSizeNumeric ((PackSizeNumericType) null);

      // UBL-CR-550: InvoiceLine/Delivery (reported by all XRechnung versions). EN 16931 has no
      // delivery on line level - a delivery period of the line is available as line period (BG-26).
      aInvoiceLine.getDelivery ().clear ();

      // UBL-CR-528: InvoiceLine/OrderLineReference/OrderReference (reported since XRechnung 2.0).
      // The order reference is present on document level.
      if (m_eXRechnungVersion.ordinal () >= EXRechnungVersion.V20.ordinal ())
        for (final OrderLineReferenceType aOrderLineReference : aInvoiceLine.getOrderLineReference ())
          aOrderLineReference.setOrderReference (null);
    }
  }

  @SuppressWarnings ("deprecation")
  public void modifyDefaultUBLInvoice (@NonNull final InvoiceType aInvoice)
  {
    if (aInvoice.getCustomizationID () == null)
      aInvoice.setCustomizationID (m_eXRechnungVersion.getCustomizationID ());

    if (aInvoice.getProfileID () == null)
      aInvoice.setProfileID (m_eXRechnungVersion.getProfileID ());

    // The buyer reference (BT-10) is mandatory in XRechnung (BR-DE-15). ebInterface has no own
    // element for it and the conversion from UBL stores it as order reference, if no other order
    // reference is present.
    if (StringHelper.isEmpty (aInvoice.getBuyerReferenceValue ()) &&
        aInvoice.getOrderReference () != null &&
        StringHelper.isNotEmpty (aInvoice.getOrderReference ().getIDValue ()))
      aInvoice.setBuyerReference (aInvoice.getOrderReference ().getIDValue ());

    // Is allowed for XRechnung 2.0 and onwards
    if (m_eXRechnungVersion.ordinal () < EXRechnungVersion.V20.ordinal ())
      if (AbstractEbInterfaceUBLConverter.INVOICE_TYPE_CODE_FINAL_PAYMENT.equals (aInvoice.getInvoiceTypeCodeValue ()))
      {
        // 218 is not allowed in the EN -> change to 380
        aInvoice.setInvoiceTypeCode (AbstractEbInterfaceUBLConverter.INVOICE_TYPE_CODE_INVOICE);
      }

    if (aInvoice.getBuyerReference () == null)
      if (aInvoice.getOrderReference () != null)
        aInvoice.setBuyerReference (aInvoice.getOrderReference ().getIDValue ());

    // This became an error in EN-16931
    // 130 is allowed for Invoice
    // 130, 50 is allowed for CreditNote
    for (final DocumentReferenceType aDocRef : aInvoice.getAdditionalDocumentReference ())
      if (!"130".equals (aDocRef.getDocumentTypeCodeValue ()))
        aDocRef.setDocumentTypeCode ((DocumentTypeCodeType) null);

    final SupplierPartyType aSupplier = aInvoice.getAccountingSupplierParty ();
    if (aSupplier != null)
    {
      // Party/PartyLegalEntity
      final PartyType aParty = aSupplier.getParty ();
      if (aParty != null)
      {
        if (aParty.hasNoPartyLegalEntityEntries ())
        {
          if (aParty.hasPartyNameEntries ())
          {
            final PartyNameType aPN = aParty.getPartyNameAtIndex (0);
            final PartyLegalEntityType aPLE = new PartyLegalEntityType ();
            aPLE.setRegistrationName (aPN.getNameValue ());
            aParty.addPartyLegalEntity (aPLE);
          }
        }

        // Only use the configured endpoint if the source document contains none, and never create
        // an empty EndpointID element
        if (StringHelper.isEmpty (aParty.getEndpointIDValue ()) && StringHelper.isNotEmpty (m_sSupplierEndpointID))
          aParty.setEndpointID (m_sSupplierEndpointID).setSchemeID (m_sSupplierEndpointIDScheme);

        // Convert all FurtherIdentification to a Note instead
        final StringBuilder aSB = new StringBuilder ();
        for (final var aPI : new CommonsArrayList <> (aParty.getPartyIdentification ()))
          if (aPI.getID () != null &&
              AbstractEbInterfaceUBLConverter.FURTHER_IDENTIFICATION_SCHEME_NAME_EBI2UBL.equals (aPI.getID ()
                                                                                                    .getSchemeName ()))
          {
            if (aSB.length () > 0)
              aSB.append ('\n');
            else
              aSB.append (EText.SUPPLIER_FI.getDisplayText (m_aContentLocale));
            aSB.append (aPI.getID ().getSchemeID ()).append (" = ").append (aPI.getID ().getValue ());
            // Remove from source list
            aParty.getPartyIdentification ().remove (aPI);
          }
        if (aSB.length () > 0)
          aInvoice.addNote (new NoteType (aSB.toString ()));
      }
    }

    final CustomerPartyType aCustomer = aInvoice.getAccountingCustomerParty ();
    if (aCustomer != null)
    {
      // Party/PartyLegalEntity
      final PartyType aParty = aCustomer.getParty ();
      if (aParty != null)
      {
        if (aParty.hasNoPartyLegalEntityEntries ())
        {
          if (aParty.hasPartyNameEntries ())
          {
            final PartyNameType aPN = aParty.getPartyNameAtIndex (0);
            final PartyLegalEntityType aPLE = new PartyLegalEntityType ();
            aPLE.setRegistrationName (aPN.getNameValue ());
            aParty.addPartyLegalEntity (aPLE);
          }
        }

        // Only use the configured endpoint if the source document contains none, and never create
        // an empty EndpointID element
        if (StringHelper.isEmpty (aParty.getEndpointIDValue ()) && StringHelper.isNotEmpty (m_sCustomerEndpointID))
          aParty.setEndpointID (m_sCustomerEndpointID).setSchemeID (m_sCustomerEndpointIDScheme);

        // Convert all FurtherIdentification to a Note instead
        final StringBuilder aSB = new StringBuilder ();
        for (final var aPI : new CommonsArrayList <> (aParty.getPartyIdentification ()))
          if (aPI.getID () != null &&
              AbstractEbInterfaceUBLConverter.FURTHER_IDENTIFICATION_SCHEME_NAME_EBI2UBL.equals (aPI.getID ()
                                                                                                    .getSchemeName ()))
          {
            if (aSB.length () > 0)
              aSB.append ('\n');
            else
              aSB.append (EText.CUSTOMER_FI.getDisplayText (m_aContentLocale));
            aSB.append (aPI.getID ().getSchemeID ()).append (" = ").append (aPI.getID ().getValue ());
            // Remove from source list
            aParty.getPartyIdentification ().remove (aPI);
          }
        if (aSB.length () > 0)
          aInvoice.addNote (new NoteType (aSB.toString ()));
      }
    }

    for (final InvoiceLineType aInvoiceLine : aInvoice.getInvoiceLine ())
    {
      final ItemType aItem = aInvoiceLine.getItem ();
      if (aItem != null)
      {
        // Item/Name from Item/Description[0]
        if (aItem.getName () == null)
        {
          if (aItem.hasDescriptionEntries ())
            aItem.setName (aItem.getDescriptionAtIndex (0).getValue ());
        }

        // EN 16931 allows at most one Item/Description (UBL-SR-50), whereas ebInterface allows
        // multiple descriptions - merge them into a single one
        if (aItem.getDescriptionCount () > 1)
        {
          final String sMergedDescription = StringImplode.getImplodedMapped ("\n",
                                                                             aItem.getDescription (),
                                                                             DescriptionType::getValue);
          aItem.setDescription (new CommonsArrayList <> (new DescriptionType (sMergedDescription)));
        }
      }

      // If price is negative, switch sign on price and quantity
      final PriceType aPrice = aInvoiceLine.getPrice ();
      if (aPrice != null)
      {
        final BigDecimal aPriceAmount = aPrice.getPriceAmountValue ();
        if (aPriceAmount != null && BigHelper.isLT0 (aPriceAmount))
        {
          aPrice.setPriceAmount (aPriceAmount.negate ());
          aInvoiceLine.setInvoicedQuantity (aInvoiceLine.getInvoicedQuantityValue ().negate ());
        }
      }

      for (final var aAllowanceCharge : aInvoiceLine.getAllowanceCharge ())
      {
        // One of those two is mandatory
        if (aAllowanceCharge.hasNoAllowanceChargeReasonEntries () &&
            aAllowanceCharge.getAllowanceChargeReasonCode () == null)
        {
          final AllowanceChargeReasonType aACR = new AllowanceChargeReasonType ();
          aACR.setValue (aAllowanceCharge.getChargeIndicator ().isValue () ? EText.CHARGE.getDisplayText (
                                                                                                          m_aContentLocale)
                                                                           : EText.ALLOWANCE.getDisplayText (m_aContentLocale));
          aAllowanceCharge.addAllowanceChargeReason (aACR);
        }
      }
    }

    // Work around for error "BR-CO-25" (error in CEN validation artefacts
    // 1.3.0; see issue #84) that was introduced when updating to XRechnung
    // rules 1.2.2
    if (BigHelper.isGT0 (aInvoice.getLegalMonetaryTotal ().getPayableAmountValue ()))
    {
      if (!aInvoice.getPaymentTerms ().isEmpty ())
      {
        final PaymentTermsType aPT = aInvoice.getPaymentTermsAtIndex (0);
        if (aPT.getNote ().isEmpty ())
        {
          // Ensure that a note is present, to work around the wrong Schematron
          final XMLOffsetDate aDueDate = aPT.getPaymentDueDateValue ();
          if (aDueDate != null)
            aPT.addNote (new NoteType (EText.DUE_DATE.getDisplayTextWithArgs (m_aContentLocale,
                                                                              PDTToString.getAsString (aDueDate,
                                                                                                       m_aContentLocale))));
        }
      }
    }

    _removeElementsNotRecommended (aInvoice);
  }
}
