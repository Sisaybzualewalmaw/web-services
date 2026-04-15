package webassingment1.web;

import org.springframework.stereotype.Component;
import org.springframework.ws.soap.server.endpoint.SoapFaultDefinition;
import org.springframework.ws.soap.server.endpoint.SoapFaultMappingExceptionResolver;

import java.util.Properties;

// Returns a SOAP Fault when IllegalArgumentException is thrown (e.g. negative input)
@Component
public class SoapFaultResolver extends SoapFaultMappingExceptionResolver {

    public SoapFaultResolver() {
        // Map validation errors to SOAP Fault
        Properties mappings = new Properties();
        mappings.setProperty(IllegalArgumentException.class.getName(), "SERVER");
        setExceptionMappings(mappings);

        SoapFaultDefinition defaultFault = new SoapFaultDefinition();
        defaultFault.setFaultCode(SoapFaultDefinition.SERVER);
        setDefaultFault(defaultFault);
        setOrder(1);
    }
}
