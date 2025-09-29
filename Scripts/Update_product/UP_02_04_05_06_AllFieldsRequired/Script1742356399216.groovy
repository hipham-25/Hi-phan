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
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import java.awt.Robot
import java.awt.Toolkit
import java.awt.datatransfer.StringSelection
import java.awt.event.KeyEvent
import org.openqa.selenium.Keys
// Đăng nhập vào hệ thống
WebUI.callTestCase(findTestCase('Login_Store/LG_01_SuccessfullLogin'), [:], FailureHandling.STOP_ON_FAILURE)

// Điều hướng đến trang quản lý sản phẩm
WebUI.click(findTestObject('Object Repository/CreateProduct_page/lbl_productManagement'))

// Chọn một sản phẩm cần cập nhật
WebUI.click(findTestObject('Object Repository/UpdateProduct_page/btn_existingProduct'))
WebUI.click(findTestObject('Object Repository/UpdateProduct_page/btn_editProduct'))

// Bỏ trống tên sản phẩm
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_storeName'), '  ')

// Nhập mô tả sản phẩm
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_description'), '  ')

// Chọn danh mục sản phẩm
WebUI.click(findTestObject('Object Repository/CreateProduct_page/dropdown_category'))

// Nhập giá, giảm giá, số lượng tồn kho, ngày hết hạn
WebUI.click(findTestObject('Object Repository/CreateProduct_page/txt_originPrice'))
WebUI.sendKeys(findTestObject('Object Repository/CreateProduct_page/txt_originPrice'), Keys.chord(Keys.CONTROL, 'a', Keys.BACK_SPACE))

WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_discountPrice'), '10')
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_quantityStock'), '100')
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_dateExpiration'), '12/31/2025')


// Nhấn nút 'Cập nhật' sản phẩm
WebUI.scrollToElement(findTestObject('Object Repository/UpdateProduct_page/btn_submitEdit'), 5)
WebUI.click(findTestObject('Object Repository/UpdateProduct_page/btn_submitEdit'))

// Kiểm tra thông báo lỗi hiển thị đúng
// 5. Kiểm tra thông báo lỗi

// Kiểm tra lỗi "Tên sản phẩm không được để trống"
TestObject errorLabelProductName = findTestObject('Object Repository/UpdateProduct_page/lbl_errorProductName')
String actualErrorTextProductName = WebUI.getText(errorLabelProductName)
String expectedErrorTextProductName = 'Tên sản phẩm không được để trống'
WebUI.verifyMatch(actualErrorTextProductName, expectedErrorTextProductName, false, FailureHandling.STOP_ON_FAILURE)

// Kiểm tra lỗi "Mô tả sản phẩm không được để trống"
TestObject errorLabelDescription = findTestObject('Object Repository/UpdateProduct_page/lbl_errorDescription')
String actualErrorTextDescription = WebUI.getText(errorLabelDescription)
String expectedErrorTextDescription = 'Mô tả sản phẩm không được để trống'
WebUI.verifyMatch(actualErrorTextDescription, expectedErrorTextDescription, false, FailureHandling.STOP_ON_FAILURE)

// Kiểm tra lỗi "Mô tả sản phẩm không được để trống"
TestObject errorLabelOriginPrice = findTestObject('Object Repository/UpdateProduct_page/lbl_errorOriginPrice')
String actualErrorTextOriginPrice = WebUI.getText(errorLabelOriginPrice)
String expectedErrorTextOriginPrice = 'Giá gốc không được để trống'
WebUI.verifyMatch(actualErrorTextOriginPrice, expectedErrorTextOriginPrice, false, FailureHandling.STOP_ON_FAILURE)


// Đóng trình duyệt

