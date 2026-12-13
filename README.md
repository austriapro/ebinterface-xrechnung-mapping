# ebinterface-xrechnung-mapping

<!-- ph-badge-start -->
[![Sonatype Central](https://maven-badges.sml.io/sonatype-central/at.austriapro/ebinterface-xrechnung-mapping/badge.svg)](https://maven-badges.sml.io/sonatype-central/at.austriapro/ebinterface-xrechnung-mapping/)
[![javadoc](https://javadoc.io/badge2/at.austriapro/ebinterface-xrechnung-mapping/javadoc.svg)](https://javadoc.io/doc/at.austriapro/ebinterface-xrechnung-mapping)

> If this project saved you some time or made your day a little easier, a star would mean a lot — it helps others find it too.
<!-- ph-badge-end -->

Mapping between ebInterface and the German XRechnung UBL.
This is a library to convert between the two formats.
There is no assigned user interface or the like.
To use the conversion between these formats, checkout https://labs.ebinterface.at/

## XRechnung UBL to ebInterface

To convert an XRechnung UBL to ebInterface use the following classes:
* `XRechnungUBLInvoiceToEbInterface40Converter` - convert to ebInterface v4.0
* `XRechnungUBLInvoiceToEbInterface41Converter` - convert to ebInterface v4.1
* `XRechnungUBLInvoiceToEbInterface42Converter` - convert to ebInterface v4.2
* `XRechnungUBLInvoiceToEbInterface43Converter` - convert to ebInterface v4.3
* `XRechnungUBLInvoiceToEbInterface50Converter` - convert to ebInterface v5.0
* `XRechnungUBLInvoiceToEbInterface60Converter` - convert to ebInterface v6.0
* `XRechnungUBLInvoiceToEbInterface61Converter` - convert to ebInterface v6.1

## XRechnung CII to ebInterface

To convert an XRechnung CII to ebInterface use the following classes:
* `XRechnungCIIInvoiceToEbInterface40Converter` - convert to ebInterface v4.0
* `XRechnungCIIInvoiceToEbInterface41Converter` - convert to ebInterface v4.1
* `XRechnungCIIInvoiceToEbInterface42Converter` - convert to ebInterface v4.2
* `XRechnungCIIInvoiceToEbInterface43Converter` - convert to ebInterface v4.3
* `XRechnungCIIInvoiceToEbInterface50Converter` - convert to ebInterface v5.0
* `XRechnungCIIInvoiceToEbInterface60Converter` - convert to ebInterface v6.0
* `XRechnungCIIInvoiceToEbInterface61Converter` - convert to ebInterface v6.1

## ebInterface to XRechnung UBL

To convert an ebInterface to an XRechnung UBL use the following classes:
* `EbInterface40ToXRechnungUBLConverter` - convert from ebInterface v4.0
* `EbInterface41ToXRechnungUBLConverter` - convert from ebInterface v4.1
* `EbInterface42ToXRechnungUBLConverter` - convert from ebInterface v4.2
* `EbInterface43ToXRechnungUBLConverter` - convert from ebInterface v4.3
* `EbInterface50ToXRechnungUBLConverter` - convert from ebInterface v5.0
* `EbInterface60ToXRechnungUBLConverter` - convert from ebInterface v6.0
* `EbInterface61ToXRechnungUBLConverter` - convert from ebInterface v6.1

The current supported XRechnung target versions are 1.2.2, 2.0.1, 2.1.1, 2.2.0, 2.3.1 and 3.0.2.

# Maven usage

Add the following to your pom.xml to use this artifact, replacing `x.y.z` with the effective version number:

```xml
<dependency>
  <groupId>at.austriapro</groupId>
  <artifactId>ebinterface-xrechnung-mapping</artifactId>
  <version>x.y.z</version>
</dependency>
```

# News and noteworthy

v4.0.1 - work in progress
* Updated to ebinterface-ubl-mapping 6.1.4
* Fixed the specification identifier (`CustomizationID`) of XRechnung 3.0 to `urn:cen.eu:en16931:2017#compliant#urn:xeinkauf.de:kosit:xrechnung_3.0` - the previously used `...urn:xoev-de:kosit:standard:xrechnung_3.0` resulted in warning BR-DE-21
* The conversion from ebInterface to XRechnung merges multiple item descriptions into a single `Item/Description`, because EN 16931 allows only one (UBL-SR-50)
* The conversion from ebInterface to XRechnung fills the mandatory `BuyerReference` (BT-10) from the `OrderReference/ID`, if no buyer reference is present (BR-DE-15)
* The conversion from ebInterface to XRechnung removes the deliveries on invoice line level, as EN 16931 has no such element (UBL-CR-550) - a delivery period of the line is available as line period (BG-26)
* The conversion from ebInterface to XRechnung no longer creates an empty `EndpointID` element if no endpoint is configured and the source document contains none
* The conversion from ebInterface to XRechnung removes the elements and attributes that the UBL syntax binding of EN 16931 advises against and that are reported as UBL-CR and UBL-DT warnings by the respective XRechnung version (e.g. `PaymentChannelCode`, `Item/PackSizeNumeric`, the country name of the seller and buyer addresses and the `listID`, `listAgencyID` and `name` attributes of the invoice type and currency codes)

v4.0.0 - 2026-12-11
* Requires Java 21 as the minimum version
* Updated to phive 13.x
* Updated to phive-rules 5.x

v3.1.0 - 2025-11-17
* Updated to ph-commons 12.1.0
* Using JSpecify annotations

v3.0.0 - 2025-08-29
* Requires Java 17 as the minimum version
* Updated to ph-commons 12.0.0

v2.4.0 - 2025-05-04
* Requires ph-ebinterface 7.1.1
* Requires ebinterface-ubl-mapping 5.3.0

v2.3.1 - 2024-10-17
* Using XRechnung 3.0.2 validation rules

v2.3.0 - 2024-10-10
* Updated to phive 10.x

v2.2.3 - 2024-07-13
* Updated to ebinterface-ubl-mapping 5.2.2
* Updated to cii2ubl 2.2.4

v2.2.2 - 2024-04-02
* Updated to ebinterface-ubl-mapping 5.2.0
* Ensured Java 21 compatibility

v2.2.1 - 2023-11-10
* Updated to ebinterface-ubl-mapping 5.1.2

v2.2.0 - 2023-09-26
* Updated to phive 9.x
* Updated to ebinterface-ubl-mapping 5.1.1
* Setting UBL XRechnung Profile ID to a default value
* Added support for XRechnung 3.0

v2.1.0 - 2023-04-30
* Updated to ph-ubl 8.x

v2.0.0 - 2023-03-03
* Using Java 11 as the baseline
* Updated to ph-commons 11
* Using JAXB 4.0 as the baseline
* Added support for XRechnung 2.3

v1.4.0 - 2022-10-12
* Added support for XRechnung 2.2
* Added support for ebInterface 6.1

v1.3.0 - 2021-05-02
* Updated to ph-commons 10.1

v1.2.0 - 2021-03-22
* Updated to ph-commons 10

v1.1.2 - 2021-01-11
* Updated to conform to EN16931 rules 1.3.3
* Updated to en16931-cii2ubl 1.3.0

v1.1.1 - 2020-11-26

version updates

v1.1.0 - 2020-11-06
* Added support for creating XRechnung 2.0.0 documents

v1.0.9 - 2020-09-17
* Updated to Jakarta JAXB 2.3.3

v1.0.8 - 2020-08-30
* Updated to ph-ubl 6.4.0
* Updated to ph-ebinterface 6.2.0
* Updated to ebinterface-ubl-mapping 4.6.0

v1.0.7 - 2020-06-08
* Updated to ph-bdve 6.0.0

v1.0.6 - 2020-05-27
* Updated to new Maven groupIds

v1.0.5 - 2020-05-14
* Added support for ebInterface 6.0
* Made ebInterface customizer customizable

v1.0.4 - 2020-04-01
* Updated to ebinterface-ubl-mapping 4.5.4
* Updated to en16931-cii2ubl 1.2.0

v1.0.3 - 2020-02-07
* Updated to peppol-commons 8.x

v1.0.2 - 2020-01-13
* Updated to support the XRechnung 1.2.2 document type

v1.0.1 - 2019-10-14
* Updated to ebinterface-ubl-mapping 4.5.1

v1.0.0 - 2019-10-01
* Changed all package names to `at.austriapro`
* Changed the Maven group `at.austriapro`

v0.9.0 - 2019-09-18
* Initial version using ebinterface-ubl-mapping v4.0.0 and cii2ubl v1.1.5

---

My personal [Coding Styleguide](https://github.com/phax/meta/blob/master/CodingStyleguide.md) |
On Twitter: <a href="https://twitter.com/philiphelger">@philiphelger</a>
