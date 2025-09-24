package model;

public class Livro {

    private String titulo;
    private String autor;
    private int totalCopias;
    private int emprestados;

    public Livro(String titulo, String autor, int totalCopias) {

        if (totalCopias <= 0) {
            throw new IllegalArgumentException("O número de cópias deve ser maior que zero.");
        }
        this.titulo = titulo;
        this.autor = autor;
        this.totalCopias = totalCopias;
        this.emprestados = 0;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getTotalCopias() {
        return totalCopias;
    }

    public int getDisponiveis() {
        return totalCopias - emprestados;
    }

    public boolean emprestar() {
        if (getDisponiveis() > 0) {
            emprestados++;
            return true;
        }
        return false;
    }

    public boolean devolver() {
        if (emprestados > 0) {
            emprestados--;
            return true;
        }
        return false;
    }
}