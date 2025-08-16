package Script;

import com.ninza.hrm.api.genericutility.BaseClass;
import com.ninza.hrm.api.genericutility.EndPoit;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import org.eclipse.jetty.io.EndPoint;

/**
 *  @author Manish
 */

@Test
public class Scriptone extends BaseClass {
    
    @Test
    public void script() {

        given().spec(Reqbase)
               .basePath(EndPoit.AddCart_create)
        .when().get()
        .then().assertThat()
        // header part
               .header("Content-Type", equalTo("application/json; charset=utf-8"))
               .header("Connection", equalTo("keep-alive"))
              
               // body part
               .body("authenticated",  equalTo(true))
               
               // performance
               .time(lessThan(2000L))
               
               // status  line
               .statusLine("HTTP/1.1 200 OK")
               
               // staus code 
               .statusCode(200)  
               
               
               .log().all();  
    }
}
