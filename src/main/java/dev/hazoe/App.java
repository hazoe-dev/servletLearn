package dev.hazoe;


import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;


public class App
{
    public static void main( String[] args ) throws LifecycleException {
        System.out.println( "Hello World!" );
        Tomcat tomcat = new Tomcat();

        // Start the Tomcat server
        tomcat.start();


        // Keep the server running
        tomcat.getServer().await();

    }
}
