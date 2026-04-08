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

WebUI.click(findTestObject('Object Repository/From_Checkout/Shop_Menu'))

WebUI.click(findTestObject('Object Repository/From_Checkout/basket_btn'))

WebUI.click(findTestObject('Object Repository/From_Checkout/ViewBasket_btn'))

WebUI.click(findTestObject('Object Repository/From_Checkout/Checkout_btn'))

WebUI.click(findTestObject('Object Repository/From_Checkout/div_Returning customer Click here to loginI_1465f4'))

WebUI.setText(findTestObject('Object Repository/From_Checkout/input__billing_first_name'), 'ardi')

WebUI.setText(findTestObject('Object Repository/From_Checkout/input__billing_last_name'), 'yanto')

WebUI.setText(findTestObject('Object Repository/From_Checkout/input__billing_email'), 'too@gmail.com')

WebUI.setText(findTestObject('Object Repository/From_Checkout/input__billing_phone'), '082122700116')

WebUI.setText(findTestObject('Object Repository/From_Checkout/input__billing_address_1'), 'depok')

WebUI.setText(findTestObject('Object Repository/From_Checkout/input__billing_city'), 'depok')

WebUI.setText(findTestObject('Object Repository/From_Checkout/input__billing_postcode'), '12345')

WebUI.click(findTestObject('Object Repository/From_Checkout/input_Check Payments_payment_method_cod'))

WebUI.click(findTestObject('Object Repository/From_Checkout/input_PayPal Express Checkout_place_order'))

