package car.example.bean;

public class MyBean {
    public String message;

    public void setMessage(String message) {
        this.message = message;
    }

    public void showMessage(String message) {
        System.out.println("message is" + message);
    }

    @Override
    public String toString() {
        return "MyBean{" +
                "message='" + message + '\'' +
                '}';
    }
}
