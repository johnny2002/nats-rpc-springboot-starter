@RpcService(serviceEndpoint = "demoService", version = "v1")
public interface DemoApi {
    String sayHello(String name);
}