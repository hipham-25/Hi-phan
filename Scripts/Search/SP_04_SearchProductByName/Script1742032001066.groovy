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

// Quay lại trang chủ nếu cần
WebUI.click(findTestObject('Object Repository/AddToCart_page/lbl_backLogin'))


WebUI.click(findTestObject('Object Repository/Search_page/btn_searchBox'))

WebUI.click(findTestObject('Object Repository/Search_page/txt_inputSearch'))
// Nhập tên store "Lotte Mart Đà Nẵng"
WebUI.setText(findTestObject('Object Repository/Search_page/txt_inputSearch'), 'Nạm bò 365 Fresh 300g')

// Kiểm tra kết quả có hiển thị đúng không
WebUI.verifyElementText(findTestObject('Object Repository/Search_page/lbl_productName'), 'Nạm bò 365 Fresh 300g')