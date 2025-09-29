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

String url_store = GlobalVariable.url_store
WebUI.openBrowser(url_store)
WebUI.maximizeWindow()

// Nhập email không tồn tại và mật khẩu hợp lệ
WebUI.setText(findTestObject('Object Repository/Login_store_page/txt_email'), 'nonexist@gmail.com')
WebUI.setEncryptedText(findTestObject('Object Repository/Login_store_page/txt_passWord'), 'LTcOVL0cno8=') // Mã hóa password

// Click nút đăng nhập
WebUI.click(findTestObject('Object Repository/Login_store_page/btn_login'))

// Kiểm tra thông báo lỗi hiển thị đúng
WebUI.verifyElementText(findTestObject('Object Repository/Login_store_page/lbl_errorMessage'), 'Tài khoản hoặc mật khẩu không đúng.')

WebUI.closeBrowser()
