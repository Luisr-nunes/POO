
//Crie uma classe que repesente um círcuito 

//Esta classe deve utilizr encapsulamento, conter apenas uma variável (raio) e um método getArea para calcular (e retornar) a área e outro método getComprimento para calcular e retorna o cumprimento

//Adicione também um método toString() que retorna uma string com todas as informações do cículo (valor das variáveis internas, área e comprimento)

//dados: Comprimento = 2 * pi * raio / Área = pi * raio * raio / Dica: Use Math.Pi

    public class atividade {
        private double raio;
        

        public atividade(double raio) {
            this.raio = raio;
        }

        public double getArea() {
            return Math.PI * raio * raio;
        }

        public double getComprimento() {
            return 2 * Math.PI * raio;
        }

        public static void main(String[] args) {
            atividade circulo = new atividade(5);
            System.out.println(circulo);
        }

        @Override
        public String toString() {
            return "atividade{" +
                    "raio=" + raio +
                    ", área=" + getArea() +
                    ", comprimento=" + getComprimento() +
                    '}';
        }
    }
