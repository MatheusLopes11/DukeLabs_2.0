public class Measurement {

    // Arrays contendo unidades do Sistema Internacional e do Sistema Imperial
    private final String[] SI_UNITS = {"s","m","kg","A","K","mol","cd"};
    private final String[] IMPERIAL_UNITS = {"ft","lb","F"};

    // Constantes utilizadas para conversão entre unidades
    private final double ft2m = 0.3048;
    private final double lb2kg = 0.4536;

    // Descrição da medição
    private String note;

    // Valor numérico da medição
    private double value;

    // Unidade associada ao valor da medição
    private String unit;

    // getter responsável por retornar a descrição da medição
    public String getNote() {
        return note;
    }

    // getter responsável por retornar o valor da medição
    public double getValue() {
        return value;
    }

    // getter responsável por retornar a unidade da medição
    public String getUnit() {
        return unit;
    }

    // construtor responsável por criar uma medição.
    // durante a criação do objeto, valida e converte automaticamente
    // unidades do Sistema Imperial para o Sistema Internacional
    public Measurement(String note, double value, String unit){

        // operador ternário que atribui "No notes" caso note seja nulo
        this.note = (note == null) ? "No notes" : note;

        // caso a unidade já pertença ao Sistema Internacional,
        // os valores são armazenados sem necessidade de conversão
        if (isSI(unit)) {
            this.unit = unit;
            this.value = value;
        } else {

            // caso a unidade pertença ao Sistema Imperial,
            // ela é convertida para a unidade equivalente do Sistema Internacional
            if (isImperial(unit)) {
                this.unit = convertUnit(unit);
                this.value = convertValue(unit, value);
            }
        }
    }

    // método que retorna um booleano, para verificar se a unidade existe dentro das unidades de medida do sistema internacional
    public boolean isSI (String unit) {
        for (String u : SI_UNITS){
            if (u.equals(unit)){
                return true;
            }
        }
        return false;
    }

    // método que retorna um booleano, para verificar se a unidade existe dentro das unidades de medida do sistema imperial
    public boolean isImperial (String unit) {
        for (String u : IMPERIAL_UNITS) {
            if (u.equals(unit)) {
                return true;
            }
        }
        return false;
    }

    // método que retorna uma String, verifica se o parâmetro unidade (unit) equivale a ft(feet), lb(pounds) ou F(Fahrenheit).
    // e retorna uma unidade de medida equivalente a ela, só que do Sistema Internacional.
    public String convertUnit(String unit) {
        return switch(unit) {
            case "ft" -> SI_UNITS[1];
            case "lb" -> SI_UNITS[2];
            case "F" -> SI_UNITS[4];
            default -> unit;
        };
    }

    // método que retorna um double, que baseado na unidade, vai converter o valor para ela
    public double convertValue(String unit, double value) {
        return switch(unit) {
            case "ft" -> value*ft2m;
            case "lb" -> value*lb2kg;
            case "F"  -> (value-32)*5/9+273.15;
            default -> value;
        };
    }


}

