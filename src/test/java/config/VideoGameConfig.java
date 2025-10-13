package config;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.junit.BeforeClass;

public class VideoGameConfig {

    @BeforeClass
    public static void setup() {
        //RestAssured.port = 443; //optional

        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setBaseUri("https://videogamedb.uk/")
                .setBasePath("/api/v2/")
                .setPort(443) //optional
                .setContentType("application/json")
                .addHeader("Accept", "application/json") //either will work
                .addFilter(new RequestLoggingFilter()) //works same as log().all() for request
                .addFilter(new ResponseLoggingFilter()) //works same as log().all() for response
                .build();

        RestAssured.responseSpecification = new ResponseSpecBuilder()
                .expectStatusCode(200)
                //.expectContentType("application/json") //assertion on content-type
                .build();
    }

}
