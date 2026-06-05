public class Televisor {
    private boolean encendido;
    private int canal;
    private int volumen;

    // Límites lógicos del televisor
    public static final int MAX_CANAL = 99;
    public static final int MIN_CANAL = 1;
    public static final int MAX_VOLUMEN = 100;
    public static final int MIN_VOLUMEN = 0;

    // El TV siempre arranca apagado, en canal 1 y con volumen en 15
    public Televisor() {
        this.encendido = false;
        this.canal = 1;
        this.volumen = 15;
    }

    public boolean isEncendido() {
        return encendido;
    }

    public void encenderApagar() {
        this.encendido = !this.encendido;
    }

    public int getCanal() {
        return canal;
    }

    public void subirCanal() {
        if (encendido) {
            if (canal < MAX_CANAL) {
                canal++;
            } else {
                canal = MIN_CANAL;
            }
        }
    }

    public void bajarCanal() {
        if (encendido) {
            if (canal > MIN_CANAL) {
                canal--;
            } else {
                canal = MAX_CANAL;
            }
        }
    }

    public void cambiarCanalDirecto(int nuevoCanal) {
        if (encendido && nuevoCanal >= MIN_CANAL && nuevoCanal <= MAX_CANAL) {
            this.canal = nuevoCanal;
        }
    }

    public int getVolumen() {
        return volumen;
    }

    public void subirVolumen() {
        if (encendido && volumen < MAX_VOLUMEN) {
            volumen++;
        }
    }

    public void bajarVolumen() {
        if (encendido && volumen > MIN_VOLUMEN) {
            volumen--;
        }
    }
}
