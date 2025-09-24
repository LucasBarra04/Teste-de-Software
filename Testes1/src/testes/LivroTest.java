package testes;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import model.Livro;

import static org.junit.jupiter.api.Assertions.assertEquals;


class LivroTest {

    private Livro livro;

    @BeforeEach
    void setUp() {
        livro = new Livro("Os Capetinhas", "Jarvis", 1);
    }


    @Test
    @DisplayName("Testa pegar o titulo do livro")
    void testGetTitulo(){
        assertEquals("Os Capetinhas", livro.getTitulo());
    }

    @Test
    @DisplayName("Testa pegar o autor do livro")
    void testGetAutor(){
        assertEquals("Jarvis", livro.getAutor());
    }

    @Test
    @DisplayName("Teste pegar o numero de copias disponíveis")
    void testeGetTotalCopias(){
        assertEquals(1, livro.getTotalCopias());
    }

    @Test
    @DisplayName("Testa emprestar um livro com 1 disponível")
    void testEmprestar1() {
        assertEquals(true, livro.emprestar());
    }


    @Test
    @DisplayName("Testa emprestar um livro com 0 disponíveis")
    void testEmprestar0() {
        livro.emprestar();
        assertEquals(false, livro.emprestar());
    }

    @Test
    @DisplayName("Testa devolver um livro com 1 emprestado")
    void testDevolver1() {
        livro.emprestar();
        assertEquals(true, livro.devolver());
    }

    @Test
    @DisplayName("Testa devolver um livro com 0 emprestados")
    void testDevolver0() {
        assertEquals(false, livro.devolver());
    }
}