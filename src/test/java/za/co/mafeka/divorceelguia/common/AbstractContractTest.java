package za.co.mafeka.divorceelguia.common;

import com.dvtsoftware.stocktrade.contract.AssessmentPaths;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@AutoConfigureMockMvc(addFilters = false)
public abstract class AbstractContractTest {

    @Autowired
    protected MockMvc mockMvc;

    @Value("${divorce-elguia.api.base-path:}")
    private String basePath;

    protected final String path(String suffix) {
        return AssessmentPaths.path(basePath, suffix);
    }
}
