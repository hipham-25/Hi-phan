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

// 1. Điều hướng đến trang "Quản lý sản phẩm"
WebUI.callTestCase(findTestCase('Login_Store/LG_01_SuccessfullLogin'), [:], FailureHandling.STOP_ON_FAILURE)
WebUI.click(findTestObject('Object Repository/CreateProduct_page/lbl_productManagement'))

// 2. Chọn sản phẩm để cập nhật
WebUI.click(findTestObject('Object Repository/UpdateProduct_page/btn_existingProduct'))
WebUI.click(findTestObject('Object Repository/UpdateProduct_page/btn_editProduct'))

// 3. Nhập tên sản phẩm
String invalidProductName = 'Product B'
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_storeName'), invalidProductName)

// 4. Nhập các thông tin hợp lệ khác
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_description'), 'Kael Rivenhart là một chiến binh lang thang với quá khứ bí ẩn và ánh mắt sắc bén của kẻ từng trải qua nhiều trận chiến. Sinh ra trong một gia tộc danh giá nhưng bị lưu đày sau một biến cố, Kael lang thang khắp các vùng đất, tìm kiếm cơ hội để chuộc lại danh dự')
WebUI.click(findTestObject('Object Repository/CreateProduct_page/dropdown_category'))
WebUI.click(findTestObject('Object Repository/CreateProduct_page/txt_itemCategory'))

WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_typeProduct'), 'Sản phẩm đông lạnh')
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_originPrice'), '50000')
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_discountPrice'), '120')
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_quantityStock'), '10')
WebUI.setText(findTestObject('Object Repository/CreateProduct_page/txt_dateExpiration'), '12/31/2025')


// 6. Nhấn nút "Cập nhật"
WebUI.scrollToElement(findTestObject('Object Repository/UpdateProduct_page/btn_submitEdit'), 5)
WebUI.click(findTestObject('Object Repository/UpdateProduct_page/btn_submitEdit'))

// 7. Kiểm tra thông báo lỗi từ trình duyệt
TestObject inputField = findTestObject('Object Repository/CreateProduct_page/txt_discountPrice')
String script = 'return arguments[0].validationMessage;'
JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getWebDriver()
String validationMessage = js.executeScript(script, WebUI.findWebElement(inputField))

WebUI.verifyMatch(validationMessage, 'Value must be less than or equal to 100.', false)

// Đóng trình duyệt
WebUI.closeBrowser()