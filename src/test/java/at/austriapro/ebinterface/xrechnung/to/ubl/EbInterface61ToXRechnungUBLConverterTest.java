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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.util.Locale;

import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.helger.collection.commons.CommonsHashSet;
import com.helger.collection.commons.ICommonsSet;
import com.helger.diagnostics.error.IError;
import com.helger.diagnostics.error.list.ErrorList;
import com.helger.ebinterface.EbInterface61Marshaller;
import com.helger.ebinterface.v61.Ebi61InvoiceType;
import com.helger.io.file.FileSystemIterator;
import com.helger.io.file.IFileFilter;
import com.helger.text.locale.LocaleCache;
import com.helger.ubl21.UBL21Marshaller;

import at.austriapro.ebinterface.xrechnung.EXRechnungVersion;
import oasis.names.specification.ubl.schema.xsd.invoice_21.InvoiceType;

/**
 * Test class for class {@link EbInterface61ToXRechnungUBLConverter}.
 *
 * @author Philip Helger
 */
public final class EbInterface61ToXRechnungUBLConverterTest
{
  private static final Logger LOGGER = LoggerFactory.getLogger (EbInterface61ToXRechnungUBLConverterTest.class);
  private static final Locale LOC = LocaleCache.getInstance ().getLocale ("de", "AT");

  private static final ICommonsSet <String> IGNORE_FILES = new CommonsHashSet <> ("ebinterface_6p1_sample_dokumentation.xml",
                                                                                  "ebinterface_6p1_sample_ecosio.xml",
                                                                                  "ebinterface_6p1_sample_more_consistent.xml",
                                                                                  "ebinterface_6p1_sample_ph2-below-the-line.xml");

  @Test
  public void testBasic ()
  {
    for (final EXRechnungVersion eXRechnungVersion : EXRechnungVersion.values ())
    {
      final EbInterface61ToXRechnungUBLConverter aToXRechnung = new EbInterface61ToXRechnungUBLConverter (LOC,
                                                                                                          LOC,
                                                                                                          eXRechnungVersion);
      aToXRechnung.setSupplierEndpointIDScheme ("0088")
                  .setSupplierEndpointID ("supplier")
                  .setCustomerEndpointIDScheme ("0204")
                  .setCustomerEndpointID ("customer");

      for (final File aFile : new FileSystemIterator (new File ("src/test/resources/external/ebinterface/ebi61")).withFilter (IFileFilter.filenameEndsWith (".xml")))
        if (!IGNORE_FILES.contains (aFile.getName ()))
        {
          LOGGER.info ("Reading '" + aFile.getName () + "' for conversion to " + eXRechnungVersion);

          final Ebi61InvoiceType aEbi = new EbInterface61Marshaller ().read (aFile);
          assertNotNull (aEbi);

          // To UBL
          final ErrorList aErrorList = new ErrorList ();
          final InvoiceType aInvoice = aToXRechnung.convert (aEbi, aErrorList);
          assertNotNull (aInvoice);

          if (aErrorList.containsAtLeastOneError ())
            LOGGER.info (UBL21Marshaller.invoice ().setFormattedOutput (true).getAsString (aInvoice));

          aErrorList.findAll (IError::isError, x -> LOGGER.info (x.getAsString (LOC)));
          assertTrue (aErrorList.containsNoError ());
        }
    }
  }

  @Test
  public void testConvertedFromXRechnungWithoutConfiguredEndpoints ()
  {
    // Created from the XRechnung test file 01.01a by the UBL to ebInterface conversion. No
    // endpoints are configured, so they must be taken from the ebInterface document.
    final File aFile = new File ("src/test/resources/external/ebinterface/ebi61-from-xrechnung/ebinterface_6p1_from_xrechnung_01.01a.xml");
    final Ebi61InvoiceType aEbi = new EbInterface61Marshaller ().read (aFile);
    assertNotNull (aEbi);

    for (final EXRechnungVersion eXRechnungVersion : EXRechnungVersion.values ())
    {
      final ErrorList aErrorList = new ErrorList ();
      final InvoiceType aInvoice = new EbInterface61ToXRechnungUBLConverter (LOC, LOC, eXRechnungVersion).convert (aEbi,
                                                                                                               aErrorList);
      assertNotNull (aInvoice);

      aErrorList.findAll (IError::isError, x -> LOGGER.info (eXRechnungVersion + ": " + x.getAsString (LOC)));
      assertTrue (eXRechnungVersion + ": " + aErrorList.getAllErrors ().toString (), aErrorList.containsNoError ());

      // The elements and attributes that EN 16931 advises against must have been removed
      final ErrorList aNotRecommended = aErrorList.getSubList (x -> x.getErrorID () != null &&
                                                                    (x.getErrorID ().startsWith ("UBL-CR-") ||
                                                                     x.getErrorID ().startsWith ("UBL-DT-")));
      assertTrue (eXRechnungVersion + ": " + aNotRecommended.toString (), aNotRecommended.isEmpty ());

      // The delivery period of the first line is the line period (BG-26), the line delivery is removed
      assertEquals (1, aInvoice.getInvoiceLineAtIndex (0).getInvoicePeriodCount ());
      assertEquals (0, aInvoice.getInvoiceLineAtIndex (0).getDeliveryCount ());
      assertEquals (0, aInvoice.getInvoiceLineAtIndex (1).getInvoicePeriodCount ());

      // The specification identifier (BT-24) must match the XRechnung version
      assertTrue (eXRechnungVersion + ": " + aErrorList.toString (),
                  aErrorList.getSubList (x -> "BR-DE-21".equals (x.getErrorID ())).isEmpty ());
    }
  }
}
