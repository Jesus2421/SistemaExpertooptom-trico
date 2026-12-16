package sistemaexperto;

public class EvaluadorDeEdad {
    private String persona;

    public EvaluadorDeEdad(int edad) {
        double joven = 1.0;
        double prePresbicia = 0.0;
        double presbicia = 0.0;

        if (edad >= 35 && edad <= 40) {
            prePresbicia = (double)(edad - 35) / 5;
            joven = 1 - prePresbicia;
        } else if (edad > 40) {
            presbicia = (double)(edad - 40) / 10;
            joven = 0;
            prePresbicia = 1 - presbicia;
        }

        String jovenString = String.format("%.2f", joven);
        String prePresbiciaString = String.format("%.2f", prePresbicia);
        String presbiciaString = String.format("%.2f", presbicia);

        this.persona = "vista " + jovenString + ", pre-presbicia " + prePresbiciaString + ", presbicia " + presbiciaString;
    }

    public String obtenerPersona() {
        return persona;
    }
}
