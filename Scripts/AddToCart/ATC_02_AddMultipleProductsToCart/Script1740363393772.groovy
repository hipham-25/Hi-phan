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

WebUI.waitForElementVisible(findTestObject('Object Repository/AddToCart_page/lbl_product'), 10)
WebUI.click(findTestObject('Object Repository/AddToCart_page/lbl_product'))

// Thêm sản phẩm vào giỏ hàng
WebUI.waitForElementClickable(findTestObject('Object Repository/AddToCart_page/btn_addToCart'), 10)
WebUI.click(findTestObject('Object Repository/AddToCart_page/btn_addToCart'))

// Chờ thông báo thành công
WebUI.waitForElementPresent(findTestObject('Object Repository/AddToCart_page/lbl_successfully'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/AddToCart_page/lbl_successfully'), '1')

// Thêm tiếp sản phẩm vào giỏ hàng
WebUI.waitForElementClickable(findTestObject('Object Repository/AddToCart_page/btn_addToCart1'), 10)
WebUI.click(findTestObject('Object Repository/AddToCart_page/btn_addToCart1'))

// Kiểm tra lại số lượng trong giỏ hàng
WebUI.waitForElementPresent(findTestObject('Object Repository/AddToCart_page/lbl_successfully'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/AddToCart_page/lbl_successfully'), '2')

// Đóng trình duyệt sau khi hoàn thành
WebUI.closeBrowser()
