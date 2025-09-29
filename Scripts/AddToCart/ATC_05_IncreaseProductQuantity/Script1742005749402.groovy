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

// 1️⃣ Đăng nhập tài khoản
WebUI.callTestCase(findTestCase('Login_User/LG_04_SuccessfulLogin'), [:], FailureHandling.STOP_ON_FAILURE)

// 2️⃣ Truy cập giỏ hàng
WebUI.click(findTestObject('Object Repository/AddToCart_page/btn_cartIcon'))
WebUI.verifyElementText(findTestObject('Object Repository/AddToCart_page/lbl_title'), 'Giỏ hàng của bạn')

// 3️⃣ Chọn cửa hàng (nếu có màn hình này)
WebUI.click(findTestObject('Object Repository/AddToCart_page/btn_cartDetail'))

// 4️⃣ Lấy số lượng sản phẩm ban đầu
WebUI.waitForElementVisible(findTestObject('Object Repository/AddToCart_page/lbl_numberCart'), 5)  // Chờ phần tử hiển thị
String initialQtyText = WebUI.getText(findTestObject('Object Repository/AddToCart_page/lbl_numberCart')).replaceAll("[^0-9]", "").trim()
int initialQty = Integer.parseInt(initialQtyText)

TestObject btnIncrease = findTestObject('Object Repository/AddToCart_page/btn_increaseQuatity')
if (btnIncrease == null) {
    WebUI.comment("🚨 LỖI: Không tìm thấy 'btn_increaseQuatity' trong Object Repository!")
    return
}

// 5️⃣ Tăng số lượng sản phẩm
int increaseTimes = 2
for (int i = 0; i < increaseTimes; i++) {
    WebUI.click(btnIncrease)
}

// 6️⃣ Chờ đến khi số lượng cập nhật đúng
boolean isUpdated = WebUI.waitForElementAttributeValue(findTestObject('Object Repository/AddToCart_page/lbl_numberCart'), 
    'innerText', String.valueOf(initialQty + increaseTimes), 10)

// 7️⃣ Kiểm tra số lượng sau khi tăng
String updatedQtyText = WebUI.getText(findTestObject('Object Repository/AddToCart_page/lbl_numberCart')).replaceAll("[^0-9]", "").trim()
int updatedQty = Integer.parseInt(updatedQtyText)
WebUI.verifyEqual(updatedQty, initialQty + increaseTimes)

// 8️⃣ Giảm số lượng sản phẩm lại về ban đầu
for (int i = 0; i < increaseTimes; i++) {
    WebUI.click(findTestObject('Object Repository/AddToCart_page/btn_decreaseQuatity'))
}

// 9️⃣ Chờ đến khi số lượng về lại ban đầu
boolean isReduced = WebUI.waitForElementAttributeValue(findTestObject('Object Repository/AddToCart_page/lbl_numberCart'), 
    'innerText', String.valueOf(initialQty), 10)

// 🔟 Kiểm tra số lượng sau khi giảm về ban đầu
String finalQtyText = WebUI.getText(findTestObject('Object Repository/AddToCart_page/lbl_numberCart')).replaceAll("[^0-9]", "").trim()
int finalQty = Integer.parseInt(finalQtyText)
WebUI.verifyEqual(finalQty, initialQty)
