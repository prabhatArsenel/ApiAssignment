package base;



import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;
import utils.SpecBuilderUtil;

public class BaseAPI {

    protected RequestSpecification request;

    @BeforeClass
    public void setup() {
        request = SpecBuilderUtil.getRequestSpec();
        RestAssured.requestSpecification = request;
    }
}
