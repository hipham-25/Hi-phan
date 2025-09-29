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

import java.awt.Robot
import java.awt.Toolkit
import java.awt.datatransfer.StringSelection
import java.awt.event.KeyEvent

import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.JavascriptExecutor

// 1. Điều hướng đến trang tạo sản phẩm
WebUI.callTestCase(findTestCase('Login_Store/LG_01_SuccessfullLogin'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/CreateProduct_page/lbl_productManagement'))
WebUI.click(findTestObject('Object Repository/CreateProduct_page/btn_createProduct'))

// 2. Nhập thông tin sản phẩm với dữ liệu không hợp lệ
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_storeName'), 'Product B')
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_description'), 'Bột giặt XYZ với công thức đột phá giúp đánh bay vết bẩn cứng đầu.')

// 3. Chọn danh mục sản phẩm
WebUI.click(findTestObject('Object Repository/CreateProduct_page/dropdown_category'))
WebUI.click(findTestObject('Object Repository/CreateProduct_page/txt_itemCategory')) // Chọn 'Electronics'

WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_typeProduct'), 'Sản phẩm tẩy rửa')

// 4. Nhập giá trị không hợp lệ (giá < 0)
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_originPrice'), '-50000')
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_discountPrice'), '10')
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_quantityStock'), '10')

WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_dateExpiration'), '12/31/2025')

// 5. Upload hình ảnh sản phẩm
WebUI.scrollToPosition(0, 0)
WebUI.click(findTestObject('Object Repository/CreateProduct_page/txt_image'))

WebUI.delay(2)

// Đường dẫn tới ảnh
String imagePath = "C:\\Users\\DELL\\Pictures\\Image_product_test\\product1.jpg"

// Sao chép đường dẫn vào clipboard
StringSelection selection = new StringSelection(imagePath)
Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null)

// Sử dụng Robot để dán đường dẫn và nhấn Enter
Robot robot = new Robot()
robot.keyPress(KeyEvent.VK_CONTROL)
robot.keyPress(KeyEvent.VK_V)
robot.keyRelease(KeyEvent.VK_V)
robot.keyRelease(KeyEvent.VK_CONTROL)

WebUI.delay(1)

// Nhấn Enter để chọn file
robot.keyPress(KeyEvent.VK_ENTER)
robot.keyRelease(KeyEvent.VK_ENTER)

WebUI.delay(2)

// 6. Nhấn nút 'Thêm' để tạo sản phẩm
WebUI.scrollToElement(findTestObject('Object Repository/CreateProduct_page/btn_submitCreateProduct'), 5)
WebUI.waitForElementClickable(findTestObject('Object Repository/CreateProduct_page/btn_submitCreateProduct'), 5)
WebUI.click(findTestObject('Object Repository/CreateProduct_page/btn_submitCreateProduct'))

// 7. Kiểm tra thông báo lỗi từ trình duyệt
TestObject inputField = findTestObject('Object Repository/CreateProduct_page/txt_originPrice')
String script = 'return arguments[0].validationMessage;'
JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getWebDriver()
String validationMessage = js.executeScript(script, WebUI.findWebElement(inputField))

WebUI.verifyMatch(validationMessage, 'Value must be greater than or equal to 0.', false)

// Đóng trình duyệt
WebUI.closeBrowser()