package utils;



import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilderUtil {

    public static RequestSpecification getRequestSpec() {

        return new RequestSpecBuilder()
                .setBaseUri("https://reqres.in/api")
                .addHeader("Content-Type", "application/json")
                .build();
    }

    public static ResponseSpecification getResponseSpec(int statusCode) {

        return new ResponseSpecBuilder()
                .expectStatusCode(statusCode)
                .build();
    }
}