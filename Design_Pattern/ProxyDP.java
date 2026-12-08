package Design_Pattern;
import java.util.*;

interface ReportService {
    String getReport(String reportId);
}

class RealReportService implements ReportService {
    @Override
    public String getReport(String reportId) {
        System.out.println("Loading " + reportId + " from DB (slow)...");
        return "Report " + reportId;
    }
}

class CachingReportProxy implements ReportService {
    private final ReportService real;                       // the interface, not the class
    private final Map<String, String> cache = new HashMap<>();

    CachingReportProxy(ReportService real) { this.real = real; }
    @Override
    public String getReport(String reportId) {
        return cache.computeIfAbsent(reportId, real::getReport);   // load only on a miss
    }
}

public class ProxyDP {
    public static void main(String[] args) {
        ReportService service = new CachingReportProxy(new RealReportService());
        service.getReport("R1");     // Loading R1 from DB (slow)...
        service.getReport("R1");     // served from the cache
    }
}
/*
The three classic kinds:- 
1. Virtual proxy (lazy loading): delays creating something heavy.
class LazyImage implements Image {
    private RealImage real;                  // not created yet
    private final String path;

    LazyImage(String path) { this.path = path; }

    public void display() {
        if (real == null) real = new RealImage(path);   // loaded on first use
        real.display();
    }
}

2. Protection proxy (access control):
class SecureReportProxy implements ReportService {
    private final ReportService real;
    private final User currentUser;

    SecureReportProxy(ReportService real, User currentUser) { ... }

    public String getReport(String reportId) {
        if (!currentUser.hasRole("ADMIN"))
            throw new SecurityException("Access denied");
        return real.getReport(reportId);
    }
}

3. Remote proxy: a local object that hides network calls to another machine. Java RMI and 
gRPC client stubs work this way. To your code it looks like a normal method call.

*/