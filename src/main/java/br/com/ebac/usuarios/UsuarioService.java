package br.com.ebac.usuarios;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Mantém os cadastros em memória durante a execução.
 *
 * Repetir o mesmo nome e idade retorna o cadastro existente,
 * sem gerar outro identificador.
 */
@Service
public class UsuarioService {

    // Gera identificadores sequenciais.
    private final AtomicLong sequencia = new AtomicLong();

    // Armazena os usuários por uma chave composta de nome e idade.
    private final Map<ChaveUsuario, UsuarioResponse> usuarios =
            new ConcurrentHashMap<>();

    /**
     * Cria o cadastro somente quando a chave ainda não existe.
     * computeIfAbsent evita duplicação também em chamadas concorrentes
     * para a mesma chave.
     */
    public UsuarioResponse cadastrar(UsuarioRequest dados) {

        ChaveUsuario chave = new ChaveUsuario(
                dados.nome(),
                dados.idade()
        );

        return usuarios.computeIfAbsent(
                chave,
                item -> new UsuarioResponse(
                        sequencia.incrementAndGet(),
                        item.nome(),
                        item.idade()
                )
        );
    }

    /**
     * Regra de identificação adotada apenas neste exercício:
     * nome e idade exatamente iguais representam o mesmo cadastro.
     */
    private record ChaveUsuario(String nome, Integer idade) {
    }
}
