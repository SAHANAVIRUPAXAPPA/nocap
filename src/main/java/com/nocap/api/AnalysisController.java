package com.nocap.api;

import com.nocap.auth.Plan;
import com.nocap.verdict.VerdictEngine;
import com.nocap.verdict.VerdictResult;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class AnalysisController {

    private final VerdictEngine verdictEngine;

    public AnalysisController(VerdictEngine verdictEngine) {
        this.verdictEngine = verdictEngine;
    }

    @PostMapping("/analyze")
    public VerdictResult analyze(
            @RequestParam String url,
            @RequestParam(defaultValue = "false") boolean fresh,
            HttpServletRequest request
    ) {
        Plan plan = (Plan) request.getAttribute("plan");

        return verdictEngine.analyze(url, fresh, plan);
    }
}
