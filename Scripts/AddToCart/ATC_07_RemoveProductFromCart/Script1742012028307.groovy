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

// 1️⃣ Đăng nhập vào tài khoản
WebUI.callTestCase(findTestCase('Login_User/LG_04_SuccessfulLogin'), [:], FailureHandling.STOP_ON_FAILURE)

// 2️⃣ Truy cập giỏ hàng
WebUI.click(findTestObject('Object Repository/AddToCart_page/btn_cartIcon'))
WebUI.verifyElementText(findTestObject('Object Repository/AddToCart_page/lbl_title'), 'Giỏ hàng của bạn')

WebUI.click(findTestObject('Object Repository/AddToCart_page/btn_cartDetail'))
// 3️⃣ Xóa tất cả sản phẩm trong giỏ hàng
def deleteButtons = WebUI.findWebElements(findTestObject('Object Repository/AddToCart_page/btn_deleteCart'), 10)

for (int i = 0; i < deleteButtons.size(); i++) {
    TestObject deleteButton = findTestObject('Object Repository/AddToCart_page/btn_deleteCart', [('index') : i])
    WebUI.click(deleteButton) // Click bằng TestObject
    WebUI.delay(1)
}

// 5️⃣ Kiểm tra dòng chữ "Giỏ hàng của bạn đang trống"
boolean isEmptyTextCorrect = WebUI.verifyElementText(findTestObject('Object Repository/AddToCart_page/lbl_cartEmpty'), 'Giỏ hàng của bạn đang trống.')

// 6️⃣ Đóng trình duyệt
WebUI.closeBrowser()
