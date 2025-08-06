import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PessoaTest {

        // Questão 1.1
        @Test
        public void NomeValidoComSobrenome_CriarPessoa_InstanciaComSucesso() throws Exception {
            // Arrange
            String nome = "Joao Silva";
            int idade = 25;

            // Act
            Pessoa p = new Pessoa(nome, idade);

            // Assert
            assertEquals("Joao Silva", p.getNome());
        }

        // Questão 1.2
        @Test
        public void NomeSemSobrenome_CriarPessoa_LancaExcecaoSobrenomeNaoInformado() {
            // Arrange
            String nome = "Joao";
            int idade = 20;

            // Act & Assert
            Exception exception = assertThrows(Exception.class, () -> {
                new Pessoa(nome, idade);
            });

            assertEquals("Deve ser informado o sobrenome", exception.getMessage());
        }

        // Questão 2.1
        @Test
        public void NomeMaiorQueCincoCaracteres_CriarPessoa_InstanciaComSucesso() throws Exception {
            // Arrange
            String nome = "Ana Clara";
            int idade = 30;

            // Act
            Pessoa p = new Pessoa(nome, idade);

            // Assert
            assertEquals("Ana Clara", p.getNome());
        }

        // Questão 2.2
        @Test
        public void NomeMenorOuIgualCincoCaracteres_CriarPessoa_LancaExcecaoTamanhoInvalido() {
            // Arrange
            String nome = "Ana B";
            int idade = 22;

            // Act & Assert
            Exception exception = assertThrows(Exception.class, () -> {
                new Pessoa(nome, idade);
            });

            assertEquals("Nome e sobrenome devem possuir mais do que 5 caracteres", exception.getMessage());
        }

        // Questão 3.1
        @Test
        public void NomeComLetrasValidas_CriarPessoa_InstanciaComSucesso() throws Exception {
            // Arrange
            String nome = "Maria Oliveira";
            int idade = 18;

            // Act
            Pessoa p = new Pessoa(nome, idade);

            // Assert
            assertEquals("Maria Oliveira", p.getNome());
        }

        // Questão 3.2
        @Test
        public void NomeComCaracteresInvalidos_CriarPessoa_LancaExcecaoCaracterInvalido() {
            // Arrange
            String nome = "Joao123 Silva";
            int idade = 40;

            // Act & Assert
            Exception exception = assertThrows(Exception.class, () -> {
                new Pessoa(nome, idade);
            });

            assertEquals("Caracter inválido encontrado!", exception.getMessage());
        }

        // Questão 4.1
        @Test
        public void IdadeNegativa_CriarPessoa_LancaExcecaoIdadeNegativa() {
            // Arrange
            String nome = "Carlos Alberto";
            int idade = -1;

            // Act & Assert
            Exception exception = assertThrows(Exception.class, () -> {
                new Pessoa(nome, idade);
            });

            assertEquals("Idade não pode ser negativa", exception.getMessage());
        }

        // Questão 4.2
        @Test
        public void IdadeMaiorQue100_CriarPessoa_LancaExcecaoIdadeInvalida() {
            // Arrange
            String nome = "Fernando Souza";
            int idade = 101;

            // Act & Assert
            Exception exception = assertThrows(Exception.class, () -> {
                new Pessoa(nome, idade);
            });

            assertEquals("Idade não pode ser maior que 100", exception.getMessage());
        }

        // Questão 4.3
        @Test
        public void IdadeZero_CriarPessoa_InstanciaComSucesso() throws Exception {
            // Arrange
            String nome = "Paulo Roberto";
            int idade = 0;

            // Act
            Pessoa p = new Pessoa(nome, idade);

            // Assert
            assertEquals(0, p.getIdade());
        }

        // Questão 4
        @Test
        public void IdadeIgualA100_CriarPessoa_InstanciaComSucesso() throws Exception {
            // Arrange
            String nome = "Ricardo Gomes";
            int idade = 100;

            // Act
            Pessoa p = new Pessoa(nome, idade);

            // Assert
            assertEquals(100, p.getIdade());
        }
    }


