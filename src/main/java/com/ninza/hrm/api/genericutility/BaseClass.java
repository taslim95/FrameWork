package com.ninza.hrm.api.genericutility;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import io.restassured.http.ContentType;
import io.restassured.authentication.AuthenticationScheme;
import io.restassured.authentication.PreemptiveBasicAuthScheme;

public class BaseClass {

    protected RequestSpecification Reqbase;
    protected ResponseSpecification Resbase;

    @BeforeMethod
    public void dabconnection() {

        // Create an AuthenticationScheme object for Basic Authentication
        AuthenticationScheme authScheme = new PreemptiveBasicAuthScheme();
        ((PreemptiveBasicAuthScheme) authScheme).setUserName("postman");
        ((PreemptiveBasicAuthScheme) authScheme).setPassword("password");

        
        
        

        // Set up the RequestSpecBuilder with base URI and Authentication
        RequestSpecBuilder reqbuild = new RequestSpecBuilder();
        reqbuild.setBaseUri("https://postman-echo.com");  
        reqbuild.setAuth(authScheme);  
        reqbuild.setContentType(ContentType.JSON); 
        
        // Build and assign the RequestSpecification
        Reqbase = reqbuild.build();
    }

    @AfterMethod
    public void dbconnectioclose() {
    	
    	ResponseSpecBuilder resbuild=new ResponseSpecBuilder();
    	Resbase = resbuild.build();
       
    }
}
