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
package at.austriapro.ebinterface.xrechnung;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.Nonempty;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.phive.xrechnung.XRechnungValidation;

/**
 * XRechnung version specifics.
 *
 * @author Philip Helger
 */
public enum EXRechnungVersion
{
  // Valid from 1.7.2020 - 31.12.2020
  @Deprecated (forRemoval = false)
  V12 ("urn:cen.eu:en16931:2017#compliant#urn:xoev-de:kosit:standard:xrechnung_1.2",
       XRechnungValidation.VID_XRECHNUNG_CII_122,
       XRechnungValidation.VID_XRECHNUNG_UBL_INVOICE_122,
       XRechnungValidation.VID_XRECHNUNG_UBL_CREDITNOTE_122),
  // Valid from 01.01.2021
  @Deprecated (forRemoval = false)
  V20 ("urn:cen.eu:en16931:2017#compliant#urn:xoev-de:kosit:standard:xrechnung_2.0",
       XRechnungValidation.VID_XRECHNUNG_CII_201,
       XRechnungValidation.VID_XRECHNUNG_UBL_INVOICE_201,
       XRechnungValidation.VID_XRECHNUNG_UBL_CREDITNOTE_201),
  // Valid from 01.02.2022
  @Deprecated (forRemoval = false)
  V21 ("urn:cen.eu:en16931:2017#compliant#urn:xoev-de:kosit:standard:xrechnung_2.1",
       XRechnungValidation.VID_XRECHNUNG_CII_211,
       XRechnungValidation.VID_XRECHNUNG_UBL_INVOICE_211,
       XRechnungValidation.VID_XRECHNUNG_UBL_CREDITNOTE_211),
  // Valid from 01.08.2022
  @Deprecated (forRemoval = false)
  V22 ("urn:cen.eu:en16931:2017#compliant#urn:xoev-de:kosit:standard:xrechnung_2.2",
       XRechnungValidation.VID_XRECHNUNG_CII_220,
       XRechnungValidation.VID_XRECHNUNG_UBL_INVOICE_220,
       XRechnungValidation.VID_XRECHNUNG_UBL_CREDITNOTE_220),
  // Valid from 01.08.2023
  @Deprecated (forRemoval = false)
  V23 ("urn:cen.eu:en16931:2017#compliant#urn:xoev-de:kosit:standard:xrechnung_2.3",
       XRechnungValidation.VID_XRECHNUNG_CII_231,
       XRechnungValidation.VID_XRECHNUNG_UBL_INVOICE_231,
       XRechnungValidation.VID_XRECHNUNG_UBL_CREDITNOTE_231),
  // Valid from 01.02.2024; XRechnung 3.0 changed the namespace of the specification identifier
  V30 ("urn:cen.eu:en16931:2017#compliant#urn:xeinkauf.de:kosit:xrechnung_3.0",
       XRechnungValidation.VID_XRECHNUNG_CII_302,
       XRechnungValidation.VID_XRECHNUNG_UBL_INVOICE_302,
       XRechnungValidation.VID_XRECHNUNG_UBL_CREDITNOTE_302);

  private final String m_sCustomizationID;
  private final DVRCoordinate m_aCII;
  private final DVRCoordinate m_aUBLInvoice;
  private final DVRCoordinate m_aUBLCreditNote;

  EXRechnungVersion (@NonNull @Nonempty final String sCustomizationID,
                     @NonNull final DVRCoordinate aCII,
                     @NonNull final DVRCoordinate aUBLInvoice,
                     @NonNull final DVRCoordinate aUBLCreditNote)
  {
    m_sCustomizationID = sCustomizationID;
    m_aCII = aCII;
    m_aUBLInvoice = aUBLInvoice;
    m_aUBLCreditNote = aUBLCreditNote;
  }

  @NonNull
  @Nonempty
  public String getCustomizationID ()
  {
    return m_sCustomizationID;
  }

  @NonNull
  @Nonempty
  public String getProfileID ()
  {
    return "urn:fdc:peppol.eu:2017:poacc:billing:01:1.0";
  }

  @NonNull
  public DVRCoordinate getVESID_CII ()
  {
    return m_aCII;
  }

  @NonNull
  public DVRCoordinate getVESID_UBLInvoice ()
  {
    return m_aUBLInvoice;
  }

  @NonNull
  public DVRCoordinate getVESID_UBLCreditNote ()
  {
    return m_aUBLCreditNote;
  }
}
