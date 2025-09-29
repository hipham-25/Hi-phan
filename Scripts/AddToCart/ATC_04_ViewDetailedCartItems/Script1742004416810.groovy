import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.callTestCase(findTestCase('Login_User/LG_04_SuccessfulLogin'), [:], FailureHandling.STOP_ON_FAILURE)
WebUI.click(findTestObject('Object Repository/AddToCart_page/btn_cartIcon'))
WebUI.verifyElementText(findTestObject('Object Repository/AddToCart_page/lbl_title'), 'Giỏ hàng của bạn')

WebUI.click(findTestObject('Object Repository/AddToCart_page/btn_cartDetail'))

WebUI.verifyElementPresent(findTestObject('Object Repository/AddToCart_page/lbl_productName'), 10)
WebUI.verifyElementPresent(findTestObject('Object Repository/AddToCart_page/lbl_imageProduct'), 10)
WebUI.verifyElementPresent(findTestObject('Object Repository/AddToCart_page/lbl_prductPrice'), 10)
WebUI.verifyElementPresent(findTestObject('Object Repository/AddToCart_page/lbl_productQuatity'), 10)
WebUI.verifyElementPresent(findTestObject('Object Repository/AddToCart_page/lbl_totalPrice'), 10)
WebUI.verifyElementPresent(findTestObject('Object Repository/AddToCart_page/lbl_storeLocation'), 10)





