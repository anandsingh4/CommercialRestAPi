package CommercialRestApiPostProperty;
import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

//import org.codehaus.groovy.runtime.dgmimpl.arrays.ObjectArrayPutAtMetaMethod;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class SaleAgent {


		// private Map<String, String> cookies;
		private Map<String, String> cookies;
		private String step2Url;
		public static String trimedvalue;

		@BeforeClass
		public void cookieSetUp() {
	 
		//	HashMap<String, String> cookies = new HashMap<String, String>();
			cookies = new HashMap<>();
			cookies.put("PPSESSIONID", "YjQ4NWRjYWItYWU4Yi00MWMyLTgzNmUtZmRmZTAxZDMwNDUz");
			cookies.put("cookieDtfirstIntr", "20250703");
			cookies.put("firstInteractionCookie", "F");
			cookies.put("userType_Original", "A");
			cookies.put("userId_Original", "sudhiragent@mailinator.com");

			RestAssured.baseURI = "https://releasepost.magicbricks.com";

		}

		@Test(priority = 1)
		public void postPropertyRent() throws FileNotFoundException {
			for(int i = 1; i<=7; i++)
			{
				System.out.println("Executing request " + i);

			File fo = new File("src/test/resources/sale.json");
			FileReader fr = new FileReader(fo);
			JSONTokener jt = new JSONTokener(fr);
			JSONObject payload = new JSONObject(jt);

			Response res = given().cookies(cookies).header("Content-Type", "application/json")
					.header("Accept", "application/json").header("User-Agent", "PostmanRuntime/7.6.0").body(payload.toString())

					.when().post("/postproperty/submitPostPropertyStep1")

					.then().statusCode(200).log().all().contentType("application/json").extract().response();

			System.out.println("The Json Resoponse Body is ::=" + res);

			
			step2Url = res.jsonPath().getString("step2Url");
			System.out.println("The StepPage2Urlis:: -" + step2Url);
			
			trimedvalue = step2Url.substring(step2Url.lastIndexOf("/")+1);
			System.out.println("The Encypted value of property is ::-" +trimedvalue);

		}
	}

		}

