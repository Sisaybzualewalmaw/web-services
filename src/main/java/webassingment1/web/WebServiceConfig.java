package webassingment1.web;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurerAdapter;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@EnableWs
@Configuration
public class WebServiceConfig extends WsConfigurerAdapter {

    // Register the SOAP servlet at /ws/*
    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext ctx) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(ctx);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    // Auto-generate WSDL from the XSD at http://localhost:8080/ws/shapetool.wsdl
    @Bean(name = "shapetool")
    public DefaultWsdl11Definition wsdlDefinition(XsdSchema schema) {
        DefaultWsdl11Definition def = new DefaultWsdl11Definition();
        def.setPortTypeName("ShapeToolPort");
        def.setLocationUri("/ws");
        def.setTargetNamespace("http://example.com/shapetool");
        def.setSchema(schema);
        return def;
    }

    // Load the XSD schema file
    @Bean
    public XsdSchema shapeToolSchema() {
        return new SimpleXsdSchema(new ClassPathResource("schemas/shapetools.xsd"));
    }
}
