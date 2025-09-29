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
import java.awt.Robot as Robot
import java.awt.Toolkit as Toolkit
import java.awt.datatransfer.StringSelection as StringSelection
import java.awt.event.KeyEvent as KeyEvent

// Đăng nhập vào hệ thống
WebUI.callTestCase(findTestCase('Login_Store/LG_01_SuccessfullLogin'), [:], FailureHandling.STOP_ON_FAILURE)

// Điều hướng đến trang quản lý sản phẩm
WebUI.click(findTestObject('Object Repository/CreateProduct_page/lbl_productManagement'))

// Chọn một sản phẩm cần cập nhật
WebUI.click(findTestObject('Object Repository/UpdateProduct_page/btn_existingProduct'))

WebUI.click(findTestObject('Object Repository/UpdateProduct_page/btn_editProduct'))

// Cập nhật thông tin sản phẩm
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_storeName'), 'Product A update')

WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_description'), 'This is a description of Product A update .')

// Chọn danh mục sản phẩm
WebUI.click(findTestObject('Object Repository/CreateProduct_page/dropdown_category'))

WebUI.click(findTestObject('Object Repository/CreateProduct_page/txt_itemCategory') // Chọn 'Electronics'
    )

// Nhập giá, giảm giá, số lượng tồn kho, ngày hết hạn
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_originPrice'), '50000')

WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_discountPrice'), '10')

WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_quantityStock'), '10')

WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_dateExpiration'), '12/31/2025')

WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_typeProduct'), 'Sản phẩm đông lạnh')

// Nhập giá và số lượng
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_originPrice'), '50000')

WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_discountPrice'), '10')

WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_quantityStock'), '100')

WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_dateExpiration'), '03/30/2025')

// Upload từng ảnh một
// Chờ cửa sổ mở ra
// Upload ảnh đầu tiên
uploadSingleImage('C:\\Users\\DELL\\Pictures\\Image_product_test\\cam01.jpg')

WebUI.delay(1)

// Upload ảnh thứ hai
uploadSingleImage('C:\\Users\\DELL\\Pictures\\Image_product_test\\cam0.jpg')

// Nhấn nút 'Thêm' để tạo sản phẩm
WebUI.scrollToElement(findTestObject('Object Repository/UpdateProduct_page/btn_submitEdit'), 5)

WebUI.click(findTestObject('Object Repository/UpdateProduct_page/btn_submitEdit'))

void uploadSingleImage(String imagePath) {
    WebUI.scrollToPosition(0, 0)

    WebUI.click(findTestObject('Object Repository/CreateProduct_page/txt_image'))

    WebUI.delay(2)

    StringSelection selection = new StringSelection(imagePath)

    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null)

    Robot robot = new Robot()

    robot.keyPress(KeyEvent.VK_CONTROL)

    robot.keyPress(KeyEvent.VK_V)

    robot.keyRelease(KeyEvent.VK_V)

    robot.keyRelease(KeyEvent.VK_CONTROL)

    WebUI.delay(1)

    robot.keyPress(KeyEvent.VK_ENTER)

    robot.keyRelease(KeyEvent.VK_ENTER)

    WebUI.delay(2)
}

// Nhấn nút cập nhật sản phẩm
// Kiểm tra thông báo cập nhật thành công
// WebUI.verifyElementText(findTestObject('Object Repository/ProductManagement_Page/lbl_confirmationMessage'), 'Sản phẩm đã được update thành công')