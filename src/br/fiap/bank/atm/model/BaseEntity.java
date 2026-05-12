package br.fiap.bank.atm.model;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

// classe base de todas as entidades (tem id e data de criacao)
public abstract class BaseEntity {

    protected UUID id;
    protected LocalDate dataCriacao;

    protected BaseEntity() {
        this.id = UUID.randomUUID();
        this.dataCriacao = LocalDate.now();
    }

    public UUID getId() {
        return id;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof BaseEntity)) {
            return false;
        }
        BaseEntity outra = (BaseEntity) obj;
        return Objects.equals(this.id, outra.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
