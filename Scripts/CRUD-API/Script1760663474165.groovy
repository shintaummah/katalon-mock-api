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

def responsePost= WS.sendRequest(findTestObject('POST'))
WS.verifyResponseStatusCode(responsePost, 201)

def userId= WS.getElementPropertyValue(responsePost, 'id')

println('New id : ' + userId)

def responseGetid = WS.sendRequest(findTestObject('GET-byid', [('id') : userId]))
WS.verifyResponseStatusCode(responseGetid, 200)
WS.verifyElementPropertyValue(responseGetid, 'id', userId)



def responseDelete= WS.sendRequest(findTestObject('DELETE-byid', [('id') : userId]))
WS.verifyResponseStatusCode(responseDelete, 200)

def responseGetiddua= WS.sendRequest(findTestObject('GET-byid', [('id') : userId]))
WS.verifyResponseStatusCode(responseGetiddua, 404)
