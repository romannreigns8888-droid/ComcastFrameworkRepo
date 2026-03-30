package com.comcast.crm.createorg;

import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.ContactInformationPage;
import com.comcast.crm.objectrepositoryutility.ContactsPage;
import com.comcast.crm.objectrepositoryutility.CreateNewOrganizationpage;
import com.comcast.crm.objectrepositoryutility.CreatingNewContactsPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;

import ComcastCRMGUIFramework.ComcastCRMGUIFramework.BaseClass;

public class CreateContacttest_withBaseCls extends BaseClass {
    
    @Test
    public void CreateContactTest() throws Exception
    {
        //read testScript data from excel
        String lastName=eLib.getDataFromExcel("con", 1, 2)+ jLib.getRandomNumber();
        
        //step2 :navigate to contact module
        HomePage hp=new HomePage(driver);
        hp.getContactLink().click();
        
        //Step 3:click on "create contact" button;
        ContactsPage CP=new ContactsPage(driver);
        CP.getCreateNewContactBtn().click();
        
        //step4: enter all the details and create new contact
        CreatingNewContactsPage ccp=new CreatingNewContactsPage(driver);
        ccp.createNewContactTest(lastName);
        
        //verify Header Phone number info expected Result
        
        ContactInformationPage cip=new ContactInformationPage(driver);
        String actLastname = cip.getHeaderMSG().getText();
        
        if(actLastname.contains(lastName)) {
            System.out.println(lastName +"information is Verified==PASS");
        }else {
            System.out.println(lastName +"information is not verified==FAIL");
        }
    }
    
    @Test
    public void createContactWithSupportDateTest () throws Exception {
        
        //Read data from Excel file
        String lastName=eLib.getDataFromExcel("con", 4, 2) + jLib.getRandomNumber();
        
        //navigate to contact module
        HomePage hp=new HomePage(driver);
        hp.getContactLink().click();
        
        //Step3: click on "create contact" Button
        ContactsPage cp= new ContactsPage(driver);
        cp.getCreateNewContactBtn().click();
        
        //Step 4:enter all details & create new contact
        String endDate = jLib.getSystemDateYYYYDDMM();
        String startDate = jLib.getRequriedDateYYYYDDMM(30);
        
        CreatingNewContactsPage cnp=new CreatingNewContactsPage(driver);
        cnp.createContactWithSupportDate(lastName, startDate, endDate);
        
        //Verify Expected Result (StartDate,EndDate)
        ContactInformationPage CIP=new ContactInformationPage(driver);
        System.out.println("==========TC Support Date==========");
        System.out.println(startDate);
        System.out.println(endDate);
        
        String actStartDate = CIP.getStartDateVerifyEdt().getText();
        if(actStartDate.equals(startDate)) {
            System.out.println(startDate + "information is verified == Pass ");
        }else {
            System.out.println(startDate + "information is Not Verified == Fail ");
        }
            
        String actEndDate = CIP.getEnddateVerifyEdt().getText();
        if(actEndDate.equals(endDate)) {
            System.out.println(endDate + " information is verified == Pass ");
        }else {
            System.out.println(endDate +" information is Not verified == Fail ");
        }
        
    }
        
    @Test
    public void createContactwithorgTest() throws Exception  {
        
        //read data from excel
        String orgName = eLib.getDataFromExcel("con", 7, 2)+ jLib.getRandomNumber();
        String contactLastName = eLib.getDataFromExcel("con", 7, 3)+ jLib.getRandomNumber();
        
        //Step 2: Navigate to organization model
        HomePage hp=new HomePage(driver);
        hp.getOrgLink().click();
        
        //step 3: click on "create organization" button
        OrganizationsPage cnp=new OrganizationsPage(driver);
        cnp.getCreateOrgImg().click();
        
        System.out.println(orgName);
        
        //step 4 : enter all the details and create new organization
        CreateNewOrganizationpage cnop=new CreateNewOrganizationpage();
        cnop.createOrg(orgName);
        
        //verify Header orgName info Expected Result 
   ContactInformationPage CIP=new ContactInformationPage(driver);
          String actorgName = CIP.getHeaderMSG().getText();
        
        if(actorgName.trim().equals(orgName))  {
            System.out.println(orgName + "information is created == PASS");
        }else {
            System.out.println(orgName + "information is not created == Fail ");
        }
             
        //Step 5 : navigate to contact module 
        hp.getContactLink().click();
             
        //step 6: click on "create contact " button;
        ContactsPage cp=new ContactsPage(driver);
        cp.getCreateNewContactBtn().click();
             
        //step 7 enter all the details and create new contact 
             
        CreatingNewContactsPage CNP=new CreatingNewContactsPage(driver);
        CNP.createcontactWithOrg(contactLastName, orgName); // ✅ fixed method case
             
        //verify header message 
        ContactInformationPage cIPage=new ContactInformationPage(driver);
        actorgName = CIP.getContactTCOrgName().getText();
              
        if(actorgName.contains(orgName)) {
            System.out.println(orgName + " information is created === Pass ");
        }else {
            System.out.println(orgName + " information is not created == Fail ");
        }
    }
}