public class Experiment {

    // resumo ou título do experimento
    private String summary;

    // array que armazenará até 10 medições
    private Measurement[] measurements = new Measurement[10];

    // construtor padrão.
    // utiliza a sobrecarga de construtores para criar um experimento
    // com um título padrão caso nenhum seja informado
    public Experiment() {
        this("New Experiment");
    }

    // construtor parametrizado.
    // permite criar um experimento já definindo seu resumo/título
    public Experiment(String summary){
        this.summary = summary;
    }

    // método getter responsável por retornar o resumo do experimento
    public String getSummary() {
        return summary;
    }

    // método setter responsável por alterar o resumo do experimento
    public void setSummary(String summary){
        this.summary = summary;
    }

    // método responsável por adicionar uma nova medição ao experimento
    public void addMeasurement(String note, double value, String unit) {

        // percorre o array em busca da primeira posição vazia
        for (int i = 0; i < measurements.length; i++){

            // ao encontrar uma posição nula, instancia um objeto Measurement
            if (measurements[i] == null) {

                // cria e inicializa uma nova medição utilizando o construtor da classe
                measurements[i] = new Measurement(note, value, unit);

                // encerra o laço após adicionar a medição
                break;
            }
        }
    }

    // método responsável por gerar um relatório contendo todas as medições do experimento
    public String experimentReport() {

        String result = "\n"+summary+"\nMeasurements:";

        // percorre todas as medições armazenadas
        for (int i = 0; i < measurements.length; i++) {

            // interrompe o laço ao encontrar uma posição vazia
            if (measurements[i] == null){
                break;
            }

            // concatena as informações da medição ao relatório
            result += "\n\t" + (i+1) + " "
                    + measurements[i].getNote() + "\t"
                    + measurements[i].getValue() + " "
                    + measurements[i].getUnit();
        }

        return result;
    }
}