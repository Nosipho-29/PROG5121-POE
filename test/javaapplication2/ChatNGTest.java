/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package javaapplication2;

import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_Lab
 */
public class ChatNGTest {
    
    public ChatNGTest() {
    }

    @BeforeClass
    public static void setUpClass() throws Exception {
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @BeforeMethod
    public void setUpMethod() throws Exception {
    }

    @AfterMethod
    public void tearDownMethod() throws Exception {
    }

    /**
     * Test of checkUserName method, of class Chat.
     */
    @Test
    public void testCheckUserName() {
        System.out.println("checkUserName");
        String username = "";
        Chat instance = new Chat();
        boolean expResult = false;
        boolean result = instance.checkUserName(username);
        assertEquals(result, expResult);
       
    }

    /**
     * Test of checkPasswordComplexity method, of class Chat.
     */
    @Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "";
        Chat instance = new Chat();
        boolean expResult = false;
        boolean result = instance.checkPasswordComplexity(password);
        assertEquals(result, expResult);
        
    }

    /**
     * Test of checkCellPhone method, of class Chat.
     */
    @Test
    public void testCheckCellPhone() {
        System.out.println("checkCellPhone");
        String phoneNumber = "";
        boolean expResult = false;
        boolean result = Chat.checkCellPhone(phoneNumber);
        assertEquals(result, expResult);
        
    }

    /**
     * Test of checkMessageIdLength method, of class Chat.
     */
    @Test
    public void testCheckMessageIdLength() {
        System.out.println("checkMessageIdLength");
        String messageId = "";
        Chat instance = new Chat();
        boolean expResult = false;
        boolean result = instance.checkMessageIdLength(messageId);
        assertEquals(result, expResult);
        
    }

    /**
     * Test of checkRecipientCellLength method, of class Chat.
     */
    @Test
    public void testCheckRecipientCellLength() {
        System.out.println("checkRecipientCellLength");
        String cellphone = "";
        Chat instance = new Chat();
        int expResult = 0;
        int result = instance.checkRecipientCellLength(cellphone);
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of registerUser method, of class Chat.
     */
    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        Chat instance = new Chat();
        String expResult = "";
        String result = instance.registerUser();
        assertEquals(result, expResult);
        
    }

    /**
     * Test of loginUser method, of class Chat.
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        Chat instance = new Chat();
        boolean expResult = false;
        boolean result = instance.loginUser();
        assertEquals(result, expResult);
        
    }

    /**
     * Test of returnLoginStatus method, of class Chat.
     */
    @Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        Chat instance = new Chat();
        String expResult = "";
        String result = instance.returnLoginStatus();
        assertEquals(result, expResult);
        
    }

    /**
     * Test of sendMessage method, of class Chat.
     */
    @Test
    public void testSendMessage() {
        System.out.println("sendMessage");
        Chat instance = new Chat();
        instance.sendMessage();
        
    }

    /**
     * Test of checkMessageId method, of class Chat.
     */
    @Test
    public void testCheckMessageId() {
        System.out.println("checkMessageId");
        Chat instance = new Chat();
        String expResult = "";
        String result = instance.checkMessageId();
        assertEquals(result, expResult);
       
    }

    /**
     * Test of createMessageHash method, of class Chat.
     */
    @Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        String messageId = "";
        String messageContent = "";
        int i = 0;
        Chat instance = new Chat();
        String expResult = "";
        String result = instance.createMessageHash(messageId, messageContent, i);
        assertEquals(result, expResult);
       
    }

    /**
     * Test of returnTotalMessages method, of class Chat.
     */
    @Test
    public void testReturnTotalMessages() {
        System.out.println("returnTotalMessages");
        Chat instance = new Chat();
        int expResult = 0;
        int result = instance.returnTotalMessages();
        assertEquals(result, expResult);
       
    }

    /**
     * Test of printMessages method, of class Chat.
     */
    @Test
    public void testPrintMessages() {
        System.out.println("printMessages");
        Chat instance = new Chat();
        instance.printMessages();
       
    }

    /**
     * Test of messageManagement method, of class Chat.
     */
    @Test
    public void testMessageManagement() {
        System.out.println("messageManagement");
        Chat instance = new Chat();
        instance.messageManagement();
       
    }

    /**
     * Test of searchById method, of class Chat.
     */
    @Test
    public void testSearchById() {
        System.out.println("searchById");
        String id = "";
        Chat instance = new Chat();
        String expResult = "";
        String result = instance.searchById(id);
        assertEquals(result, expResult);
        
    }

    /**
     * Test of searchById_GUI method, of class Chat.
     */
    @Test
    public void testSearchById_GUI() {
        System.out.println("searchById_GUI");
        Chat instance = new Chat();
        instance.searchById_GUI();
        
    }

    /**
     * Test of searchRecipient method, of class Chat.
     */
    @Test
    public void testSearchRecipient() {
        System.out.println("searchRecipient");
        String number = "";
        Chat instance = new Chat();
        String expResult = "";
        String result = instance.searchRecipient(number);
        assertEquals(result, expResult);
        
    }

    /**
     * Test of searchRecipient_GUI method, of class Chat.
     */
    @Test
    public void testSearchRecipient_GUI() {
        System.out.println("searchRecipient_GUI");
        Chat instance = new Chat();
        instance.searchRecipient_GUI();
       
    }

    /**
     * Test of getLongestMessage method, of class Chat.
     */
    @Test
    public void testGetLongestMessage() {
        System.out.println("getLongestMessage");
        Chat instance = new Chat();
        String expResult = "";
        String result = instance.getLongestMessage();
        assertEquals(result, expResult);
        
    }

    /**
     * Test of displayLongestMessage_GUI method, of class Chat.
     */
    @Test
    public void testDisplayLongestMessage_GUI() {
        System.out.println("displayLongestMessage_GUI");
        Chat instance = new Chat();
        instance.displayLongestMessage_GUI();
    }

    /**
     * Test of deleteByHash method, of class Chat.
     */
    @Test
    public void testDeleteByHash() {
        System.out.println("deleteByHash");
        String hash = "";
        Chat instance = new Chat();
        String expResult = "";
        String result = instance.deleteByHash(hash);
        assertEquals(result, expResult);
        
    }

    /**
     * Test of deleteByHash_GUI method, of class Chat.
     */
    @Test
    public void testDeleteByHash_GUI() {
        System.out.println("deleteByHash_GUI");
        Chat instance = new Chat();
        instance.deleteByHash_GUI();
        
    }

    /**
     * Test of generateReport method, of class Chat.
     */
    @Test
    public void testGenerateReport() {
        System.out.println("generateReport");
        Chat instance = new Chat();
        String expResult = "";
        String result = instance.generateReport();
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayReport_GUI method, of class Chat.
     */
    @Test
    public void testDisplayReport_GUI() {
        System.out.println("displayReport_GUI");
        Chat instance = new Chat();
        instance.displayReport_GUI();
        
    }

    /**
     * Test of showMainMenu method, of class Chat.
     */
    @Test
    public void testShowMainMenu() {
        System.out.println("showMainMenu");
        Chat instance = new Chat();
        instance.showMainMenu();
       
    }
    
}
