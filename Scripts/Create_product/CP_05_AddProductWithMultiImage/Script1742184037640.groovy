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

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI;
import com.kms.katalon.core.model.FailureHandling;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

// Đăng nhập vào hệ thống
WebUI.callTestCase(findTestCase('Login_Store/LG_01_SuccessfullLogin'), [:], FailureHandling.STOP_ON_FAILURE);

// Điều hướng đến trang tạo sản phẩm
WebUI.click(findTestObject('Object Repository/CreateProduct_page/lbl_productManagement'));
WebUI.click(findTestObject('Object Repository/CreateProduct_page/btn_createProduct'));

// Nhập thông tin sản phẩm
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_storeName'), 'Product D');
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_description'), 'Bột giặt XYZ với công thức đột phá giúp đánh bay vết bẩn cứng đầu.');

// Chọn danh mục sản phẩm
WebUI.click(findTestObject('Object Repository/CreateProduct_page/dropdown_category'));
WebUI.click(findTestObject('Object Repository/CreateProduct_page/txt_itemCategory'));

WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_typeProduct'), 'Electronics');

// Nhập giá, số lượng và ngày hết hạn
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_originPrice'), '50000');
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_discountPrice'), '10');
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_quantityStock'), '100');
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_dateExpiration'), '12/31/2025');

// Hàm upload ảnh
void uploadSingleImage(String imagePath) {
	WebUI.scrollToPosition(0, 0);
	WebUI.click(findTestObject('Object Repository/CreateProduct_page/txt_image'));
	WebUI.delay(2);
	
	StringSelection selection = new StringSelection(imagePath);
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
	
	Robot robot = new Robot();
	robot.keyPress(KeyEvent.VK_CONTROL);
	robot.keyPress(KeyEvent.VK_V);
	robot.keyRelease(KeyEvent.VK_V);
	robot.keyRelease(KeyEvent.VK_CONTROL);
	
	WebUI.delay(1);
	robot.keyPress(KeyEvent.VK_ENTER);
	robot.keyRelease(KeyEvent.VK_ENTER);
	WebUI.delay(2);
}

// Upload quá nhiều ảnh
uploadSingleImage("C:\\Users\\DELL\\Pictures\\Image_product_test\\product1.jpg");
uploadSingleImage("C:\\Users\\DELL\\Pictures\\Image_product_test\\cam0.jpg");
uploadSingleImage("C:\\Users\\DELL\\Pictures\\Image_product_test\\camngot.jpg");



// Kiểm tra xem nút có hiển thị không
boolean isVisible = WebUI.verifyElementVisible(findTestObject('Object Repository/CreateProduct_page/txt_image'))

// Kiểm tra xem nút có bị vô hiệu hóa không (không thể click)
boolean isNotClickable = WebUI.verifyElementNotClickable(findTestObject('Object Repository/CreateProduct_page/txt_image'))

// Nếu cả hai điều kiện đều đúng thì pass
if (isVisible && isNotClickable) {
	WebUI.comment("✅ Nút hiển thị nhưng không thể click -> Test PASSED")
} else {
	WebUI.comment("❌ Kiểm tra thất bại -> Test FAILED")
}



