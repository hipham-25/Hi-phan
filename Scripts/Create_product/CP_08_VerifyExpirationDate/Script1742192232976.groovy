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
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import java.text.SimpleDateFormat
import java.util.Calendar
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.JavascriptExecutor

// 1. Điều hướng đến trang "Quản lý sản phẩm" và mở form "Thêm sản phẩm mới"
WebUI.callTestCase(findTestCase('Login_Store/LG_01_SuccessfullLogin'), [:], FailureHandling.STOP_ON_FAILURE)
WebUI.click(findTestObject('Object Repository/CreateProduct_page/lbl_productManagement'))
WebUI.click(findTestObject('Object Repository/CreateProduct_page/btn_createProduct'))

// 2. Nhập thông tin sản phẩm
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_storeName'), 'Bột giặt XYZ')
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_description'), 'Bột giặt XYZ với công thức đột phá giúp đánh bay vết bẩn cứng đầu.')
WebUI.click(findTestObject('Object Repository/CreateProduct_page/dropdown_category'))
WebUI.click(findTestObject('Object Repository/CreateProduct_page/txt_itemCategory')) // Chọn 'Electronics'
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_typeProduct'), 'Sản phẩm đông lạnh')
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_originPrice'), '50000')
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_discountPrice'), '10')
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_quantityStock'), '10')

// 3. Kiểm tra nhập ngày hết hạn không hợp lệ
SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy")
Calendar calendar = Calendar.getInstance()

// Nhập ngày trong quá khứ
calendar.add(Calendar.DAY_OF_MONTH, -3)  // Lùi 3 ngày trước
String pastDate = sdf.format(calendar.getTime())
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_dateExpiration'), pastDate)

// Nhấn "Thêm" và kiểm tra thông báo lỗi
WebUI.click(findTestObject('Object Repository/CreateProduct_page/btn_submitCreateProduct'))

// 5. Kiểm tra thông báo lỗi từ trình duyệt cho trường dateExpiration
TestObject dateExpirationField = findTestObject('Object Repository/CreateProduct_page/txt_dateExpiration')
String script = 'return arguments[0].validationMessage;'
JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getWebDriver()
String validationMessage = js.executeScript(script, WebUI.findWebElement(dateExpirationField))

WebUI.verifyMatch(validationMessage, 'Value must be 03/18/2025 or later.', false)



