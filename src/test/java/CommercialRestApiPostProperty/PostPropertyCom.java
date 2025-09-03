package CommercialRestApiPostProperty;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
//import org.codehaus.groovy.runtime.dgmimpl.arrays.ObjectArrayPutAtMetaMethod;
import org.json.JSONObject;
import org.json.JSONTokener;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import static io.restassured.RestAssured.*;

public class PostPropertyCom {
	// Global cookies map
	private Map<String, String> cookies;
	public String step2Url;
	int maxprice = 9200000;
	int minprice = 8700000;

	@BeforeClass
	public void setup() {
		// Initialize cookies
		cookies = new HashMap<>();
		cookies.put("PPSESSIONID", "NzY0ZmI1ZWQtZTYwMi00NDNkLTkxZWQtMWRhYmYxMGFiODYx");
		cookies.put("cookieDtfirstIntr", "20250618");
		cookies.put("firstInteractionCookie", "F");
		cookies.put("userType_Original", "A");
		cookies.put("userId_Original", "sudhiragent@mailinator.com");

		// Set base URI
		RestAssured.baseURI = "https://post.magicbricks.com";
	}

//	@Test(priority = 1)
	public void postpropert1() throws FileNotFoundException {

		File fo = new File("src/test/resources/property.json");
		FileReader fr = new FileReader(fo);
		JSONTokener jt = new JSONTokener(fr);
		JSONObject data = new JSONObject(jt);

		given()
				// .contentType("application/json")
				// .body(obj)
				.cookies(cookies).header("Content-Type", "application/json").header("Accept", "application/json")
				.header("User-Agent", "PostmanRuntime/7.6.0").body(data.toString())

				.when().post("/postproperty/submitPostPropertyStep1")

				.then()

				.log().all();

	}
	
	@Test(priority = 2)
	public void postpropertrent() throws FileNotFoundException {
	    for (int i = 1; i <= 2; i++) {
	        System.out.println("Executing request " + i);

		File fo = new File("src/test/resources/Propertyrent.json");
		FileReader fr = new FileReader(fo);
		JSONTokener jt = new JSONTokener(fr);
		JSONObject data = new JSONObject(jt);
		
		 // Generate dynamic price and format it
      //  int randomPrice = 80000 + new Random().nextInt(20000);  // Example: 80,000 to 99,999
       // String formattedPrice = String.format("%,d", randomPrice);  // adds commas e.g., 89,000
		
		int randomPrice = ((maxprice-minprice)+minprice);
		String formattedPrice = String.format("%,d", randomPrice);

        // Set the dynamic totalPrice value
        data.put("totalPrice", formattedPrice);

        // Log the changed price
        System.out.println("Dynamic Price for Request " + i + ": " + formattedPrice);

		Response res =given()
				// .contentType("application/json")
				// .body(obj)
				.cookies(cookies).header("Content-Type", "application/json").header("Accept", "application/json")
				.header("User-Agent", "PostmanRuntime/7.6.0").body(data.toString())

				.when().post("/postproperty/submitPostPropertyStep1")

				.then()
				.log().all()
				.extract().response();
		
		String step2Url = res.jsonPath().getString("step2Url");
		System.out.println("PostPropertyStep2Url: " + step2Url);
		
		String trimmedValue = step2Url.substring(step2Url.lastIndexOf("/") + 1);

		System.out.println("Trimmed value: " + trimmedValue);

				//.log().all();

	}
}
}
