package webassingment1.service;

import org.springframework.ws.server.endpoint.annotation.*;
import javax.xml.bind.annotation.*;

@Endpoint
public class ShapeToolEndpoint {

    private static final String NS = "http://example.com/shapetool";

    // --- Circle ---
    @PayloadRoot(namespace = NS, localPart = "circleAreaRequest")
    @ResponsePayload
    public CircleAreaResponse circleArea(@RequestPayload CircleAreaRequest req) {
        if (req.getRadius() <= 0) throw new IllegalArgumentException("radius must be positive");
        return new CircleAreaResponse(Math.PI * req.getRadius() * req.getRadius());
    }

    // --- Square ---
    @PayloadRoot(namespace = NS, localPart = "squareAreaRequest")
    @ResponsePayload
    public SquareAreaResponse squareArea(@RequestPayload SquareAreaRequest req) {
        if (req.getSide() <= 0) throw new IllegalArgumentException("side must be positive");
        return new SquareAreaResponse(req.getSide() * req.getSide());
    }

    // --- Rectangle ---
    @PayloadRoot(namespace = NS, localPart = "rectangleAreaRequest")
    @ResponsePayload
    public RectangleAreaResponse rectangleArea(@RequestPayload RectangleAreaRequest req) {
        if (req.getLength() <= 0 || req.getWidth() <= 0) throw new IllegalArgumentException("length and width must be positive");
        return new RectangleAreaResponse(req.getLength() * req.getWidth());
    }

    // --- Parallelogram ---
    @PayloadRoot(namespace = NS, localPart = "parallelogramAreaRequest")
    @ResponsePayload
    public ParallelogramAreaResponse parallelogramArea(@RequestPayload ParallelogramAreaRequest req) {
        if (req.getBase() <= 0 || req.getHeight() <= 0) throw new IllegalArgumentException("base and height must be positive");
        return new ParallelogramAreaResponse(req.getBase() * req.getHeight());
    }

    // --- Triangle ---
    @PayloadRoot(namespace = NS, localPart = "triangleAreaRequest")
    @ResponsePayload
    public TriangleAreaResponse triangleArea(@RequestPayload TriangleAreaRequest req) {
        if (req.getBase() <= 0 || req.getHeight() <= 0) throw new IllegalArgumentException("base and height must be positive");
        return new TriangleAreaResponse(0.5 * req.getBase() * req.getHeight());
    }

    // ===== Request / Response classes =====

    @XmlRootElement(name = "circleAreaRequest", namespace = NS)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class CircleAreaRequest {
        @XmlElement(namespace = NS) private double radius;
        public double getRadius() { return radius; }
        public void setRadius(double r) { this.radius = r; }
    }

    @XmlRootElement(name = "circleAreaResponse", namespace = NS)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class CircleAreaResponse {
        @XmlElement(namespace = NS) private double area;
        public CircleAreaResponse() {}
        public CircleAreaResponse(double a) { this.area = a; }
        public double getArea() { return area; }
    }

    @XmlRootElement(name = "squareAreaRequest", namespace = NS)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class SquareAreaRequest {
        @XmlElement(namespace = NS) private double side;
        public double getSide() { return side; }
        public void setSide(double s) { this.side = s; }
    }

    @XmlRootElement(name = "squareAreaResponse", namespace = NS)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class SquareAreaResponse {
        @XmlElement(namespace = NS) private double area;
        public SquareAreaResponse() {}
        public SquareAreaResponse(double a) { this.area = a; }
        public double getArea() { return area; }
    }

    @XmlRootElement(name = "rectangleAreaRequest", namespace = NS)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class RectangleAreaRequest {
        @XmlElement(namespace = NS) private double length;
        @XmlElement(namespace = NS) private double width;
        public double getLength() { return length; }
        public void setLength(double l) { this.length = l; }
        public double getWidth() { return width; }
        public void setWidth(double w) { this.width = w; }
    }

    @XmlRootElement(name = "rectangleAreaResponse", namespace = NS)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class RectangleAreaResponse {
        @XmlElement(namespace = NS) private double area;
        public RectangleAreaResponse() {}
        public RectangleAreaResponse(double a) { this.area = a; }
        public double getArea() { return area; }
    }

    @XmlRootElement(name = "parallelogramAreaRequest", namespace = NS)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class ParallelogramAreaRequest {
        @XmlElement(namespace = NS) private double base;
        @XmlElement(namespace = NS) private double height;
        public double getBase() { return base; }
        public void setBase(double b) { this.base = b; }
        public double getHeight() { return height; }
        public void setHeight(double h) { this.height = h; }
    }

    @XmlRootElement(name = "parallelogramAreaResponse", namespace = NS)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class ParallelogramAreaResponse {
        @XmlElement(namespace = NS) private double area;
        public ParallelogramAreaResponse() {}
        public ParallelogramAreaResponse(double a) { this.area = a; }
        public double getArea() { return area; }
    }

    @XmlRootElement(name = "triangleAreaRequest", namespace = NS)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class TriangleAreaRequest {
        @XmlElement(namespace = NS) private double base;
        @XmlElement(namespace = NS) private double height;
        public double getBase() { return base; }
        public void setBase(double b) { this.base = b; }
        public double getHeight() { return height; }
        public void setHeight(double h) { this.height = h; }
    }

    @XmlRootElement(name = "triangleAreaResponse", namespace = NS)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class TriangleAreaResponse {
        @XmlElement(namespace = NS) private double area;
        public TriangleAreaResponse() {}
        public TriangleAreaResponse(double a) { this.area = a; }
        public double getArea() { return area; }
    }
}
