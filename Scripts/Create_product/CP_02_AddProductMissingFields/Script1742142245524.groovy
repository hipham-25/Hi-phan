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

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import java.awt.Toolkit
import java.awt.datatransfer.StringSelection
import java.awt.Robot
import java.awt.event.KeyEvent

// 1. Đăng nhập và điều hướng đến trang tạo sản phẩm
WebUI.callTestCase(findTestCase('Login_Store/LG_01_SuccessfullLogin'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/CreateProduct_page/lbl_productManagement'))
WebUI.click(findTestObject('Object Repository/CreateProduct_page/btn_createProduct'))

// 2. Nhập thông tin sản phẩm nhưng bỏ trống "Tên sản phẩm" (trường bắt buộc)
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_description'),
	'Bột giặt XYZ với công thức đột phá giúp đánh bay vết bẩn cứng đầu chỉ trong một lần giặt.')

// 3. Chọn danh mục sản phẩm
WebUI.click(findTestObject('Object Repository/CreateProduct_page/dropdown_category'))
WebUI.click(findTestObject('Object Repository/CreateProduct_page/txt_itemCategory')) // Chọn 'Electronics'

WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_typeProduct'), 'Sản phẩm đông lạnh')

// 4. Nhập giá và số lượng
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_originPrice'), '50000')
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_discountPrice'), '10')
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_quantityStock'), '100')

// 5. Nhập ngày hết hạn
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_dateExpiration'), '12/31/2025')

// 6. Upload hình ảnh sản phẩm
WebUI.scrollToPosition(0, 0)
WebUI.click(findTestObject('Object Repository/CreateProduct_page/txt_image'))

WebUI.delay(2) // Chờ để cửa sổ mở ra

// Đường dẫn tới ảnh
String imagePath = "C:\\Users\\DELL\\Pictures\\Image_product_test\\product1.jpg"

// Sao chép đường dẫn vào clipboard
StringSelection selection = new StringSelection(imagePath)
Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null)

// Dán đường dẫn và nhấn Enter bằng Robot
Robot robot = new Robot()
robot.keyPress(KeyEvent.VK_CONTROL)
robot.keyPress(KeyEvent.VK_V)
robot.keyRelease(KeyEvent.VK_V)
robot.keyRelease(KeyEvent.VK_CONTROL)

WebUI.delay(1) // Chờ 1 giây

robot.keyPress(KeyEvent.VK_ENTER)
robot.keyRelease(KeyEvent.VK_ENTER)

WebUI.delay(2)

// 7. Nhấn nút 'Thêm' để tạo sản phẩm
WebUI.scrollToElement(findTestObject('Object Repository/CreateProduct_page/btn_submitCreateProduct'), 5)
WebUI.waitForElementClickable(findTestObject('Object Repository/CreateProduct_page/btn_submitCreateProduct'), 5)
WebUI.click(findTestObject('Object Repository/CreateProduct_page/btn_submitCreateProduct'))

// 8. Kiểm tra thông báo lỗi xuất hiện dưới trường bị thiếu
boolean isErrorDisplayed = WebUI.verifyElementVisible(findTestObject('Object Repository/CreateProduct_page/lbl_ErrorMessage_RequiredField'), FailureHandling.CONTINUE_ON_FAILURE)


WebUI.closeBrowser()
