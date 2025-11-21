/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package javaapplication2;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_Lab
 */
public class ChatTest {
    
    public ChatTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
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
        assertEquals(expResult, result);
        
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
        assertEquals(expResult, result);
       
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
        assertEquals(expResult, result);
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
        assertEquals(expResult, result);
        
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
        assertEquals(expResult, result);
        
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
        assertEquals(expResult, result);
        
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
        assertEquals(expResult, result);
       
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
        assertEquals(expResult, result);
      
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
        assertEquals(expResult, result);
        
    }

    /**
     * Test of createMessageHash method, of class Chat.
     */
    @Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        String messageId = "";
        String messageContent = "";
        Chat instance = new Chat();
        String expResult = "";
        int i = 0;
        String result = instance.createMessageHash(messageId, messageContent, i);
        assertEquals(expResult, result);
        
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
        assertEquals(expResult, result);
       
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
        assertEquals(expResult, result);
      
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
        assertEquals(expResult, result);
        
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
        assertEquals(expResult, result);
        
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
        assertEquals(expResult, result);
        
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
        assertEquals(expResult, result);
        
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
