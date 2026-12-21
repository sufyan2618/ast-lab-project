package shop.runner;

import io.cucumber.junit.platform.engine.Constants;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Entry point used by `mvn test`. Discovers every .feature file under
 * src/test/resources/features and runs it through Cucumber via the
 * JUnit Platform engine.
 *
 * Reporting (HTML + JSON) and the default tag filter are configured in
 * src/test/resources/junit-platform.properties so that they apply both
 * here and when running via an IDE.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = Constants.GLUE_PROPERTY_NAME, value = "shop.steps")
public class RunCucumberTest {
}
