import ru.netology.HW5.HW5mvn.services.CountVacationService;

public class Main {
    public static void main(String[] args) {
        CountVacationService service = new CountVacationService();
        System.out.println(service.calculate(100_000, 60_000, 150_000));
    }
}
