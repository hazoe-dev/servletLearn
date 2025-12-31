package dev.hazoe;

import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.connector.Connector;

public class App {
    public static void main(String[] args) throws Exception {
        Tomcat tomcat = new Tomcat();

        // 1. Create Connector to open port 8080
        Connector connector = new Connector();
        connector.setPort(8080);
        tomcat.setConnector(connector);

        // 2. Context root
        Context ctx = tomcat.addContext("", null);

        // 3. Servlet
        Tomcat.addServlet(ctx, "HelloServlet", new HelloServlet());
        ctx.addServletMappingDecoded("/hello", "HelloServlet");

        // 4. Start Tomcat
        tomcat.start();
        System.out.println("Tomcat started at http://localhost:8080/hello");

        // 5. Keep running server
        tomcat.getServer().await();
    }
}
