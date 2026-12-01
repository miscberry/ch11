public class MainC2 {
    public static void main(String[] args) {
        Temperature boil = new Temperature(100.0);
        Temperature hot = Temperature.fromFahrenheit(104.0);
        Temperature ice = new Temperature(-5.0);
        System.out.println(boil);
        System.out.println(boil.getFahrenheit());
        System.out.println(hot.getCelsius());
        System.out.println(ice.isFreezing());
        System.out.println(boil.warmerThan(hot));
        ice.warm(15.0);
        System.out.println(ice + " / " + ice.getFahrenheit());
        System.out.println(ice.isFreezing());
        Temperature ten = Temperature.fromFahrenheit(50.0);
        System.out.println(ten.equals(ice));
        System.out.println(ten == ice);
    }
}
