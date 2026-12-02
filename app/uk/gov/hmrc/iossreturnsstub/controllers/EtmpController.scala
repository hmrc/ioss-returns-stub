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

import play.api.Logging
import play.api.libs.json.Json
import play.api.mvc.*
import uk.gov.hmrc.iossreturnsstub.models.ObligationsDateRange
import uk.gov.hmrc.iossreturnsstub.models.etmp.*
import uk.gov.hmrc.iossreturnsstub.utils.FutureSyntax.FutureOps
import uk.gov.hmrc.iossreturnsstub.utils.JsonSchemaHelper
import uk.gov.hmrc.iossreturnsstub.utils.ReturnData.*
import uk.gov.hmrc.play.bootstrap.backend.controller.BackendController

import java.time.LocalDate
import javax.inject.{Inject, Singleton}
import scala.concurrent.ExecutionContext

@Singleton()
class EtmpController @Inject()(
                                cc: ControllerComponents,
                                jsonSchemaHelper: JsonSchemaHelper
                              )
  extends BackendController(cc) with Logging {

  implicit val ec: ExecutionContext = cc.executionContext

  private def lastYear = LocalDate.now().minusYears(1).toString.substring(2, 4)
  private def twoYearsAgo = LocalDate.now().minusYears(2).toString.substring(2, 4)

  def getVatReturn(iossNumber: String, period: String): Action[AnyContent] = Action.async { implicit request =>
    logger.info(s"Here's the request: ${request} ${request.headers} ${request.body}")


    jsonSchemaHelper.applySchemaHeaderValidation(request.headers) {

      val vatReturn = (iossNumber, period) match {
        case ("IM9003333333", "23AL") => nilReturn(iossNumber, "23AL")
        case ("IM9004444444", _) => salesToEuNoCorrectionsReturn(iossNumber, period)
        case ("IM9005999777", _) => salesToEuNoCorrectionsReturnPartial(iossNumber, period, LocalDate.of(2024, 1, 15), LocalDate.of(2024, 1, 31))
        case ("IM9009955555", _) => salesToEuNoCorrectionsReturnPartial(iossNumber, "24AB", LocalDate.of(2024, 2, 1), LocalDate.of(2024, 2, 11))
        case ("IM9005555555", _) => salesToEuWithPositiveCorrectionsReturn(iossNumber, period)
        case ("IM9006666666", _) => noSalesToEuWithPositiveAndNegativeCorrectionsReturn(iossNumber, period)
        case ("IM9001233211", s"${twoYearsAgo}AJ") => correctionsScenarioOctoberReturn
        case ("IM9001233211", s"${twoYearsAgo}AK") => correctionsScenarioNovemberReturn
        case ("IM9001233211", s"${twoYearsAgo}AL") => correctionsScenarioDecemberReturn
        case ("IM9001236667", "24AL") => December2024Returns
        case ("IM9001236667", "25AA") => January2025Returns
        case ("IM9001001001", "24AL") => NetpDecember2024
        case ("IM9001001001", "25AA") | ("IM9001144771", "25AA") | ("IM9001144884", "25AA") | ("IM9001236666", "25AA") => NetpJanuary2025
        case ("IM9001144771", "25AB") | ("IM9001144884", "25AB") => NetpFebruary2025
        case ("IM9001234567", s"${lastYear}AJ") => octoberLastYearReturn
        case ("IM9001234567", s"${lastYear}AK") => returnWithPositiveAndNegativeCorrections( s"${lastYear}AK", LocalDate.now().minusYears(1).withMonth(11).withDayOfMonth(1), LocalDate.now().minusYears(1).withMonth(11).withDayOfMonth(30))
        case ("IM9008888882", "22AK") => returnWithPositiveAndNegativeCorrections("22AK", LocalDate.of(2022, 11, 1), LocalDate.of(2022, 11, 30))
        case ("IM9008888882", "22AL") => returnWithPositiveAndNegativeCorrections("22AL", LocalDate.of(2022, 12, 1), LocalDate.of(2022, 12, 31))
        case ("IM9006230000", _) | ("IM9004230000", _) | ("IM9007230005", _) | ("IM9007230004", _) | ("IM9007230002", _) | ("IM9007230001", _) => basicVatReturn(iossNumber, period)
        case _ => standardVatReturn(iossNumber, period)
      }

      Ok(Json.toJson(vatReturn)).toFuture

    }
  }

  def getObligations(idType: String, idNumber: String, regimeType: String, dateRange: ObligationsDateRange, status: Option[String]): Action[AnyContent] = Action.async {
    implicit request =>

      logger.info(s"With request: $request ${request.headers} ${request.body}")
      jsonSchemaHelper.applySchemaHeaderValidation(request.headers) {

        def generateObligations(idNumber: String): EtmpObligations = idNumber match {
          case "IM9001234568" | "IM9029999994" | "IM9039999994" | "IM9059999994" | "IM9001233211" | "IM9004999991"
               | "IM9019999998" | "IM9004999993" | "IM9004999992" | "IM9004999994" | "IM9005999993" | "IM9005999996"
               | "IM9005999991" | "IM9005999992" | "IM9005999994" | "IM9029999997" | "IM9019999997" | "IM9003232323" => StubData.multipleCorrectionPeriods
          case "IM9001234569" => StubData.multipleCorrectionPeriodYears
          case "IM9001234999" | "IM9001238999" => StubData.moreThanThreeCorrectionPeriodYears
          case "IM9001239999" => StubData.moreThanThreeYearsOpenReturns
          case "IM9001236668" => StubData.moreThanSixYearsFulfilledReturns
          case "IM9008888888" | "IM9008888887" => StubData.singleCorrectionPeriods
          case "IM9009999888" | "IM9009999992" => StubData.firstPeriodNoCorrections
          case "IM9008888886" | "IM9008888884" | "IM9008888883" | "IM9007230000" | "IM9007230003" | "IM9007230006" => StubData.previousThreeMonthsSubmittedPeriods
          case "IM9006230000" | "IM9007230002" | "IM9004230000" | "IM9007230005" => StubData.previousFourToSixMonthsSubmittedPeriods
          case "IM9007230001" | "IM9007230004" => StubData.previousSevenToNineMonthsSubmittedPeriods
          case "IM9008888882" => StubData.sixMonthsAcrossTwoYearsSubmittedPeriods
          case "IM9008888885" => StubData.previousMonthSubmittedPeriod
          case "IM9005999777" => StubData.firstSubmittedReturnAfterTransferringFromAnotherMSID
          case "IM9005999997" | "IM9005555551" => StubData.firstReturnAfterTransferringFromAnotherMSID
          case "IM9005999977" => StubData.secondReturnAfterTransferringFromAnotherMSID
          case "IM9009955555" => StubData.returnsSubmittedBeforeTransferringToAnotherMSID
          case "IM9009999555" | "IM9005555552" => StubData.returnsBeforeTransferringToAnotherMSID
          case "IM9009995555" => StubData.returnsBeforeTransferringToAnotherMSIDTwoOpen
          case "IM9002999993" => StubData.periodsBeforeQuarantine
          case "IM9003999993" => StubData.periodBeforeCurrentQuarantine
          case "IM9001236667" => StubData.fullMonthsResponse
          case "IM9003333333" | "IM9004444444" => StubData.fulfilledDecember2023Response
          case "IM9006231111" => StubData.oldestPreviousRegistrationFulfilled
          case "IM9007231111" => StubData.latestPreviousRegistrationFulfilled
          case "IM9001001001" => StubData.twoFulfilledDifferentYears
          case "IM9002002002" => StubData.sixYearsAgoNetp
          case "IM9004004004" => StubData.threeYearsAgoNetpOpenOverThreeYears
          case "IM9005005555" => StubData.threeYearsAgoNetpFulfilled
          case "IM9005005005" => StubData.threeYearsAgoNetpOpen
          case "IM9001144667" | "IM9001144668" => StubData.nineMonthsAndEightMonthsAgoNetp
          case "IM9001144669" | "IM9001144670" | "IM9002144669" | "IM9002144670" => StubData.sixMonthsAndFiveMonthsAgoNetp
          case "IM9001144671" | "IM9001144672" | "IM9002144671" | "IM9002144672" => StubData.threeMonthsAndTwoMonthsAgoNetp
          case "IM9001144884" => StubData.twoFulfilledIntExcluded
          case "IM9001236666" => StubData.oneFulfilledOneOpenIntExcluded
          case "IM9001144771" | "IM9001144772" | "IM9001144777" | "IM9006655443" | "IM9006655552"
                | "IM9002221221" | "IM9002221222" | "IM9002221223" | "IM9002221224" => StubData.twoFulfilledInt
          case "IM9001144773" | "IM9001144774" | "IM9001144775" | "IM9001144776" | "IM9001144778"
                | "IM9006655441" | "IM9006655442" | "IM9006655551" | "IM9006655553" => StubData.allOpenInt
          case "IM9000000044" => StubData.fulfilledTwoMonthsAgo
          case _ => StubData.defaultObligationsResponse
        }

        val obligationsResponse = generateObligations(idNumber)

        Ok(Json.toJson(obligationsResponse)).toFuture
      }
  }

  def getReturnCorrection(iossNumber: String, country: String, period: String): Action[AnyContent] = Action.async {
    implicit request =>

      jsonSchemaHelper.applySchemaHeaderValidation(request.headers) {

        val accumulativeCorrectionAmount = (iossNumber, country, period) match {
          case ("IM9001144777", "DE", "25AA") => BigDecimal(1000.00)
          case ("IM9001144777", "DE", "25AB") => BigDecimal(2000.00)
          case ("IM9001144777", "FR", "25AB") => BigDecimal(1500.00)
          case ("IM9001234567", "DE", s"${lastYear}AJ") => BigDecimal(1469.13)
          case ("IM9001234567", "DE", s"${lastYear}AK") => BigDecimal(2469.13)
          case ("IM9001234567", "FR", s"${lastYear}AJ") => BigDecimal(1397.30)
          case ("IM9001234567", "FR", s"${lastYear}AK") => BigDecimal(2397.30)
          case ("IM9001233211", "DE", s"${twoYearsAgo}AJ") => BigDecimal(3500.00)
          case ("IM9001233211", "FR", s"${twoYearsAgo}AJ") => BigDecimal(4500.00)
          case ("IM9001234569", "DE", StubData.novemberLastYear) => BigDecimal(2469.13)
          case ("IM9001234569", "FR", StubData.decemberTwoYearsAgo) => BigDecimal(2397.30)
          case _ => BigDecimal(0)
        }

        val etmpReturnCorrectionValueResponse: EtmpReturnCorrectionValue =
          EtmpReturnCorrectionValue(
            maximumCorrectionValue = accumulativeCorrectionAmount
          )

        Ok(Json.toJson(etmpReturnCorrectionValueResponse)).toFuture
      }
  }
}
