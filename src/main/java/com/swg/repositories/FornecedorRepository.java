package com.swg.repositories;

import com.swg.models.Fornecedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface FornecedorRepository extends JpaRepository<Fornecedor, String> {
    Optional<Fornecedor> findByCnpj(String cnpj);

    @Modifying
    @Query("""
    UPDATE Fornecedor f
    SET f.email = :novoEmail,
        f.nome = :nome,
        f.cnpj = :cnpj,
        f.endereco = :endereco,
        f.telefone = :telefone,
        f.senha = :senha
    WHERE f.email = :emailAntigo
""")
    void atualizarComNovoEmail(
            @Param("emailAntigo") String emailAntigo,
            @Param("novoEmail") String novoEmail,
            @Param("nome") String nome,
            @Param("cnpj") String cnpj,
            @Param("endereco") String endereco,
            @Param("telefone") String telefone,
            @Param("senha") String senha
    );
}
