package br.com.ifba.sertaofrut.service;

import br.com.ifba.sertaofrut.entity.Producao;
import br.com.ifba.sertaofrut.repository.ProducaoRepository;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// repository de mentira
public class FakeProducaoRepository {

    private final List<Producao> producoes = new ArrayList<>();
    private long proximoId = 1;

    public ProducaoRepository criar() {
        return (ProducaoRepository) Proxy.newProxyInstance(
                ProducaoRepository.class.getClassLoader(),
                new Class<?>[]{ProducaoRepository.class},
                (proxy, metodo, args) -> {
                    if (metodo.getName().equals("equals")) {
                        return proxy == args[0];
                    }
                    return tratar(metodo.getName(), args);
                });
    }

    // responde aos metodos que o ProducaoService usa
    private Object tratar(String metodo, Object[] args) {
        switch (metodo) {
            case "save":
                return salvar((Producao) args[0]);
            case "findById":
                return Optional.ofNullable(buscar((Long) args[0]));
            case "findAllByOrderByIdDesc": {
                List<Producao> invertida = new ArrayList<>(producoes);
                java.util.Collections.reverse(invertida);
                return invertida;
            }
            case "toString":
                return "FakeProducaoRepository";
            case "hashCode":
                return System.identityHashCode(this);
            default:
                throw new UnsupportedOperationException("O fake nao implementa: " + metodo);
        }
    }

    private Producao salvar(Producao producao) {
        if (producao.getId() == null) {
            producao.setId(proximoId++);
            producoes.add(producao);
        }
        return producao;
    }

    private Producao buscar(Long id) {
        for (Producao p : producoes) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }
}