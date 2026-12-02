/*
 * Copyright 2023 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.iossreturnsstub.controllers

import uk.gov.hmrc.iossreturnsstub.models._
import uk.gov.hmrc.iossreturnsstub.models.etmp.{EtmpObligation, EtmpObligationDetails, EtmpObligations, EtmpObligationsFulfilmentStatus}

import java.time.{LocalDate, Month}
import java.time.Month._

object StubData {

  private val firstDayForOctober = LocalDate.of(2023, Month.OCTOBER, 1)
  private val lastDayForOctober = LocalDate.of(2023, Month.OCTOBER, 31)
  private val firstDayForNovember = LocalDate.of(2023, Month.NOVEMBER, 1)
  private val lastDayForNovember = LocalDate.of(2023, Month.NOVEMBER, 30)

  private val firstDayOfThreeMonthsAgoPeriod = LocalDate.now().minusMonths(3).withDayOfMonth(1)
  private val lastDayOfThreeMonthsAgoPeriod = LocalDate.now().minusMonths(2).withDayOfMonth(1).minusDays(1)
  private val firstDayOfTwoMonthsAgoPeriod = LocalDate.now().minusMonths(2).withDayOfMonth(1)
  private val lastDayOfTwoMonthsAgoPeriod = LocalDate.now().minusMonths(1).withDayOfMonth(1).minusDays(1)
  private val firstDayOfOneMonthAgoPeriod = LocalDate.now().minusMonths(1).withDayOfMonth(1)
  private val lastDayOfOneMonthAgoPeriod = LocalDate.now().withDayOfMonth(1).minusDays(1)

  private val firstDayOfSixMonthsAgoPeriod = LocalDate.now().minusMonths(6).withDayOfMonth(1)
  private val lastDayOfSixMonthsAgoPeriod = LocalDate.now().minusMonths(5).withDayOfMonth(1).minusDays(1)
  private val firstDayOfFiveMonthsAgoPeriod = LocalDate.now().minusMonths(5).withDayOfMonth(1)
  private val lastDayOfFiveMonthsAgoPeriod = LocalDate.now().minusMonths(4).withDayOfMonth(1).minusDays(1)
  private val firstDayOfFourMonthsAgoPeriod = LocalDate.now().minusMonths(4).withDayOfMonth(1)
  private val lastDayOfFourMonthsAgoPeriod = LocalDate.now().minusMonths(3).withDayOfMonth(1).minusDays(1)

  private val firstDayOfNineMonthsAgoPeriod = LocalDate.now().minusMonths(9).withDayOfMonth(1)
  private val lastDayOfNineMonthsAgoPeriod = LocalDate.now().minusMonths(8).withDayOfMonth(1).minusDays(1)
  private val firstDayOfEightMonthsAgoPeriod = LocalDate.now().minusMonths(8).withDayOfMonth(1)
  private val lastDayOfEightMonthsAgoPeriod = LocalDate.now().minusMonths(7).withDayOfMonth(1).minusDays(1)
  private val firstDayOfSevenMonthsAgoPeriod = LocalDate.now().minusMonths(7).withDayOfMonth(1)
  private val lastDayOfSevenMonthsAgoPeriod = LocalDate.now().minusMonths(6).withDayOfMonth(1).minusDays(1)

  private val threeYearsAgoThreeMonths = getEtmpStringFromDate(LocalDate.now().minusYears(3).minusMonths(3))
  private val threeYearsAgoTwoMonths = getEtmpStringFromDate(LocalDate.now().minusYears(3).minusMonths(2))
  private val threeYearsAgoOneMonth = getEtmpStringFromDate(LocalDate.now().minusYears(3).minusMonths(1))
  private val threeYearsAgo = getEtmpStringFromDate(LocalDate.now().minusYears(3))

  private val threeYearsAgoThreeMonthsFirst = LocalDate.now().minusYears(3).minusMonths(3).withDayOfMonth(1)
  private val threeYearsAgoThreeMonthsLast = LocalDate.now().minusYears(3).minusMonths(2).withDayOfMonth(1).minusDays(1)
  private val threeYearsAgoTwoMonthsFirst = LocalDate.now().minusYears(3).minusMonths(2).withDayOfMonth(1)
  private val threeYearsAgoTwoMonthsLast = LocalDate.now().minusYears(3).minusMonths(1).withDayOfMonth(1).minusDays(1)
  private val threeYearsAgoOneMonthFirst = LocalDate.now().minusYears(3).minusMonths(1).withDayOfMonth(1)
  private val threeYearsAgoOneMonthLast = LocalDate.now().minusYears(3).withDayOfMonth(1).minusDays(1)

  private val twoYearsAgoElevenMonths = getEtmpStringFromDate(LocalDate.now().minusYears(2).minusMonths(11))
  private val twoYearsAgoTenMonths = getEtmpStringFromDate(LocalDate.now().minusYears(2).minusMonths(10))

  private val lastYearShort = LocalDate.now().minusYears(1).toString.substring(2, 4)
  private val twoYearsAgoShort = LocalDate.now().minusYears(2).toString.substring(2, 4)


  val items = Seq(
    Item(
      amount = Some(BigDecimal(1000)),
      clearingReason = Some("01"),
      paymentReference = Some("a"),
      paymentAmount = Some(BigDecimal(500)),
      paymentMethod = Some("A")
    )
  )

  val financialTransactions = Seq(
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayForOctober),
      taxPeriodTo = Some(lastDayForOctober),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayForNovember),
      taxPeriodTo = Some(lastDayForNovember),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    )
  )

  val singleOutstandingPayment = Seq(
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayForNovember),
      taxPeriodTo = Some(lastDayForNovember),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    )
  )

  val singleReturnFullyPaid = Seq(
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(LocalDate.now().minusYears(1).withMonth(11).withDayOfMonth(1)),
      taxPeriodTo = Some(LocalDate.now().minusYears(1).withMonth(11).withDayOfMonth(30)),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(0)),
      clearedAmount = Some(BigDecimal(1500)),
      items = Some(items)
    )
  )

  val threeReturnsTwoOutstandingOnePaid = Seq(
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfThreeMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfThreeMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfTwoMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfTwoMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(0)),
      clearedAmount = Some(BigDecimal(1500)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfOneMonthAgoPeriod),
      taxPeriodTo = Some(lastDayOfOneMonthAgoPeriod),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    )
  )

  val threeReturnsTwoOutstandingOnePaidPreviousRegistration = Seq(
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfNineMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfNineMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(2000)),
      outstandingAmount = Some(BigDecimal(1750)),
      clearedAmount = Some(BigDecimal(250)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfEightMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfEightMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(2000)),
      outstandingAmount = Some(BigDecimal(1000)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfSevenMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfSevenMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(2000)),
      outstandingAmount = Some(BigDecimal(0)),
      clearedAmount = Some(BigDecimal(2000)),
      items = Some(items)
    )
  )

  val threeReturnsOutstandingPreviousRegistration = Seq(
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfSixMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfSixMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(2000)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1500)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfFiveMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfFiveMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(2000)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1500)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfFourMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfFourMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(2000)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1500)),
      items = Some(items)
    )
  )

  val threeReturnsOneOutstandingTwoPaidPreviousRegistration = Seq(
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfSixMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfSixMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(2000)),
      outstandingAmount = Some(BigDecimal(0)),
      clearedAmount = Some(BigDecimal(2000)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfFiveMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfFiveMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(2000)),
      outstandingAmount = Some(BigDecimal(2000)),
      clearedAmount = Some(BigDecimal(0)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfFourMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfFourMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(2000)),
      outstandingAmount = Some(BigDecimal(0)),
      clearedAmount = Some(BigDecimal(2000)),
      items = Some(items)
    )
  )

  val threeReturnsOneOutstandingTwoPaidOlderPreviousRegistration = Seq(
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfNineMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfNineMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(2000)),
      outstandingAmount = Some(BigDecimal(0)),
      clearedAmount = Some(BigDecimal(2000)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfEightMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfEightMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(2000)),
      outstandingAmount = Some(BigDecimal(1750)),
      clearedAmount = Some(BigDecimal(250)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfSevenMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfSevenMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(2000)),
      outstandingAmount = Some(BigDecimal(0)),
      clearedAmount = Some(BigDecimal(2000)),
      items = Some(items)
    )
  )

  val sixReturnsOutstanding = Seq(
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(LocalDate.of(2020, Month.JULY, 1)),
      taxPeriodTo = Some(LocalDate.of(2020, Month.JULY, 31)),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(LocalDate.of(2020, Month.AUGUST, 1)),
      taxPeriodTo = Some(LocalDate.of(2020, Month.AUGUST, 31)),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(LocalDate.of(2020, Month.SEPTEMBER, 1)),
      taxPeriodTo = Some(LocalDate.of(2020, Month.SEPTEMBER, 30)),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(LocalDate.of(2020, Month.OCTOBER, 1)),
      taxPeriodTo = Some(LocalDate.of(2020, Month.OCTOBER, 31)),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(LocalDate.of(2020, Month.NOVEMBER, 1)),
      taxPeriodTo = Some(LocalDate.of(2020, Month.NOVEMBER, 30)),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(LocalDate.of(2020, Month.DECEMBER, 1)),
      taxPeriodTo = Some(LocalDate.of(2020, Month.DECEMBER, 31)),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    )
  )

  val threeReturnsOnePartialOneUnpaidOnePaid: Seq[FinancialTransaction] = Seq(
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfThreeMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfThreeMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(1500)),
      clearedAmount = Some(BigDecimal(0)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfTwoMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfTwoMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(0)),
      clearedAmount = Some(BigDecimal(1500)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfOneMonthAgoPeriod),
      taxPeriodTo = Some(lastDayOfOneMonthAgoPeriod),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    )
  )

  val twoReturnsOnePartialOneUnpaid: Seq[FinancialTransaction] = Seq(
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(LocalDate.of(2025, Month.JANUARY, 1)),
      taxPeriodTo = Some(LocalDate.of(2025, Month.JANUARY, 31)),
      originalAmount = Some(BigDecimal(1397.30)),
      outstandingAmount = Some(BigDecimal(1397.30)),
      clearedAmount = Some(BigDecimal(0)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(LocalDate.of(2025, Month.FEBRUARY, 1)),
      taxPeriodTo = Some(LocalDate.of(2025, Month.FEBRUARY, 28)),
      originalAmount = Some(BigDecimal(1397.30)),
      outstandingAmount = Some(BigDecimal(397.30)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    )
  )

  val twoReturnsOneUnpaidOnePaid: Seq[FinancialTransaction] = Seq(
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(LocalDate.of(2025, Month.JANUARY, 1)),
      taxPeriodTo = Some(LocalDate.of(2025, Month.JANUARY, 31)),
      originalAmount = Some(BigDecimal(1397.30)),
      outstandingAmount = Some(BigDecimal(1397.30)),
      clearedAmount = Some(BigDecimal(0)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(LocalDate.of(2025, Month.FEBRUARY, 1)),
      taxPeriodTo = Some(LocalDate.of(2025, Month.FEBRUARY, 28)),
      originalAmount = Some(BigDecimal(1397.30)),
      outstandingAmount = Some(BigDecimal(0)),
      clearedAmount = Some(BigDecimal(1397.30)),
      items = Some(items)
    )
  )

  val threeReturnsOneUnknownOneUnpaidOnePaid: Seq[FinancialTransaction] = Seq(
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfThreeMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfThreeMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(1500)),
      clearedAmount = Some(BigDecimal(0)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfTwoMonthsAgoPeriod),
      taxPeriodTo = Some(lastDayOfTwoMonthsAgoPeriod),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(0)),
      clearedAmount = Some(BigDecimal(1500)),
      items = Some(items)
    )
  )


  val oneReturnWithOutstanding = Seq(
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(firstDayOfOneMonthAgoPeriod),
      taxPeriodTo = Some(lastDayOfOneMonthAgoPeriod),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    ))

  val netpOverThreeYears: Seq[FinancialTransaction] = Seq(
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(threeYearsAgoThreeMonthsFirst),
      taxPeriodTo = Some(threeYearsAgoThreeMonthsLast),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(1500)),
      clearedAmount = Some(BigDecimal(0)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(threeYearsAgoTwoMonthsFirst),
      taxPeriodTo = Some(threeYearsAgoTwoMonthsLast),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(500)),
      clearedAmount = Some(BigDecimal(1000)),
      items = Some(items)
    ),
    FinancialTransaction(
      chargeType = Some("G Ret FR EU-OMS"),
      mainType = None,
      taxPeriodFrom = Some(threeYearsAgoOneMonthFirst),
      taxPeriodTo = Some(threeYearsAgoOneMonthLast),
      originalAmount = Some(BigDecimal(1500)),
      outstandingAmount = Some(BigDecimal(0)),
      clearedAmount = Some(BigDecimal(1500)),
      items = Some(items)
    )
  )


  val defaultObligationsResponse: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = s"${lastYearShort}AL"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = s"${lastYearShort}AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = s"${lastYearShort}AJ"
      )
    )
  )))

  val fullMonthsResponse: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AL"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "25AA"
      )
    )
  )))

  val multipleCorrectionPeriods: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = s"${twoYearsAgoShort}AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = s"${twoYearsAgoShort}AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = s"${twoYearsAgoShort}AL"
      )
    )
  )))

  val multipleCorrectionPeriodYears: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = getEtmpStringFromDate(LocalDate.now().minusYears(1).withMonth(1))
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = getEtmpStringFromDate(LocalDate.now().minusYears(1).withMonth(2))
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = getEtmpStringFromDate(LocalDate.now().minusYears(1).withMonth(3))
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = getEtmpStringFromDate(LocalDate.now().minusYears(1).withMonth(4))
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = getEtmpStringFromDate(LocalDate.now().minusYears(1).withMonth(5))
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = getEtmpStringFromDate(LocalDate.now().minusYears(1).withMonth(6))
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = getEtmpStringFromDate(LocalDate.now().minusYears(1).withMonth(7))
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = getEtmpStringFromDate(LocalDate.now().minusYears(1).withMonth(8))
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = getEtmpStringFromDate(LocalDate.now().minusYears(1).withMonth(9))
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = getEtmpStringFromDate(LocalDate.now().minusYears(1).withMonth(10))
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = getEtmpStringFromDate(LocalDate.now().minusYears(1).withMonth(11))
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = getEtmpStringFromDate(LocalDate.now().minusYears(1).withMonth(12))
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = getEtmpStringFromDate(LocalDate.now().minusYears(2).withMonth(10))
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = getEtmpStringFromDate(LocalDate.now().minusYears(2).withMonth(11))
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = getEtmpStringFromDate(LocalDate.now().minusYears(2).withMonth(12))
      )
    )
  )))

  val moreThanThreeCorrectionPeriodYears: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AC"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AD"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AE"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AF"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AG"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AH"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AI"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AL"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AC"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AD"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AE"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AF"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AG"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AH"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AI"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AL"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AC"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AD"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AE"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AF"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AG"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AH"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AI"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AL"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AG"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AH"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AI"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AL"
      )
    )
  )))

  val moreThanThreeYearsOpenReturns: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "23AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "23AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "23AC"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "23AD"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "23AE"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "23AF"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "23AG"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "23AH"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "23AI"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "23AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "23AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "23AL"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "22AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "22AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "22AC"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "22AD"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "22AE"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "22AF"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "22AG"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "22AH"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "22AI"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "22AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "22AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "22AL"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "21AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "21AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "21AC"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "21AD"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "21AE"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "21AF"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "21AG"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "21AH"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "21AI"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "21AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "21AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "21AL"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "20AG"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "20AH"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "20AI"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "20AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "20AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "20AL"
      )
    )
  )))

  val moreThanSixYearsFulfilledReturns: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AC"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AD"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AE"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AF"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AG"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AH"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AC"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AD"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AE"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AF"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AG"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AH"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AI"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AL"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AC"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AD"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AE"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AF"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AG"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AH"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AI"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "22AL"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AC"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AD"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AE"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AF"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AG"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AH"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AI"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "21AL"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AC"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AD"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AE"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AF"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AG"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AH"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AI"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "20AL"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "19AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "19AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "19AC"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "19AD"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "19AE"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "19AF"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "19AG"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "19AH"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "19AI"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "19AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "19AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "19AL"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "18AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "18AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "18AC"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "18AD"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "18AE"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "18AF"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "18AG"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "18AH"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "18AI"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "18AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "18AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "18AL"
      ),
    )
  )))

  val singleCorrectionPeriods: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = s"${lastYearShort}AK"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = s"${lastYearShort}AL"
      )
    )
  )))

  val firstPeriodNoCorrections: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "23AL"
      )
    )
  )))

  val previousThreeMonthsSubmittedPeriods: EtmpObligations = {
    val threeMonthsAgoPeriod = getEtmpStringFromDate(LocalDate.now().minusMonths(3))
    val twoMonthsAgoPeriod = getEtmpStringFromDate(LocalDate.now().minusMonths(2))
    val oneMonthAgoPeriod = getEtmpStringFromDate(LocalDate.now().minusMonths(1))

    EtmpObligations(obligations =
      Seq(EtmpObligation(
        obligationDetails = Seq(
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = threeMonthsAgoPeriod
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = twoMonthsAgoPeriod
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = oneMonthAgoPeriod
          )
        )
      ))
    )
  }

  val previousFourToSixMonthsSubmittedPeriods: EtmpObligations = {
    val sixMonthsAgoPeriod = getEtmpStringFromDate(LocalDate.now().minusMonths(6))
    val fiveMonthsAgoPeriod = getEtmpStringFromDate(LocalDate.now().minusMonths(5))
    val fourMonthAgoPeriod = getEtmpStringFromDate(LocalDate.now().minusMonths(4))

    EtmpObligations(obligations =
      Seq(EtmpObligation(
        obligationDetails = Seq(
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = sixMonthsAgoPeriod
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = fiveMonthsAgoPeriod
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = fourMonthAgoPeriod
          )
        )
      ))
    )
  }
  val previousSevenToNineMonthsSubmittedPeriods: EtmpObligations = {
    val nineMonthsAgoPeriod = getEtmpStringFromDate(LocalDate.now().minusMonths(9))
    val eightMonthsAgoPeriod = getEtmpStringFromDate(LocalDate.now().minusMonths(8))
    val sevenMonthAgoPeriod = getEtmpStringFromDate(LocalDate.now().minusMonths(7))

    EtmpObligations(obligations =
      Seq(EtmpObligation(
        obligationDetails = Seq(
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = nineMonthsAgoPeriod
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = eightMonthsAgoPeriod
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = sevenMonthAgoPeriod
          )
        )
      ))
    )
  }

  val sixMonthsAcrossTwoYearsSubmittedPeriods: EtmpObligations = {
    val october2022Period = getEtmpStringFromDate(LocalDate.of(2022, 10, 31))
    val november2022Period = getEtmpStringFromDate(LocalDate.of(2022, 11, 30))
    val december2022Period = getEtmpStringFromDate(LocalDate.of(2022, 12, 31))
    val october2023Period = getEtmpStringFromDate(LocalDate.of(2023, 10, 31))
    val november2023Period = getEtmpStringFromDate(LocalDate.of(2023, 11, 30))
    val december2023Period = getEtmpStringFromDate(LocalDate.of(2023, 12, 31))

    EtmpObligations(obligations =
      Seq(EtmpObligation(
        obligationDetails = Seq(
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = october2022Period
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = november2022Period
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = december2022Period
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = october2023Period
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = november2023Period
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = december2023Period
          )
        )
      ))
    )
  }

  val fulfilledDecember2023Response: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AL"
      )
    )
  )))

  val previousMonthSubmittedPeriod: EtmpObligations = {
    val oneMonthAgoPeriod = getEtmpStringFromDate(LocalDate.now().minusMonths(1))

    EtmpObligations(obligations =
      Seq(EtmpObligation(
        obligationDetails = Seq(
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = oneMonthAgoPeriod
          )
        )
      ))
    )
  }

  val periodsBeforeQuarantine: EtmpObligations = {
    val firstMonthPeriod = getEtmpStringFromDate(LocalDate.now().minusYears(2).minusMonths(2))
    val secondMonthPeriod = getEtmpStringFromDate(LocalDate.now().minusYears(2).minusMonths(1))
    val thirdMonthPeriod = getEtmpStringFromDate(LocalDate.now().minusYears(2))

    EtmpObligations(obligations =
      Seq(EtmpObligation(
        obligationDetails = Seq(
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = firstMonthPeriod
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = secondMonthPeriod
          ),
        EtmpObligationDetails(
          status = EtmpObligationsFulfilmentStatus.Fulfilled,
          periodKey = thirdMonthPeriod
        )
      )
      ))
    )
  }

  val periodBeforeCurrentQuarantine: EtmpObligations = {
    val previousMonth = getEtmpStringFromDate(LocalDate.now().minusMonths(1))

    EtmpObligations(obligations =
      Seq(EtmpObligation(
        obligationDetails = Seq(
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = previousMonth
          )
        )
      ))
    )
  }

  val firstSubmittedReturnAfterTransferringFromAnotherMSID: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AA"
      )
    )
  )))

  val firstReturnAfterTransferringFromAnotherMSID: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "24AA"
      )
    )
  )))

  val secondReturnAfterTransferringFromAnotherMSID: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "24AB"
      ),
        EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AA"
      )
    )
  )))

  val returnsSubmittedBeforeTransferringToAnotherMSID: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AL"
      )
    )
  )))

  val returnsBeforeTransferringToAnotherMSID: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "24AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AL"
      )
    )
  )))

  val returnsBeforeTransferringToAnotherMSIDTwoOpen: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "24AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "24AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "23AL"
      )
    )
  )))

  val oldestPreviousRegistrationFulfilled: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AJ"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AK"
      )
    )
  )))

  val latestPreviousRegistrationFulfilled: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AL"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "25AA"
      )
    )
  )))

  val twoFulfilledDifferentYears: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "25AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "24AL"
      )
    )
  )))


  val twoFulfilledInt: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "25AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "25AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "25AC"
      )
    )
  )))

  val twoFulfilledIntExcluded: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "25AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "25AB"
      )
    )
  )))

  val oneFulfilledOneOpenIntExcluded: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Fulfilled,
        periodKey = "25AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "25AB"
      )
    )
  )))

  val allOpenInt: EtmpObligations = EtmpObligations(obligations = Seq(EtmpObligation(
    obligationDetails = Seq(
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "25AA"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "25AB"
      ),
      EtmpObligationDetails(
        status = EtmpObligationsFulfilmentStatus.Open,
        periodKey = "25AC"
      )
    )
  )))

  val sixYearsAgoNetp: EtmpObligations = {
    val sixYearsTwoMonths = getEtmpStringFromDate(LocalDate.now().minusYears(6).minusMonths(2))
    val sixYearsOneMonth = getEtmpStringFromDate(LocalDate.now().minusYears(6).minusMonths(1))
    val sixYears = getEtmpStringFromDate(LocalDate.now().minusYears(6))
    val fiveYearsElevenMonths = getEtmpStringFromDate(LocalDate.now().minusYears(5).minusMonths(11))


    EtmpObligations(obligations =
      Seq(EtmpObligation(
        obligationDetails = Seq(
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = sixYearsTwoMonths
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = sixYearsOneMonth
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = sixYears
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = fiveYearsElevenMonths
          )
        )
      ))
    )
  }

  val threeYearsAgoNetpFulfilled: EtmpObligations = {

    EtmpObligations(obligations =
      Seq(EtmpObligation(
        obligationDetails = Seq(
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = threeYearsAgoThreeMonths
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = threeYearsAgoTwoMonths
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = threeYearsAgoOneMonth
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = threeYearsAgo
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = twoYearsAgoElevenMonths
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = twoYearsAgoTenMonths
          )
        )
      ))
    )
  }

  val threeYearsAgoNetpOpenOverThreeYears: EtmpObligations = {

    EtmpObligations(obligations =
      Seq(EtmpObligation(
        obligationDetails = Seq(
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Open,
            periodKey = threeYearsAgoThreeMonths
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Open,
            periodKey = threeYearsAgoTwoMonths
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = threeYearsAgoOneMonth
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = threeYearsAgo
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = twoYearsAgoElevenMonths
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = twoYearsAgoTenMonths
          )
        )
      ))
    )
  }

  val threeYearsAgoNetpOpen: EtmpObligations = {

    EtmpObligations(obligations =
      Seq(EtmpObligation(
        obligationDetails = Seq(
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Open,
            periodKey = threeYearsAgoThreeMonths
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Open,
            periodKey = threeYearsAgoTwoMonths
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Open,
            periodKey = threeYearsAgoOneMonth
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Open,
            periodKey = threeYearsAgo
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Open,
            periodKey = twoYearsAgoElevenMonths
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Open,
            periodKey = twoYearsAgoTenMonths
          )
        )
      ))
    )
  }

  val novemberLastYear = getEtmpStringFromDate(LocalDate.now().minusYears(1).withMonth(11))
  val decemberTwoYearsAgo = getEtmpStringFromDate(LocalDate.now().minusYears(2).withMonth(12))

  val nineMonthsAndEightMonthsAgoNetp: EtmpObligations = {
    val nineMonths = getEtmpStringFromDate(LocalDate.now().minusMonths(9))
    val eightMonths = getEtmpStringFromDate(LocalDate.now().minusMonths(8))

    EtmpObligations(obligations =
      Seq(EtmpObligation(
        obligationDetails = Seq(
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = nineMonths
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = eightMonths
          )
        )
      ))
    )
  }

  val sixMonthsAndFiveMonthsAgoNetp: EtmpObligations = {
    val sixMonths = getEtmpStringFromDate(LocalDate.now().minusMonths(6))
    val fiveMonths = getEtmpStringFromDate(LocalDate.now().minusMonths(5))

    EtmpObligations(obligations =
      Seq(EtmpObligation(
        obligationDetails = Seq(
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = sixMonths
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = fiveMonths
          )
        )
      ))
    )
  }

  val threeMonthsAndTwoMonthsAgoNetp: EtmpObligations = {
    val threeMonths = getEtmpStringFromDate(LocalDate.now().minusMonths(3))
    val twoMonths = getEtmpStringFromDate(LocalDate.now().minusMonths(2))

    EtmpObligations(obligations =
      Seq(EtmpObligation(
        obligationDetails = Seq(
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = threeMonths
          ),
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = twoMonths
          )
        )
      ))
    )
  }

  val fulfilledTwoMonthsAgo: EtmpObligations = {
    val twoMonths = getEtmpStringFromDate(LocalDate.now().minusMonths(2))

    EtmpObligations(obligations =
      Seq(EtmpObligation(
        obligationDetails = Seq(
          EtmpObligationDetails(
            status = EtmpObligationsFulfilmentStatus.Fulfilled,
            periodKey = twoMonths
          )
        )
      ))
    )
  }

  private def getEtmpStringFromDate(date: LocalDate): String = {
    s"${toEtmpYearString(date.getYear)}${toEtmpMonthString(date.getMonth)}"
  }

  private def toEtmpYearString(year: Int): String =
    year.toString.substring(2)

  private def toEtmpMonthString(month: Month): String = {
    month match {
      case JANUARY => "AA"
      case FEBRUARY => "AB"
      case MARCH => "AC"
      case APRIL => "AD"
      case MAY => "AE"
      case JUNE => "AF"
      case JULY => "AG"
      case AUGUST => "AH"
      case SEPTEMBER => "AI"
      case OCTOBER => "AJ"
      case NOVEMBER => "AK"
      case DECEMBER => "AL"
    }
  }
}
