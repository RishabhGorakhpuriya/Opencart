package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import testBase.BaseClass;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class ExtentReportManager implements ITestListener {
    public ExtentSparkReporter sparkReporter;
    public ExtentReports extentReports;
    public ExtentTest test;

    String repName;

    public void onStart(ITestContext testContext){
        //SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
        //Date dt = new Date();
        //String currentdatetimestamp = df.format(dt);

        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        repName = "Test-Report-" + timeStamp + ".html";
        sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName);

        sparkReporter.config().setDocumentTitle("opencart Automation Reports");
        sparkReporter.config().setReportName("opencart functional testing");
        sparkReporter.config().setTheme(Theme.DARK);

        extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);
        extentReports.setSystemInfo("Application", "opencart");
        extentReports.setSystemInfo("Module", "Admin");
        extentReports.setSystemInfo("Sub Module", "Customer");
        extentReports.setSystemInfo("User name", System.getProperty("user.name"));
        extentReports.setSystemInfo("Environment", "QA");

        String os = testContext.getCurrentXmlTest().getParameter("os");
        extentReports.setSystemInfo("Operating system", os);

        String browser = testContext.getCurrentXmlTest().getParameter("broswer");
        extentReports.setSystemInfo("Browser", browser);

        List<String> includeGroups = testContext.getCurrentXmlTest().getIncludedGroups();
        if(!includeGroups.isEmpty()){
            extentReports.setSystemInfo("Groups", includeGroups.toString());
        }
    }


    public void onTestSuccess(ITestResult result){
        test = extentReports.createTest(result.getTestClass().getName()); // Create a new entry in the report
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.PASS,  result.getName() + "got successfully executed "); // update status p/f/s
    }

    public void onTestFailure(ITestResult result){
        test = extentReports.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.FAIL,  result.getName() + "Test case failed " );
        test.log(Status.INFO,  result.getThrowable().getMessage());

        try{
            String imgPath = new BaseClass().captureScreen(result.getName());
            test.addScreenCaptureFromPath(imgPath);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void onTestSkipped(ITestResult result){
        test = extentReports.createTest(result.getTestClass().getName()); // Create a new entry in the report
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.SKIP,  result.getName() + "Test case skipped");
        test.log(Status.INFO, result.getThrowable().getMessage());
    }

    public void onFinish(ITestContext context){
        extentReports.flush();
        String pathOfExtentReport = System.getProperty("user.dir") + "\\reports\\" + repName;
        File extentReport = new File(pathOfExtentReport);
        try{
            Desktop.getDesktop().browse(extentReport.toURI());
        }catch (IOException e){
            e.printStackTrace();
        }
    }




    /*try {
            URL url = new URL ( "file:///"+System.getProperty( "user.dir" + "\\reports\\" +repName);
            // Create the email message
            ImageHtm1Emai1 email = new ImageHtm1Emai1();
            email.setDataSourceRes01ver(new DataSourceUr1Res01ver(ur1));
            email.setHostName( "smtp.googlemail.com");
            email.setSmtpPort(465);
            email.setAuthenticator(new DefaultAuthenticator( "pavanoltraining@gmail.com" , "password" ));
            email.setSSLOnConnect(true);
            email.setFrom( "pavanoltraining@gmail.com"); // Sender
            email.setSubject( "Test Results");
            email.setMsg( "Please find Attached Report.... ");
            email.addTo( "pavankumar.busyqa@gmail.com"); // Receiver
            email.attach(url, "extent report", "please check report.");
            email. send();// send the email
    }
    catch(Exception e){
        e.printStackTrace();
    }*/
}
