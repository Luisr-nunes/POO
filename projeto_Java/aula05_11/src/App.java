public class App {
    public static void main(String[] args) throws InterruptedException {
        ThreadIntervalo thread1 = new ThreadIntervalo("Thread 1", 100, 300);
        ThreadIntervalo thread2 = new ThreadIntervalo("Thread 2", 301, 500);
        ThreadIntervalo thread3 = new ThreadIntervalo("Thread 3", 501, 700);

        thread1.start();
        thread2.start();
        thread3.start();

        thread1.join();
        thread2.join();
        thread3.join();
    }
}

class ThreadIntervalo extends Thread {
    private final int valorInicial;
    private final int valorFinal;

    public ThreadIntervalo(String nome, int valorInicial, int valorFinal) {
        super(nome);
        this.valorInicial = valorInicial;
        this.valorFinal = valorFinal;
    }

    @Override
    public void run() {
        for (int valor = valorInicial; valor <= valorFinal; valor++) {
            if (valor % 3 == 0 && valor % 5 == 0) {
                System.out.println(getName() + ": " + valor);
            }
        }
    }
}
