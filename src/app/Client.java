package app;

public class Client {
    public void run() {

        TransportFactory carFactory = new CarFactory();
        TransportFactory planeFactory = new PlaneFactory();

        Transport myCar = carFactory.createTransport();
        Transport myPlane = planeFactory.createTransport();

        myCar.move();
        myPlane.move();
    }
}