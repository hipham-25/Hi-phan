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

String url_user = GlobalVariable.url_user
WebUI.openBrowser(url_user)
WebUI.maximizeWindow()

WebUI.click(findTestObject('Object Repository/AddToCart_page/lbl_backLogin'))

WebUI.click(findTestObject('Object Repository/Register_page/btn_register'))

WebUI.setText(findTestObject('Object Repository/Register_page/txt_userName'), 'Pham Thi Hi')
WebUI.setText(findTestObject('Object Repository/Register_page/txt_email'), 'hipham12@gmail.com')
WebUI.setText(findTestObject('Object Repository/Register_page/txt_address'), '101 B Lê Hữu Trác')
WebUI.click(findTestObject('Object Repository/Register_page/txt_detailAddress'))
WebUI.setText(findTestObject('Object Repository/Register_page/txt_password'), '+kxG8kHOm0v8NozlbWHl9w==')
WebUI.setText(findTestObject('Object Repository/Register_page/txt_confirmPassword'), '+kxG8kHOm0v8NozlbWHl9w==')
	
WebUI.click(findTestObject('Object Repository/Register_page/btn_submitRegister'))

WebUI.verifyElementText(findTestObject('Object Repository/Register_page/lbl_messgeSuccessful'), 'Đăng ký thành công!')
WebUI.closeBrowser()

