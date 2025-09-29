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

// Mở trình duyệt và truy cập vào trang đăng ký
String url_user = GlobalVariable.url_user
WebUI.openBrowser(url_user)	
WebUI.maximizeWindow()

// Click vào nút "Đăng ký"
WebUI.click(findTestObject('Object Repository/AddToCart_page/lbl_backLogin'))
WebUI.click(findTestObject('Object Repository/Register_page/btn_register'))

// Nhập email không hợp lệ
WebUI.setText(findTestObject('Object Repository/Register_page/txt_email'), 'hi@mail')
WebUI.click(findTestObject('Object Repository/Register_page/btn_submitRegister'))

// Kiểm tra thông báo lỗi hiển thị dưới trường email
WebUI.verifyElementText(findTestObject('Object Repository/Register_page/lbl_invalidEmail'), 'Email không hợp lệ.')

// Đóng trình duyệt
WebUI.closeBrowser()